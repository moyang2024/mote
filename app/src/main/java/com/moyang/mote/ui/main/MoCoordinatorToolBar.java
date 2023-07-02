package com.moyang.mote.ui.main;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;

import com.moyang.mote.R;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/7/1 12:29
 */
public class MoCoordinatorToolBar extends Toolbar {

    private TextView mFolderTitle;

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
        mFolderTitle = findViewById(R.id.toolbar_folder_title);
    }

    private void init() {

    }

    public void setFolderTitle(int visible) {
        if (mFolderTitle != null) {
            mFolderTitle.setVisibility(visible);
        }
    }
}
