package com.moyang.mote.send;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moyang.mote.R;

/**
 * @Description: 底部滑动面板
 * @author: moyang
 * @date: 2023/9/12 0:29
 */
public class MoBottomSheetDialog extends BottomSheetDialog {

    private static final int SHARE_PEEK_HEIGHT = 960;

    private ImageView mIcon;

    private Spinner mSpinner;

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
        mIcon = findViewById(R.id.share_icon);
        mSpinner = findViewById(R.id.share_type_spinner);
        initShareType();
        final BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        initByBehavior(behavior);
    }

    private void initShareType() {
        ShareTypeAdapter shareTypeAdapter = new ShareTypeAdapter(getContext());
        mSpinner.setAdapter(shareTypeAdapter);
    }

    private void initByBehavior(@NonNull BottomSheetBehavior<FrameLayout> behavior) {
        behavior.setDraggable(true);
        behavior.setPeekHeight(SHARE_PEEK_HEIGHT);
        behavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
            @Override
            public void onStateChanged(@NonNull View bottomSheet, int newState) {
                if (newState == BottomSheetBehavior.STATE_COLLAPSED) {
                    mIcon.setRotation(0);
                } else if (newState == BottomSheetBehavior.STATE_EXPANDED){
                    mIcon.setRotation(180);
                }
                Log.i("mono", "onStateChanged === " + newState);
            }

            @Override
            public void onSlide(@NonNull View bottomSheet, float slideOffset) {
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
    }
}
