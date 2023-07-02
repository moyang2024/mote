package com.moyang.mote.home;

/**
 * @Description: 数据更改类型的CallBack
 * @author: moyang
 * @date: 2023/7/2 21:35
 */
public interface DataChangeCallBack {

    /**
     * 数据变化
     *
     * @param uuid 笔记uuid
     */
    void onDataChange(String uuid);
}
