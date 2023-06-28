package com.moyang.mote.ui.main;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/6/28 21:29
 */
public class MoBottomNavigationView extends BottomNavigationView {
    public MoBottomNavigationView(@NonNull Context context) {
        super(context);
    }

    public MoBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public MoBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
