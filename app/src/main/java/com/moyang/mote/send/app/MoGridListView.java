package com.moyang.mote.send.app;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/17 12:29
 */
public class MoGridListView extends RecyclerView {
    public MoGridListView(@NonNull Context context) {
        this(context, null);
    }

    public MoGridListView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MoGridListView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }


}
