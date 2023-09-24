package com.moyang.mote.edit;

import static com.moyang.commons.constant.Constants.IntentKey.EDIT_STATUS;
import static com.moyang.commons.constant.Constants.IntentKey.FOLDER_NAME;
import static com.moyang.commons.constant.Constants.IntentKey.FOLDER_UUID;
import static com.moyang.commons.constant.Constants.IntentKey.NOTE_UUID;
import static com.moyang.commons.constant.Constants.NoteEditStatus.EDIT;
import static com.moyang.commons.constant.Constants.NoteEditStatus.SHOW_DETAIL;
import static com.moyang.mote.commons.FolderConstants.FOLDER_ALL_UUID;
import static com.moyang.mote.edit.image.ImageHelper.TAKE_PHOTO_TMP_FILENAME;
import static com.moyang.mote.utils.MoUtils.MOTE_AUTHORITY;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

import androidx.annotation.MainThread;
import androidx.core.content.FileProvider;
import androidx.lifecycle.ViewModelProvider;

import com.moyang.commons.constant.Constants;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.commons.manager.KeyBoardListener;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.databinding.FragmentMoteEditBinding;
import com.moyang.mote.edit.image.ImageElement;
import com.moyang.mote.edit.image.ImageHelper;
import com.moyang.mote.edit.text.TextStyle;
import com.moyang.mote.edit.webview.IWebViewInterface;
import com.moyang.mote.edit.webview.WebViewBright;
import com.moyang.mote.utils.FileUtils;
import com.moyang.mote.utils.MoUtils;
import com.moyang.mote.utils.MsonUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * @author moyang
 */
