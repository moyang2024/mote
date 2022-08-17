package com.moyang.mote.ui;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;

/**
 * @Description: 自定义嵌套滚动
 * @author: moyang
 * @date: 2022/8/14 14:59
 */
public class MoNestedScrollView extends NestedScrollView {
    public MoNestedScrollView(@NonNull Context context) {
        super(context);
    }

    public MoNestedScrollView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public MoNestedScrollView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
