package com.moyang.mote.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

import androidx.appcompat.widget.Toolbar;

import com.moyang.mote.R;
import com.moyang.mote.edit.OnEditorMenuClick;

/**
 * @Description: 墨阳笔记自定义toolbar
 * @author: moyang
 * @date: 2022/7/22 0:20
 */
public class MoToolBar extends Toolbar {

    private View mUndoView;
    private View mRedoView;

    private OnEditorMenuClick mEditorMenuClick;

    public MoToolBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void initAtEdit(OnEditorMenuClick editorMenuClick) {
        inflateMenu(R.menu.toolbar_menu);
        this.mEditorMenuClick = editorMenuClick;
        initView();
    }

    private void initView() {
        mUndoView = findViewById(R.id.menu_undo);
        mRedoView = findViewById(R.id.menu_redo);
        mUndoView.setOnClickListener(v -> mEditorMenuClick.clickUndo());
        mRedoView.setOnClickListener(v -> mEditorMenuClick.clickRedo());
        setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        setNavigationOnClickListener(v -> mEditorMenuClick.clickBack());
    }

    public void refresh(boolean undoEnable, boolean redoEnable) {
        mUndoView.setEnabled(undoEnable);
        mRedoView.setEnabled(redoEnable);
    }
}
