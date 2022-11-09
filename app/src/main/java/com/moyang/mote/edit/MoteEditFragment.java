package com.moyang.mote.edit;

import static com.moyang.commons.constant.Constants.DefaultValue.DEFAULT_NOTE_ID;
import static com.moyang.commons.constant.Constants.IntentKey.EDIT_STATUS;
import static com.moyang.commons.constant.Constants.IntentKey.NOTE_ID;
import static com.moyang.commons.constant.Constants.NoteEditStatus.EDIT;
import static com.moyang.commons.constant.Constants.NoteEditStatus.SHOW_DETAIL;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;

import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModelProvider;

import com.moyang.commons.constant.Constants;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.databinding.FragmentMoteEditBinding;
import com.moyang.mote.edit.webview.WebViewBright;
import com.moyang.mote.utils.MoUtils;

/**
 * @author moyang
 */
public class MoteEditFragment extends BaseFragment<FragmentMoteEditBinding,MoteEditViewModel> implements View.OnClickListener, IEditCallBack {

    private static final String TAG = "MoteEditFragment";

    private WebViewBright mWebViewBright;

    private int currentEditMode;

    private long noteId;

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
        initNote();
        initWebBridge();
        initToolBar();
        initListener();
        mViewModel.getNoteLiveData().observe(this, note -> {
            Log.i(TAG ,"getNoteLiveData observe change .... ");
            mWebViewBright.renderMote(false, note.htmlContent);
        });
        initWebView();
    }

    @Override
    public void handleIntent(Intent activityIntent) {
        noteId = activityIntent.getLongExtra(NOTE_ID, DEFAULT_NOTE_ID);
        currentEditMode = activityIntent.getIntExtra(EDIT_STATUS, SHOW_DETAIL);
    }

    @Override
    public void onResume() {
        super.onResume();
        changeEditMode(currentEditMode);
    }

    @Override
    @MainThread
    public void changeEditMode(int editMode) {
        Log.i(TAG, "changeEditMode " + editMode);
        currentEditMode = editMode;
        if (isEditStatus()) {
            mWebViewBright.setEditStatus(true);
            mDataBinding.moWebView.requestFocus();
            mDataBinding.moEditorMenu.setVisibility(View.VISIBLE);
        } else {
            mWebViewBright.setEditStatus(false);
            MoUtils.hideSoftInputAndClearFocus();
            mDataBinding.moEditorMenu.setVisibility(View.GONE);
        }
    }

    @Override
    public boolean isEditStatus() {
        return currentEditMode == EDIT;
    }

    private void initWebView() {
        mDataBinding.moWebView.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                Log.i("moyang99", "onFocusChange " + hasFocus);
            }
        });
    }

    private void initNote() {
        if (noteId != DEFAULT_NOTE_ID) {
            mViewModel.loadNoteById(noteId);
        }
    }

    private void initWebBridge() {
        mWebViewBright = new WebViewBright(mDataBinding.moWebView, this);
        mDataBinding.moWebView.setPageListener(() -> {
            mWebViewBright.renderMote(false, mViewModel.getNoteHtmlContent());
        });
    }

    private void initListener() {
        ImageButton todoImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_todo_btn);
        todoImgBtn.setOnClickListener(this);
        ImageButton fontImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_font_btn);
        fontImgBtn.setOnClickListener(this);
        ImageButton ImageImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_image_btn);
        ImageImgBtn.setOnClickListener(this);
        ImageButton paragraphImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_paragraph_btn);
        paragraphImgBtn.setOnClickListener(this);
        ImageButton moreImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_more_btn);
        moreImgBtn.setOnClickListener(this);
        ImageButton doneImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_done_btn);
        doneImgBtn.setOnClickListener(this);
    }

    private void initToolBar() {
        mDataBinding.moToolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        mDataBinding.moToolbar.setNavigationOnClickListener(v -> {
            mWebViewBright.getData(json -> {
                mViewModel.saveNoteWithExit(json);
            });
        });
        mDataBinding.moToolbar.inflateMenu(R.menu.toolbar_menu);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.editor_todo_btn:
                mDataBinding.moWebView.requestFocus();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.DEFAULT);
            case R.id.editor_font_btn:
                mDataBinding.moWebView.requestFocus();
                mWebViewBright.textBold();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.FONT);
                break;
            case R.id.editor_paragraph_btn:
                mDataBinding.moWebView.requestFocus();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.PARAGRAPH);
                break;
            case R.id.editor_image_btn:
                mDataBinding.moWebView.requestFocus();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.IMAGE);
                break;
            case R.id.editor_more_btn:
                mDataBinding.moWebView.requestFocus();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.MORE);
                break;
            default:
                changeEditMode(SHOW_DETAIL);
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.DEFAULT);
                break;

        }
    }
}