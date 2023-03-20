package com.moyang.mote.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.OverScroller;

import androidx.annotation.Nullable;

/**
 * @Description: 列表的侧滑菜单
 * @author: moyang
 * @date: 2023/3/13 23:22
 */
public class SwipeMenuView extends LinearLayout {

    private boolean mIsSwiped;

    public SwipeMenuView(Context context) {
        super(context);
    }

    public SwipeMenuView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public SwipeMenuView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }


    public void autoOpenMenu(OverScroller scroller, int scrollX, int duration) {
        // start移动
        scroller.startScroll(Math.abs(scrollX), 0, getWidth() - Math.abs(scrollX), 0, duration);
        this.setIsSwiped(true);
    }

    public void autoCloseMenu(OverScroller scroller, int scrollX) {
        // start移动
        scroller.startScroll(scrollX, 0, -scrollX, 0, Math.abs(scrollX));
        this.setIsSwiped(false);
    }

    public boolean isSwiped() {
        return mIsSwiped;
    }
    public void setIsSwiped(boolean mIsSwiped) {
        this.mIsSwiped = mIsSwiped;
    }
}
