package com.moyang.mote.ui.main;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;

import com.moyang.mote.R;
import com.moyang.mote.utils.DensityUtils;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/7/1 12:29
 */
public class MoCoordinatorToolBar extends Toolbar {

    private TextView mFolderTitle;

    private ImageView mBackView;

    private TextView mFolderName;

    private ToolBarListener mToolBarListener;

    public MoCoordinatorToolBar(@NonNull Context context) {
        this(context, null);
    }

    public MoCoordinatorToolBar(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, R.attr.toolbarStyle);
    }

    public MoCoordinatorToolBar(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        mFolderTitle = findViewById(R.id.toolbar_list_title);
        mBackView = findViewById(R.id.back_view);
        mFolderName = findViewById(R.id.show_folder_name);
    }

    private void init() {

    }

    public void setFolderTitle(int visible) {
        if (mFolderTitle != null) {
            mFolderTitle.setVisibility(visible);
        }
    }

    public void onMultiSelectStateChange(boolean checkState) {
        if (mBackView != null) {
            mBackView.setImageResource(checkState ? R.drawable.ic_quit : R.drawable.ic_baseline_arrow_back_ios_24);
            int padding = checkState ? 0 : DensityUtils.dip2px(getContext(), 7);
            mBackView.setPadding(0, padding, 0, padding);
            mFolderName.setVisibility(checkState ? GONE : VISIBLE);
            mBackView.setOnClickListener(checkState ? v -> quit() : v -> back());
        }
    }

    private void back() {
        if (mToolBarListener != null) {
            mToolBarListener.back();
        }
    }

    private void quit() {
        if (mToolBarListener != null) {
            mToolBarListener.quit();
        }
    }

    public void setToolBarListener(ToolBarListener listener) {
        this.mToolBarListener = listener;
    }

    public static interface ToolBarListener {
        /**
         * 返回事件
         */
        void back();

        /**
         * 退出多选
         */
        void quit();
    }
}
