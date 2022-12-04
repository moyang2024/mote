package com.moyang.mote.edit;

import static com.moyang.commons.constant.Constants.DefaultValue.DEFAULT_NOTE_ID;
import static com.moyang.commons.constant.Constants.IntentKey.EDIT_STATUS;
import static com.moyang.commons.constant.Constants.IntentKey.NOTE_ID;
import static com.moyang.commons.constant.Constants.NoteEditStatus.EDIT;
import static com.moyang.commons.constant.Constants.NoteEditStatus.SHOW_DETAIL;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;

import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModelProvider;

import com.moyang.commons.constant.Constants;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.commons.manager.KeyBoardListener;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.databinding.FragmentMoteEditBinding;
import com.moyang.mote.edit.text.TextStyle;
import com.moyang.mote.edit.undo.UndoRedoViewModel;
import com.moyang.mote.edit.webview.IWebViewInterface;
import com.moyang.mote.edit.webview.WebViewBright;
import com.moyang.mote.utils.MoUtils;
import com.moyang.mote.utils.MsonUtils;

/**
 * @author moyang
 */
public class MoteEditFragment extends BaseFragment<FragmentMoteEditBinding,MoteEditViewModel> implements IEditCallBack,OnEditorMenuClick {

    private static final String TAG = "MoteEditFragment";

    private IWebViewInterface mWebViewBright;

    KeyBoardListener keyBoardListener;

    private int mCurrentEditMode;

    private long mNoteId;

    private UndoRedoViewModel mUndoRedoViewModel;

    public static MoteEditFragment newInstance() {
        return new MoteEditFragment();
    }

    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_mote_edit;
    }

    @Override
    protected void initViewModel() {
        mViewModel = new ViewModelProvider(this).get(MoteEditViewModel.class);
    }

    @Override
    protected void bindViewModel() {
        mDataBinding.setViewModel(mViewModel);
    }

    @Override
    protected void init() {
        initWebBridge();
        initEditor(mNoteId);
        initToolBar();
        initWebView();
        initEditorMenu();
        mViewModel.setEditCallBack(this);
        registerKeyBoardListener();
    }

    @Override
    public void handleIntent(Intent activityIntent) {
        mNoteId = activityIntent.getLongExtra(NOTE_ID, DEFAULT_NOTE_ID);
        mCurrentEditMode = activityIntent.getIntExtra(EDIT_STATUS, SHOW_DETAIL);
    }

    @Override
    public void onResume() {
        super.onResume();
        changeEditMode(mCurrentEditMode);
    }

    private void changeEditMode(int editMode) {
        Log.i(TAG, "changeEditMode " + editMode);
        mCurrentEditMode = editMode;
        if (isEditStatus()) {
            mDataBinding.moWebView.requestFocus();
            mDataBinding.moEditorMenu.setVisibility(View.VISIBLE);
            mWebViewBright.setEditStatus(true);
        } else {
            MoUtils.hideSoftInputAndClearFocus();
            mDataBinding.moEditorMenu.setVisibility(View.GONE);
            mWebViewBright.setEditStatus(false);
        }
    }

    @Override
    @MainThread
    public void onEditorModeChange(int editMode) {
        Log.i(TAG, "onEditorModeChange " + editMode);
        if (mCurrentEditMode != editMode) {
            changeEditMode(editMode);
        }
    }

    @Override
    public boolean isEditStatus() {
        return mCurrentEditMode == EDIT;
    }

    @Override
    public void onLoaded() {

    }

    @Override
    public void onTextStyleChange(String textStyleStr) {
        TextStyle textStyle = MsonUtils.getObjectFromJson(textStyleStr, TextStyle.class);
        mViewModel.getTextEditorViewModel().getTextStyleLiveData().postValue(textStyle);
    }

    private void initWebView() {
        mDataBinding.moWebView.setOnDragListener(new View.OnDragListener() {
            @Override
            public boolean onDrag(View v, DragEvent event) {
                return false;
            }
        });
    }

    private void initEditor(long noteId) {
        if (noteId != DEFAULT_NOTE_ID) {
            // 打开一篇笔记
            openNote(noteId);
        } else {
            // 新建一篇笔记
            createNote();
        }
    }

    private void openNote(long noteId) {
        mViewModel.loadNoteById(noteId);
        addNoteObserve();
    }

    private void createNote() {
        mDataBinding.moWebView.setPageListener(() -> {
            mWebViewBright.renderMote(false, "");
        });
    }

    @Override
    public void addNoteObserve() {
        mViewModel.getNoteLiveData().observe(getViewLifecycleOwner(), note -> {
            // 笔记内容变化更新UI
            Log.i(TAG ,"getNoteLiveData observe change note === " + MsonUtils.getJson(note));
            mDataBinding.moWebView.setPageListener(() -> {
                mWebViewBright.renderMote(false, note.htmlContent);
            });
        });
    }

    private void initWebBridge() {
        mWebViewBright = new WebViewBright(mDataBinding.moWebView, this);
    }

    private void initToolBar() {
        mDataBinding.moToolbar.initAtEdit(this);
        mUndoRedoViewModel = new UndoRedoViewModel();
    }


    private void initEditorMenu() {
        mDataBinding.moEditorMenu.init(this);
        mDataBinding.moEditorPanel.init(mWebViewBright,
                mViewModel.getTextEditorViewModel(), getViewLifecycleOwner());
    }


    private void registerKeyBoardListener() {
        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        keyBoardListener = new KeyBoardListener(currentActivity);
        keyBoardListener.setOnKeyBoardChangeListener((isShow, keyBoardHeight) -> {
            Log.i(TAG, "isShow: " + isShow + " keyBoardHeight:" + keyBoardHeight);
            if (isShow) {
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.DEFAULT);
                mDataBinding.moEditorMenu.reset();
            }
        });
    }

    @Override
    public void onDestroy() {
        if (keyBoardListener != null) {
            //避免内存泄漏，需要及时释放
            keyBoardListener.destroy();
            keyBoardListener = null;
        }
        super.onDestroy();
    }

    @Override
    public void clickCheckList() {
        mDataBinding.moWebView.requestFocus();
        mWebViewBright.todoList(false);
        mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.TODO);
    }

    @Override
    public void clickFont() {
        mDataBinding.moWebView.requestFocus();
        mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.FONT);
    }

    @Override
    public void clickParagraph() {
        mDataBinding.moWebView.requestFocus();
        mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.PARAGRAPH);
    }

    @Override
    public void clickAddImage() {
        mDataBinding.moWebView.requestFocus();
        mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.IMAGE);
    }

    @Override
    public void clickMore() {
        mDataBinding.moWebView.requestFocus();
        mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.MORE);
    }

    @Override
    public void clickDone() {
        changeEditMode(SHOW_DETAIL);
        mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.DEFAULT);
        mWebViewBright.getData(json -> {
            mViewModel.saveNoteWithDone(json);
        });
    }

    @Override
    public void clickBack() {
        if (mWebViewBright == null) {
            return;
        }
        // 退出笔记界面要关闭键盘
        changeEditMode(SHOW_DETAIL);
        mWebViewBright.getData(json -> {
            mViewModel.saveNoteWithExit(json);
        });
    }

    @Override
    public void clickUndo() {
        if (mWebViewBright == null) {
            return;
        }
        mWebViewBright.undo();
    }

    @Override
    public void clickRedo() {
        if (mWebViewBright == null) {
            return;
        }
        mWebViewBright.redo();
    }
}