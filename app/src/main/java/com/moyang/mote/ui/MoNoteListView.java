package com.moyang.mote.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;


/**
 * @Description: 首页笔记列表list view
 * @author: moyang
 * @date: 2022/7/22 0:18
 */
public class MoNoteListView extends RecyclerView {

    private static final String TAG = "MoNoteListView";
    private final Context mContext;

    public MoNoteListView(@NonNull Context context) {
        super(context);
        mContext = context;
    }

    public MoNoteListView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
    }

    public MoNoteListView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        mContext = context;
        initSwipe(context);
    }

    private void initSwipe(Context context) {
        Log.i(TAG, "initSwipe ...");
    }


}
