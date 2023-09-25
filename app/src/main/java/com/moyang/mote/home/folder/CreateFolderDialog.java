package com.moyang.mote.home.folder;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moyang.mote.R;
import com.moyang.mote.ui.DialogClickListener;
import com.moyang.mote.ui.MoClearEditText;
import com.moyang.mote.ui.MoDialogUseCase;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/24 16:03
 */
public class CreateFolderDialog extends BottomSheetDialog {
    private static final String TAG = "CreateFolderDialog";
    private static final int FOLDER_PEEK_HEIGHT = 800;
    private static final int TIME_DELAY = 200;

    private TextView mBtnCancel;

    private TextView mBtnDone;

    private MoClearEditText mEditText;

    private String mFolderName;

    private DialogClickListener mClickListener;

    public CreateFolderDialog(@NonNull Context context, int theme) {
        super(context, theme);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_create_folder);
        // 基础设置
        MoDialogUseCase.settingDialogWindow(this.getWindow());
        mEditText = findViewById(R.id.folder_edit);
        mBtnCancel = findViewById(R.id.btn_cancel);
        mBtnDone = findViewById(R.id.btn_done);
        final BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        initByBehavior(behavior);
        init();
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
                if (mClickListener != null) {
                    mClickListener.onCancel();
                }
                this.dismiss();
            });
        }
        if (mBtnDone != null) {
            mBtnDone.setOnClickListener(v -> {
                if (mClickListener != null && mClickListener.checkDuplicate(mFolderName)) {
                    Toast.makeText(getContext(), R.string.duplicate_name_tips, Toast.LENGTH_LONG).show();
                    return;
                }
                if (mClickListener != null) {
                    mClickListener.onOk(mFolderName);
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

    private void initByBehavior(@NonNull BottomSheetBehavior<FrameLayout> behavior) {
        behavior.setDraggable(true);
        behavior.setPeekHeight(FOLDER_PEEK_HEIGHT);
        behavior.setSkipCollapsed(true);
        behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
        behavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
            @Override
            public void onStateChanged(@NonNull View bottomSheet, int newState) {
                Log.i(TAG, "onStateChanged");
            }

            @Override
            public void onSlide(@NonNull View bottomSheet, float slideOffset) {
            }
        });
    }

    public void setClickListener(DialogClickListener dialogClickListener, String defaultName) {
        this.mClickListener  = dialogClickListener;
        mFolderName = defaultName;
    }
}
