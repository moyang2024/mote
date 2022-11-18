package com.moyang.mote.edit.text;

/**
 * @Description: 文字样式设置点击按钮事件
 * @author: moyang
 * @date: 2022/11/16 23:01
 */
public interface OnEditorTextClick {

    /**
     * 点击文字加粗按钮
     */
    void clickTextBold();

    /**
     * 点击文字斜体按钮
     */
    void clickTextItalic();

    /**
     * 点击文字下划线按钮
     */
    void clickTextUnderline();

    /**
     * 点击文字删除线按钮
     */
    void clickTextStrikethrough();
}
