package com.moyang.mote.edit;

/**
 * @Description: 编辑笔记相关回调
 * @author: moyang
 * @date: 2022/11/10 0:08
 */
public interface IEditCallBack {

    /**
     * 添加笔记数据变化监听
     */
    void addNoteObserve();

    /**
     * 更改编辑状态
     * @param editMode 编辑状态
     */
    void onEditorModeChange(int editMode);

    /**
     * 当前编辑状态是否是编辑状态
     * @return true编辑状态;false查看状态
     */
    boolean isEditStatus();

    /**
     * js页面渲染完成
     */
    void onLoaded();

    /**
     * 选区文本样式更改
     * @param textStyle 文本样式
     */
    void onTextStyleChange(String textStyle);
}
