package com.moyang.mote.home.folder;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;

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

    private static final int FOLDER_PEEK_HEIGHT = 800;

    private MoClearEditText mEditText;

    private String mFolderName;

    public CreateFolderDialog(@NonNull Context context) {
        super(context);
    }

    public CreateFolderDialog(@NonNull Context context, int theme) {
        super(context, theme);
    }

    protected CreateFolderDialog(@NonNull Context context, boolean cancelable, OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_create_folder);
        // 基础设置
        MoDialogUseCase.settingDialogWindow(this.getWindow());
        mEditText = findViewById(R.id.folder_edit);
        final BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        initByBehavior(behavior);
        initData();
    }

    private void initData() {
        if (mEditText != null) {
            mEditText.setText(mFolderName);
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
    }

    private void initByBehavior(@NonNull BottomSheetBehavior<FrameLayout> behavior) {
        behavior.setDraggable(true);
        behavior.setPeekHeight(FOLDER_PEEK_HEIGHT);
        behavior.setSkipCollapsed(true);
        behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
        behavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
            @Override
            public void onStateChanged(@NonNull View bottomSheet, int newState) {
            }

            @Override
            public void onSlide(@NonNull View bottomSheet, float slideOffset) {
            }
        });
    }

    public void setClickListener(DialogClickListener dialogClickListener, String defaultName) {
        mFolderName = defaultName;
    }
}
