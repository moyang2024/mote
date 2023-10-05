package com.moyang.mote.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;

import com.moyang.mote.R;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/10/5 17:05
 */
public class RenameDialog extends AlertDialog {
    private static final int TIME_DELAY = 200;

    private TextView mBtnCancel;

    private TextView mBtnDone;

    private DialogDataListener mDataListener;

    private MoClearEditText mEditText;

    private String mFolderName;

    protected RenameDialog(Context context, int themeResId) {
        super(context, themeResId);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_rename_folder);
        MoDialogUseCase.settingDialogWindow(this.getWindow());
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM);
        mEditText = findViewById(R.id.folder_rename);
        mBtnCancel = findViewById(R.id.dialog_cancel);
        mBtnDone = findViewById(R.id.dialog_ok);
        init();
    }

    public void setClickListener(DialogDataListener dialogClickListener, String defaultName) {
        this.mDataListener  = dialogClickListener;
        mFolderName = defaultName;
    }

    private void init() {
        if (mEditText != null) {
            mEditText.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable s) {
                    mFolderName = s.toString();
                }
            });
        }
        if (mBtnCancel != null) {
            mBtnCancel.setOnClickListener(v -> {
                if (mDataListener != null) {
                    mDataListener.onCancel();
                }
                this.dismiss();
            });
        }
        if (mBtnDone != null) {
            mBtnDone.setOnClickListener(v -> {
                if (mDataListener != null && mDataListener.checkDuplicate(mFolderName)) {
                    Toast.makeText(getContext(), R.string.duplicate_name_tips, Toast.LENGTH_LONG).show();
                    return;
                }
                if (mDataListener != null) {
                    mDataListener.onOk(mFolderName);
                }
                this.dismiss();
            });
        }
    }

    @Override
    public void show() {
        super.show();
        if (mEditText != null) {
            mEditText.setText(mFolderName);
            mEditText.requestFocus();
            mEditText.selectAll();
            mEditText.postDelayed(() -> {
                if (getContext() != null) {
                    InputMethodManager imm =
                            (InputMethodManager) getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.showSoftInput(mEditText, InputMethodManager.SHOW_IMPLICIT);
                }
            }, TIME_DELAY);
        }
    }
}
