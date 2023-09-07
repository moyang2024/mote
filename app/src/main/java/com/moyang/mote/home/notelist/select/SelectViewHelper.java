package com.moyang.mote.home.notelist.select;

import android.view.View;

/**
 * @Description: 选择view
 * @author: moyang
 * @date: 2023/9/7 22:30
 */
public class SelectViewHelper {
    private static final float DISABLE_ALPHA = 0.33f;

    public static void setEnableOnLayout(View view, boolean enable) {
        if (view == null) {
            return;
        }
        view.setAlpha(enable ? 1 : DISABLE_ALPHA);
        view.setEnabled(enable);
    }

    public static void setEnableOnClickView(View view, boolean enable) {
        if (view == null) {
            return;
        }
        view.setAlpha(enable ? 1 : DISABLE_ALPHA);
        view.setEnabled(enable);
        view.setClickable(enable);
        view.setFocusable(enable);
    }
}
