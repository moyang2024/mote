package com.moyang.mote.utils;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import com.moyang.mote.commons.manager.MoActivityManager;

/**
 * @Description: 输入法和外接键盘
 * @author: moyang
 * @date: 2023/10/28 23:25
 */
public class MoInputUtils {

    private static final String TAG = "MoInputUtils";

    /**
     * 软键盘拉起与退去时间
     */
    public static final int SOFT_INPUT_TIME = 200;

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

    /**
     * 拉起键盘(延迟200ms)
     * @param focusView 聚焦的View
     */
    public static void showSoftInputDelay(View focusView) {
        if (focusView == null) {
            Log.e(TAG, "showSoftInputDelay focusView is null.");
            return;
        }
        Log.i(TAG, "showSoftInputDelay");
        Activity activity = MoActivityManager.getInstance().getCurrentActivity();
        if (activity != null) {
            focusView.postDelayed(new Runnable() {
                @Override
                public void run() {
                    InputMethodManager imm =
                            (InputMethodManager)activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.showSoftInput(focusView, InputMethodManager.SHOW_IMPLICIT);
                }
            }, SOFT_INPUT_TIME);
        }
    }
}