public class MoteEditFragment extends BaseFragment<FragmentMoteEditBinding,MoteEditViewModel>
        implements IEditCallBack,OnEditorMenuClick {

    private static final String TAG = "MoteEditFragment";

    private IWebViewInterface mWebViewBright;

    KeyBoardListener keyBoardListener;

    private int mCurrentEditMode;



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
        initEditor();
        initToolBar();
        initWebView();
        initEditorMenu();
        mViewModel.setEditCallBack(this);
        registerKeyBoardListener();
    }

    @Override
    public void handleIntent(Intent activityIntent) {
        String noteUuid = activityIntent.getStringExtra(NOTE_UUID);
        mViewModel.setNoteUuid(noteUuid);
        mCurrentEditMode = activityIntent.getIntExtra(EDIT_STATUS, SHOW_DETAIL);
    }

    @Override
    protected void handleArguments(Bundle args) {
        super.handleArguments(args);
        // 获取文件夹Uuid和文件夹名
        String folderUuid = args.getString(FOLDER_UUID, FOLDER_ALL_UUID);
        String folderName = args.getString(FOLDER_NAME, MoUtils.getString(R.string.default_folder_all));
        mViewModel.setFolderInfo(folderUuid, folderName);
    }

    @Override
    public void onResume() {
        super.onResume();
        changeEditMode(mCurrentEditMode);
    }

    public void resetAll(String uuid) {
        mCurrentEditMode = SHOW_DETAIL;
        changeEditMode(mCurrentEditMode);
        mViewModel.setNoteUuid(uuid);
        initEditor();
    }

    private void changeEditMode(int editMode) {
        Log.i(TAG, "changeEditMode " + editMode);
        mCurrentEditMode = editMode;
        mDataBinding.moToolbar.showAppToolBar(isEditStatus());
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

    @Override
    public void onUndoChange(boolean isCanUndo) {
         mDataBinding.moToolbar.refreshUndo(isCanUndo);
    }

    @Override
    public void onRedoChange(boolean isCanRedo) {
         mDataBinding.moToolbar.refreshRedo(isCanRedo);
    }

    @Override
    public void onClickEditor() {
        Log.i(TAG, "onClickEditor ");
        if (mDataBinding.moEditorPanel.isOpened()) {
            mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.DEFAULT);
            mDataBinding.moEditorMenu.reset();
        }
    }

    private void initWebView() {
        mDataBinding.moWebView.setOnFocusChangeListener(new View.OnFocusChangeListener() {

            @Override
            public void onFocusChange(View v, boolean hasFocus) {

            }
        });
//        mDataBinding.moWebView.setOnDragListener(new View.OnDragListener() {
//            @Override
//            public boolean onDrag(View v, DragEvent event) {
//                return false;
//            }
//        });
    }

    private void initEditor() {
        String uuid = mViewModel.getNoteUuid();
        if (!TextUtils.isEmpty(uuid)) {
            // 打开一篇笔记
            openNote(uuid);
        } else {
            // 新建一篇笔记
            createNote();
        }
    }

    private void openNote(String uuid) {
        mViewModel.loadNoteByUuid(uuid);
    }

    private void createNote() {
        mViewModel.createNote();
        mDataBinding.moWebView.setPageListener(() -> {
            mWebViewBright.renderMote(false, !isEditStatus(), "");
        });
    }

    @Override
    public void renderMoEditor(String data, boolean isHtml) {
        // 笔记内容变化更新UI
        Log.i(TAG ,"renderMoEditor data === " + data);
        mDataBinding.moWebView.setPageListener(() -> {
            mWebViewBright.renderMote(isHtml, !isEditStatus(), data);
        });
    }

    private void initWebBridge() {
        mWebViewBright = new WebViewBright(mDataBinding.moWebView, this);
    }

    private void initToolBar() {
        mDataBinding.moToolbar.initAtEdit(this, mViewModel.getUndoRedoViewModel(), getViewLifecycleOwner());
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

    @Override
    public void clickShare() {

    }

    /**
     * 打开相机拍照完成回调
     */
    public void onTakePhotoSuccess() {
        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        File fromFile = new File(currentActivity.getExternalCacheDir(), TAKE_PHOTO_TMP_FILENAME);
        String noteUuid = mViewModel.getNoteUuid();
        String imageFileName = MoUtils.getOneImageName();
        File toFile = MoUtils.getNoteFile(getContext(), noteUuid, imageFileName);
        FileUtils.moveFile(fromFile, toFile);
        if (!FileUtils.isFile(toFile)) {
            Log.i(TAG, "onTakePhotoSuccess but move file is fail");
            return;
        }
        assert toFile != null;
        Uri uri = FileProvider.getUriForFile(getContext(), MOTE_AUTHORITY, toFile);
        Log.i(TAG, "addImage uri == " + uri);
        String uuid = MoUtils.getImageUuid(imageFileName);
        ImageElement imageElement = new ImageElement(uuid, uri.toString());
        Log.i(TAG, "addImage getImageUuid == " + MoUtils.getImageUuid(imageFileName));
        if (mWebViewBright != null) {
            mWebViewBright.addImage(imageElement);
        }
    }

    public void onSelectPictureSuccess(Intent data) {
        if (data == null || data.getClipData() == null) {
            return;
        }
        ClipData clipData = data.getClipData();
        int itemCount = clipData.getItemCount();
        List<Uri> uris = new ArrayList<>(itemCount);
        for (int i = 0; i < itemCount; i++) {
            ClipData.Item item = clipData.getItemAt(i);
            Uri itemUri = item.getUri();
            if (MoUtils.isAvailableUri(itemUri)) {
                uris.add(itemUri);
            }
        }
        String noteUuid = mViewModel.getNoteUuid();
        ImageHelper.startAddImages(noteUuid, uris, resultList -> {
            // 添加图片到笔记
            List<ImageElement> imageElementList = new ArrayList<>();
            for (ImageHelper.ImageTaskResult result : resultList) {
                ImageElement imageElement = new ImageElement(result.getImgUuid(), result.getUri().toString());
                imageElementList.add(imageElement);
            }
//            if (resultList.size() > 0) {
//                String imageFileName = MoUtils.getImageFileName(resultList.get(0).getImgUuid());
//                ThumbnailUtils.saveNoteThumbnailImage(noteUuid, imageFileName);
//            }

            if (mWebViewBright != null) {
                mWebViewBright.addImageList(imageElementList);
            }
        });
    }

}