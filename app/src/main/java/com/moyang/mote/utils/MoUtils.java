package com.moyang.mote.utils;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import com.moyang.mote.commons.manager.MoActivityManager;

/**
 * @Description: 墨阳笔记全局工具类
 * @author: moyang
 * @date: 2022/7/21 0:29
 */
public class MoUtils {

    private static final String TAG = "MoUtils";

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
            Log.i(TAG, "showSoftInput focusView is " + focusView);
            if (focusView == null) {
                Log.e(TAG, "showSoftInput focusView is null.");
                return;
            }
            imm.showSoftInput(focusView, InputMethodManager.SHOW_FORCED);
        }

    }
}
