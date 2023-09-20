package com.moyang.mote.send;

/**
 * @Description: 常见的点击事件、长按事件等
 * @author: moyang
 * @date: 2023/9/20 0:40
 */
public interface MoActionListener<T> {

    /**
     * 点击事件
     *
     * @param item item信息
     */
    void moClick(T item);

    /**
     * 长按事件
     * @return false
     */
    default boolean moLongClick() {
        return false;
    }
}
