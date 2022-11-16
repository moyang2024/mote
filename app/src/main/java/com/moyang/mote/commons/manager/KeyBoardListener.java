package com.moyang.mote.commons.manager;

import android.app.Activity;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;

import java.lang.ref.WeakReference;

/**
 * @Description: 键盘监听
 * @author: moyang
 * @date: 2022/11/11 22:35
 */
public class KeyBoardListener {
    private static final String TAG = "KeyBoardListener";

    private static final int MIN_KEY_BOARD_HEIGHT = 200;
    /**
     * 避免内存泄漏，使用弱引用
     */
    private WeakReference<Activity> weakActivity = null;
    private boolean isKeyBoardActive = false;
    private OnKeyBoardChangeListener onKeyBoardChangeListener;
    private final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener =
            new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (isActivityInValid() || onKeyBoardChangeListener == null) {
                        return;
                    }
                    try {
                        Rect rect = new Rect();
                        View decorView = weakActivity.get().getWindow().getDecorView();
                        decorView.getWindowVisibleDisplayFrame(rect);
                        int screenHeight = decorView.getHeight();
                        int keyBoardHeight = screenHeight - rect.bottom;
                        boolean changeActive = keyBoardHeight >= MIN_KEY_BOARD_HEIGHT;
                        if (changeActive != isKeyBoardActive) {
                            onKeyBoardChangeListener.onKeyBoardStateChange(changeActive, keyBoardHeight);
                            isKeyBoardActive = changeActive;
                        }
                    } catch (Exception e) {
                        Log.e(TAG, "onGlobalLayout error:" + e.getMessage());
                    }
                }
            };

    public KeyBoardListener(Activity activity) {
        if (activity == null) {
            return;
        }
        weakActivity = new WeakReference<>(activity);
        try {
            //设置后才可以监听到软键盘的弹出,此处不能设置SOFT_INPUT_ADJUST_UNSPECIFIED或者SOFT_INPUT_STATE_UNSPECIFIED，其他都可以.
            activity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

            View content = weakActivity.get().findViewById(android.R.id.content);
            content.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (Exception e) {
            Log.e(TAG, "KeyBoardListenerHelper error:" + e.getMessage());
        }
    }

    /**
     * 在不使用的时候需要及时销毁，避免内存泄漏或造成额外开销
     */
    public void destroy() {
        Log.i(TAG, "destroy");
        if (isActivityInValid()) {
            return;
        }
        try {
            View content = weakActivity.get().findViewById(android.R.id.content);
            content.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (Exception e) {
            Log.e(TAG, "destroy error:" + e.getMessage());
        }
    }

    public void setOnKeyBoardChangeListener(OnKeyBoardChangeListener listener) {
        Log.i(TAG, "setOnKeyBoardChangeListener");
        this.onKeyBoardChangeListener = listener;
    }

    public interface OnKeyBoardChangeListener {

        /**
         * 键盘状态变化
         * @param isShow 键盘是否弹起
         * @param keyBoardHeight 键盘高度
         */
        void onKeyBoardStateChange(boolean isShow, int keyBoardHeight);
    }

    public boolean isActivityInValid() {
        return weakActivity == null || weakActivity.get() == null;
    }

}
