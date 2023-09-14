package com.moyang.mote.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moyang.mote.R;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_bottom_sheet_share);
        Window window = this.getWindow();
        if (window != null) {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            //设置dialog在界面中的属性
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
            //背景全透明
            window.setDimAmount(0f);
        }
    }
}
