package com.moyang.mote.home.notelist;

import com.moyang.mote.ui.SwipeItemLayout;

/**
 * @Description: 侧滑事件监听
 * @author: moyang
 * @date: 2023/3/19 23:12
 */
public interface SwipeListener {

    /**
     * 侧滑打开item
     * @param swipeItemLayout 打开的item布局
     */
    void swipeToOpen(SwipeItemLayout swipeItemLayout);

    /**
     * 侧滑关闭item
     * @param swipeItemLayout 关闭的item布局
     */
    void swipeToClose(SwipeItemLayout swipeItemLayout);
}
