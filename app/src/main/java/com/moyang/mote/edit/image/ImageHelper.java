package com.moyang.mote.edit.image;

import static com.moyang.commons.constant.Constants.ActivityResult.CODE_SELECT_PICTURE;
import static com.moyang.commons.constant.Constants.ActivityResult.CODE_TAKE_PHOTO;
import static com.moyang.mote.utils.MoUtils.MOTE_AUTHORITY;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;

import androidx.core.content.FileProvider;

import com.moyang.commons.async.MoAsyncTask;
import com.moyang.commons.async.ThreadManager;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.ui.MoLoadingDialog;
import com.moyang.mote.utils.FileUtils;
import com.moyang.mote.utils.MoUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 图片工具类
 * @author: moyang
 * @date: 2023/2/10 23:48
 */
public class ImageHelper {

    public static final String TAKE_PHOTO_TMP_FILENAME = "take_photo_result_tmp.jpg";
    private static final String TAG = "ImageHelper";
    private static MoLoadingDialog mLoadingDialog;

    /**
     * 拍照
     */
    public static void takePhoto() {
        Intent intent = new Intent();
        // 照相机拍照
        intent.setAction(MediaStore.ACTION_IMAGE_CAPTURE);

        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        File file = FileUtils.createFile(currentActivity.getExternalCacheDir(), TAKE_PHOTO_TMP_FILENAME);
        Uri uri = FileProvider.getUriForFile(currentActivity, MOTE_AUTHORITY, file);
        Log.i(TAG,"takePhoto uri == " + uri);
        intent.putExtra(MediaStore.EXTRA_OUTPUT, uri);
        currentActivity.startActivityForResult(intent, CODE_TAKE_PHOTO);
    }

    /**
     * 调用系统图库选择图片
     */
    public static void selectPicture() {
        Log.i(TAG,"selectPicture");

        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        //第二个参数：1，用来表示是哪一个startActivityForResult发起的，以便回调分别。回调中的requestCode
        currentActivity.startActivityForResult(intent, CODE_SELECT_PICTURE);
    }

    public static void startAddImages(String noteUuid, List<Uri> uris, ImageTaskCallBack taskCallBack){
        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        if (!MoLoadingDialog.isLoading()) {
            mLoadingDialog = new MoLoadingDialog(currentActivity);
            mLoadingDialog.startLoading();
        }
        ImageTaskParam imageTaskParam = new ImageTaskParam(noteUuid, uris, taskCallBack);
        ThreadManager.getInstance().enqueue(new MoAsyncTask<ImageTaskParam, List<ImageTaskResult>>(imageTaskParam) {
            private ImageTaskCallBack mImageTaskCallBack;
            @Override
            protected List<ImageTaskResult> doInBackground(ImageTaskParam param) {
                List<ImageTaskResult> resultList = new ArrayList<>();
                if (param == null) {
                    return resultList;
                }
                mImageTaskCallBack = param.callBack;
                Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
                for (Uri uri : param.uris) {
                    String path = FileUtils.getRealPathFromUri(currentActivity, uri);
                    File fromFile = new File(path);
                    String imageFileName = MoUtils.getOneImageName();
                    File toFile = MoUtils.getNoteFile(currentActivity, param.noteUuid, imageFileName);
                    FileUtils.copyFile(fromFile, toFile);
                    if (!FileUtils.isFile(toFile)) {
                        Log.i(TAG, "ImageTask copyFile file is fail");
                        continue;
                    }
                    Uri moteUri = FileProvider.getUriForFile(currentActivity, MOTE_AUTHORITY, toFile);
                    String uuid = MoUtils.getImageUuid(imageFileName);
                    ImageTaskResult result = new ImageTaskResult(uuid, moteUri);
                    resultList.add(result);
                }
                return resultList;
            }

            @Override
            protected void onPostExecute(List<ImageTaskResult> resultList) {
                super.onPostExecute(resultList);
                if (mImageTaskCallBack != null) {
                    mImageTaskCallBack.onImageTaskFinish(resultList);
                }
                if (mLoadingDialog != null) {
                    mLoadingDialog.endLoading();
                }
            }
        });
    }

    private static class ImageTaskParam {
        private final String noteUuid;
        private final List<Uri> uris;
        private final ImageTaskCallBack callBack;

        public ImageTaskParam(String noteUuid, List<Uri> uris, ImageTaskCallBack callBack) {
            this.noteUuid = noteUuid;
            this.uris = uris;
            this.callBack = callBack;
        }
    }

    public static class ImageTaskResult {
        private final String imgUuid;
        private final Uri uri;

        public ImageTaskResult(String imgUuid, Uri uri) {
            this.imgUuid = imgUuid;
            this.uri = uri;
        }

        public String getImgUuid() {
            return imgUuid;
        }

        public Uri getUri() {
            return uri;
        }

        @Override
        public String toString() {
            return "ImageTaskResult{" +
                    "imgUuid='" + imgUuid + '\'' +
                    ", uri=" + uri +
                    '}';
        }
    }


    public static interface ImageTaskCallBack {
        /**
         * 图片添加到笔记中后回调
         * @param uriList 可访问的图片地址content://
         */
        void onImageTaskFinish(List<ImageTaskResult> uriList);
    }
}
