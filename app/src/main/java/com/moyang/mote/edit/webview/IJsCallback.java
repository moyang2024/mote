package com.moyang.mote.edit.webview;

/**
 * @Description: 编辑器内部Js调用Android方法
 * @author: moyang
 * @date: 2022/10/30 22:18
 */
public interface IJsCallback {

    /**
     * 监听编辑器内容变化
     * @param text 正文内容
     */
    void onContentChange(String text);

    /**
     * 编辑器渲染完成
     */
    void onLoaded();

    /**
     * 编辑状态更改监听
     * @param isEdit 是否编辑状态
     */
    void onSwitchStatus(boolean isEdit);

    /**
     * 选区文本样式更改
     * @param textStyle 文本样式
     */
    void onTextStyleChange(String textStyle);

    /**
     * 撤销栈变化
     * @param isEnable 是否可以撤销
     */
    void onUndoStackChange(boolean isEnable);

    /**
     * 恢复栈变化
     * @param isEnable 是否可以恢复
     */
    void onRedoStackChange(boolean isEnable);


    /**
     * 点击编辑器回调
     */
    void onClickEditor();

}
