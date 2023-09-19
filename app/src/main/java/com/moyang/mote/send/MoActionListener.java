package com.moyang.mote.send;

/**
 * @Description: 常见的点击事件、长按事件等
 * @author: moyang
 * @date: 2023/9/20 0:40
 */
public interface MoActionListener {

    /**
     * 点击事件
     *
     * @param appInfo 应用信息
     */
    void moClick(MoAppInfo appInfo);

    /**
     * 长按事件
     * @return false
     */
    default boolean moLongClick() {
        return false;
    }
}
