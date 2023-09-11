package com.moyang.mote.ui;

import android.content.Context;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialog;

/**
 * @Description: 底部滑动面板
 * @author: moyang
 * @date: 2023/9/12 0:29
 */
public class MoBottomSheetDialog extends BottomSheetDialog {
    public MoBottomSheetDialog(@NonNull Context context) {
        super(context);
    }

    public MoBottomSheetDialog(@NonNull Context context, int theme) {
        super(context, theme);
    }

    protected MoBottomSheetDialog(@NonNull Context context, boolean cancelable, OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
    }
}
