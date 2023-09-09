package com.moyang.mote.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.moyang.mote.R;

/**
 * @Description: 加载等待对话框
 * @author: moyang
 * @date: 2023/3/30 23:51
 */
public class MoLoadingDialog extends AlertDialog {

    private static boolean mLoading;

    public MoLoadingDialog(@NonNull Context context) {
        super(context);
    }

    public MoLoadingDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
    }

    protected MoLoadingDialog(@NonNull Context context, boolean cancelable, @Nullable OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
    }

    public static boolean isLoading() {
        return mLoading;
    }

    public void startLoading() {
        if (mLoading) {
            return;
        }
        this.getWindow().setBackgroundDrawable(new ColorDrawable());
        this.setCancelable(false);
        this.setOnKeyListener(new DialogInterface.OnKeyListener() {
            @Override
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                if (keyCode == KeyEvent.KEYCODE_SEARCH || keyCode == KeyEvent.KEYCODE_BACK) {
                    return true;
                }
                return false;
            }
        });
        this.show();
        this.setContentView(R.layout.loading_alert);
        this.setCanceledOnTouchOutside(false);
    }

    public void endLoading() {
        this.dismiss();
    }
}
