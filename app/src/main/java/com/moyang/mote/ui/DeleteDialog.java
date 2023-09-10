package com.moyang.mote.ui;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;

import com.moyang.mote.R;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/9 20:02
 */
public class DeleteDialog extends AlertDialog {
    private DialogClickListener mClickListener;
    private int size;
    private Button btnOk;
    private Button btnCancel;
    private TextView tipText;

    public DeleteDialog(Context context, int themeResId) {
        super(context, themeResId);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_delete_note);
        this.btnOk = findViewById(R.id.dialog_ok);
        this.btnCancel = findViewById(R.id.dialog_cancel);
        this.tipText = findViewById(R.id.delete_item_tips);
        initView();
        Window window = this.getWindow();
        if (window != null) {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            //设置dialog在界面中的属性
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
            //背景全透明
            window.setDimAmount(0f);
        }
    }

    public void setClickListener(DialogClickListener clickListener, int size) {
        this.mClickListener = clickListener;
        this.size = size;
    }

    @SuppressLint("StringFormatInvalid")
    private void initView() {
        if (tipText != null && size > 0) {
            String deleteTipStr = size != 1 ?
                    getContext().getString(R.string.delete_notes_tip, size)
                    : getContext().getString(R.string.delete_note_tip);
            tipText.setText(deleteTipStr);
        }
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
