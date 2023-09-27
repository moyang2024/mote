package com.moyang.mote.ui;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;

import com.moyang.mote.R;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/9 20:02
 */
public class ConfirmDialog extends AlertDialog {
    private DialogDataListener mDataListener;
    private Button btnOk;
    private Button btnCancel;
    private TextView tipText;

    public ConfirmDialog(Context context, int themeResId) {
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
        MoDialogUseCase.settingDialogWindow(this.getWindow());
    }

    public void setDataListener(DialogDataListener dataListener) {
        this.mDataListener = dataListener;
    }

    @SuppressLint("StringFormatInvalid")
    private void initView() {
        if (tipText != null) {
            String title = mDataListener == null ? null : mDataListener.getDialogTitle();
            if (!TextUtils.isEmpty(title)) {
                tipText.setText(title);
            } else {
                tipText.setText("");
            }
        }
        if (btnOk != null) {
            btnOk.setOnClickListener(v -> {
                if (mDataListener != null) {
                    mDataListener.onOk();
                }
                this.dismiss();
            });
        }
        if (btnCancel != null) {
            btnCancel.setOnClickListener(v -> {
                if (mDataListener != null) {
                    mDataListener.onCancel();
                }
                this.dismiss();
            });
        }

    }

}
