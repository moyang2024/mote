package com.moyang.mote.ui;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/**
 * @Description: 首页笔记列表list view
 * @author: moyang
 * @date: 2022/7/22 0:18
 */
public class MoNoteListView extends RecyclerView {
    public MoNoteListView(@NonNull Context context) {
        super(context);
    }

    public MoNoteListView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public MoNoteListView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
