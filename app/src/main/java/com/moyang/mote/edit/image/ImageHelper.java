package com.moyang.mote.edit.image;

import static com.moyang.commons.constant.Constants.ActivityResult.CODE_TAKE_PHOTO;
import static com.moyang.mote.utils.MoUtils.MOTE_AUTHORITY;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;

import androidx.core.content.FileProvider;

import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.utils.FileUtils;

import java.io.File;

/**
 * @Description: 图片工具类
 * @author: moyang
 * @date: 2023/2/10 23:48
 */
public class ImageHelper {

    public static final String TAKE_PHOTO_TMP_FILENAME = "take_photo_result_tmp.jpg";

    public static void takePhoto() {
        Intent intent = new Intent();
        // 照相机拍照
        intent.setAction(MediaStore.ACTION_IMAGE_CAPTURE);

        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        File file = FileUtils.createFile(currentActivity.getExternalCacheDir(), TAKE_PHOTO_TMP_FILENAME);
        Uri uri = FileProvider.getUriForFile(currentActivity, MOTE_AUTHORITY, file);
        Log.i("lcy","uri == " + uri);
        intent.putExtra(MediaStore.EXTRA_OUTPUT, uri);
        currentActivity.startActivityForResult(intent, CODE_TAKE_PHOTO);
    }
}
