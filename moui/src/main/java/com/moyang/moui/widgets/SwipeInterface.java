package com.moyang.moui.widgets;

/**
 * @Description: 侧滑事件监听
 * @author: moyang
 * @date: 2023/3/19 23:12
 */
public interface SwipeInterface {

    /**
     * 侧滑打开item
     * @param swipeItemLayout 打开的item布局
     * @param isLeft 是否打开左侧菜单
     */
    void swipeToOpen(SwipeItemLayout swipeItemLayout, boolean isLeft);

    /**
     * 侧滑关闭item
     * @param swipeItemLayout 关闭的item布局
     */
    void swipeToClose(SwipeItemLayout swipeItemLayout);

    /**
     * 是否有侧滑打开的item
     * @return true有 false无
     */
    boolean hasSwipedItem();

    /**
     * 关闭item
     */
    void closeSwipedItem();
}
