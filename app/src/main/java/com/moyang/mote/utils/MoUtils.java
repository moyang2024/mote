package com.moyang.mote.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.Toast;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;

import com.moyang.mote.MoteApplication;
import com.moyang.mote.R;
import com.moyang.mote.commons.manager.MoActivityManager;

import java.io.File;
import java.util.UUID;

/**
 * @Description: 墨阳笔记全局工具类
 * @author: moyang
 * @date: 2022/7/21 0:29
 */
public class MoUtils {

    private static long lastToastTime = -1;

    /**
     * 软键盘拉起与退去时间
     */
    public static final int SOFT_INPUT_TIME = 200;

    public static final String MOTE_AUTHORITY = "com.moyang.mote.fileProvider";

    private static final String TAG = "MoUtils";

    private static final String SEPARATOR = "-";

    private static final String FOLDER_NAME_PRE = "folder";

    private static final String NOTE_NAME_PRE = "mote";

    private static final String IMG_NAME_PRE = "img";

    private static final String IMG_TYPE_JPG = ".jpg";


    /**
     * 隐藏键盘
     */
    public static void hideSoftInput() {
        Log.i(TAG, "hideSoftInput");
        Activity activity = MoActivityManager.getInstance().getCurrentActivity();
        if (activity != null) {
            InputMethodManager imm =
                    (InputMethodManager)activity.getSystemService(Context.INPUT_METHOD_SERVICE);
            View focusView = activity.getCurrentFocus();
            if (focusView == null) {
                Log.e(TAG, "hideSoftInput focusView is null.");
                return;
            }
            imm.hideSoftInputFromWindow(focusView.getWindowToken(), 0);
        }
    }

    /**
     * 隐藏键盘&&清理焦点
     */
    public static void hideSoftInputAndClearFocus() {
        Log.i(TAG, "hideSoftInputAndClearFocus");
        Activity activity = MoActivityManager.getInstance().getCurrentActivity();
        if (activity != null) {
            InputMethodManager imm =
                    (InputMethodManager)activity.getSystemService(Context.INPUT_METHOD_SERVICE);
            View focusView = activity.getCurrentFocus();
            if (focusView == null) {
                Log.e(TAG, "hideSoftInputAndClearFocus focusView is null.");
                return;
            }
            focusView.clearFocus();
            imm.hideSoftInputFromWindow(focusView.getWindowToken(), 0);
        }
    }

    /**
     * 拉起键盘(立即)
     */
    public static void showSoftInput() {
        Log.i(TAG, "showSoftInput");
        Activity activity = MoActivityManager.getInstance().getCurrentActivity();
        if (activity != null) {
            InputMethodManager imm =
                    (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
            View focusView = activity.getCurrentFocus();
            if (focusView == null) {
                Log.e(TAG, "showSoftInput focusView is null.");
                return;
            }
            imm.showSoftInput(focusView, InputMethodManager.SHOW_IMPLICIT);
        }

    }

    public static String getMoteUuid() {
        UUID fullUuid = UUID.randomUUID();
        String[] uuids = fullUuid.toString().split(SEPARATOR);
        // 笔记的uuid格式为 mote-[时间戳]-[8位uuid]
        return NOTE_NAME_PRE + SEPARATOR + System.currentTimeMillis() + SEPARATOR + uuids[0];
    }

    public static String getFolderUuid() {
        UUID fullUuid = UUID.randomUUID();
        String[] uuids = fullUuid.toString().split(SEPARATOR);
        // 笔记的uuid格式为 mote-[时间戳]-[8位uuid]
        return FOLDER_NAME_PRE + SEPARATOR + System.currentTimeMillis() + SEPARATOR + uuids[0];
    }

    public static String getOneImageName() {
        UUID fullUuid = UUID.randomUUID();
        String[] uuids = fullUuid.toString().split(SEPARATOR);
        // 图片文件的名字格式为 img-[时间戳]-[8位uuid].jpg
        return IMG_NAME_PRE + SEPARATOR + System.currentTimeMillis() + SEPARATOR + uuids[0] + IMG_TYPE_JPG;
    }

    public static File getNoteFile(Context context, String noteUuid, String fileName) {
        if (context == null) {
            return null;
        }
        File noteDir = getNoteFile(context, noteUuid);
        return new File(noteDir, fileName);
    }

    public static File getNoteFile(Context context, String noteUuid) {
        if (context == null) {
            return null;
        }
        File contextDir = context.getDir(NOTE_NAME_PRE, Context.MODE_PRIVATE);
        return FileUtils.createDirIfNotExist(contextDir, noteUuid);
    }

    public static String getImageUuid(String imageFileName) {
        if (TextUtils.isEmpty(imageFileName)) {
            return "";
        }
        int startIndex = IMG_NAME_PRE.length() + 1;
        int endIndex = imageFileName.indexOf(".");
        return imageFileName.substring(startIndex, endIndex);
    }

    public static String getImageFileName(String imageUuid) {
        if (TextUtils.isEmpty(imageUuid)) {
            return "";
        }
        return IMG_NAME_PRE + SEPARATOR + imageUuid + IMG_TYPE_JPG;
    }

    public static boolean isAvailableUri(Uri itemUri) {
        if (itemUri == null || TextUtils.isEmpty(itemUri.toString())) {
            return false;
        }
        return true;
    }

    /**
     * 是否是合法网址
     *
     * @param urlString 网址
     * @return 是否合法
     */
    public static boolean isAvailableUrl(String urlString) {
        if (TextUtils.isEmpty(urlString)) {
            return false;
        }
        return URLUtil.isValidUrl(urlString) && Patterns.WEB_URL.matcher(urlString).matches();
    }

    public static int getVisibilityValue(boolean flag) {
        return flag ? View.VISIBLE : View.GONE;
    }

    public static String getAppLabel() {
        return MoteApplication.getContext().getString(R.string.app_name);
    }

    public static boolean showToast(String content) {
        long now = System.currentTimeMillis();
        if (now - lastToastTime > DateUtils.SECOND_IN_MILLIS) {
            Toast.makeText(MoteApplication.getContext(), content, Toast.LENGTH_SHORT).show();
            lastToastTime = now;
            return true;
        } else {
            return false;
        }
    }

    public static String getString(@StringRes int strId) {
        return MoteApplication.getContext().getString(strId);
    }

    public static String getString(@StringRes int strId, Object... format) {
        return MoteApplication.getContext().getString(strId, format);
    }

    public static Drawable getDrawable(@DrawableRes int resId) {
        return AppCompatResources.getDrawable(MoteApplication.getContext(), resId);
    }
}
