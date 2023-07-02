package com.moyang.mote.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;

import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LifecycleOwner;

import com.moyang.mote.R;
import com.moyang.mote.edit.OnEditorMenuClick;
import com.moyang.mote.edit.undo.UndoRedoViewModel;

/**
 * @Description: 墨阳笔记自定义toolbar
 * @author: moyang
 * @date: 2022/7/22 0:20
 */
public class MoToolBar extends Toolbar {

    private View mShareView;
    private View mUndoView;
    private View mRedoView;

    private OnEditorMenuClick mEditorMenuClick;

    public MoToolBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void initAtEdit(OnEditorMenuClick editorMenuClick, UndoRedoViewModel undoRedoViewModel,
                           LifecycleOwner viewLifecycleOwner) {
        inflateMenu(R.menu.toolbar_menu);
        this.mEditorMenuClick = editorMenuClick;
        initView();
    }

    private void initView() {
        mShareView = findViewById(R.id.menu_share);
        mUndoView = findViewById(R.id.menu_undo);
        mRedoView = findViewById(R.id.menu_redo);
        if (mShareView != null) {
            mShareView.setOnClickListener(v -> mEditorMenuClick.clickShare());
        }
        if (mUndoView != null) {
            mUndoView.setOnClickListener(v -> mEditorMenuClick.clickUndo());
        }
        if (mRedoView != null) {
            mRedoView.setOnClickListener(v -> mEditorMenuClick.clickRedo());
        }
        setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        setNavigationOnClickListener(v -> mEditorMenuClick.clickBack());
    }

    public void refreshUndo(boolean undoEnable) {
        if (mUndoView == null) {
            return;
        }
        Log.i("moyang99", "refreshUndo undoEnable == " + undoEnable);
        mUndoView.setEnabled(undoEnable);
    }

    public void refreshRedo(boolean redoEnable) {
        if (mRedoView == null) {
            return;
        }
        Log.i("moyang99", "refreshRedo redoEnable == " + redoEnable);
        mRedoView.setEnabled(redoEnable);
    }

    public void showAppToolBar(boolean isEdit) {
        if (mRedoView == null || mUndoView == null) {
            return;
        }
        mUndoView.setVisibility(isEdit ? VISIBLE : GONE);
        mRedoView.setVisibility(isEdit ? VISIBLE : GONE);
    }

    @Override
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        Log.d("moyang","newConfig " + (newConfig.screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK));
    }


}
