package com.moyang.mote.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;

import com.moyang.mote.R;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/9 20:02
 */
public class DeleteDialog extends AlertDialog {
    private DialogClickListener mClickListener;
    private Button btnOk;
    private Button btnCancel;
    public DeleteDialog(Context context) {
        super(context);
    }

    public DeleteDialog(Context context, boolean cancelable, OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
    }

    public DeleteDialog(Context context, int themeResId) {
        super(context, themeResId);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_delete_note);
        this.btnOk = findViewById(R.id.dialog_ok);
        this.btnCancel = findViewById(R.id.dialog_cancel);
        initView();
        Window window = this.getWindow();
        if (window != null) {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            //设置dialog在界面中的属性
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
            //背景全透明
            window.setDimAmount(0f);
            window.setStatusBarColor(getContext().getColor(R.color.color_bg_gray));

        }
    }

    public void setClickListener(DialogClickListener clickListener) {
        this.mClickListener = clickListener;
    }

    private void initView() {
        if (btnOk != null) {
            btnOk.setOnClickListener(v -> {
                if (mClickListener != null) {
                    mClickListener.onOk();
                }
                this.dismiss();
            });
        }
        if (btnCancel != null) {
            btnCancel.setOnClickListener(v -> {
                if (mClickListener != null) {
                    mClickListener.onCancel();
                }
                this.dismiss();
            });
        }

    }

    public static interface DialogClickListener {
        void onOk();
        default void onCancel() {}
    }
}
