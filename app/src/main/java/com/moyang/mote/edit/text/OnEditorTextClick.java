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

    /**
     * 点击文字前景颜色
     *
     * @param color 文字颜色
     */
    void clickTextForeColor(int color);


    /**
     * 点击文字背景颜色
     *
     * @param color 文字颜色
     */
    void clickTextMarkerColor(int color);

    /**
     * 点击文字标题级别
     *
     * @param heading 0/1/2/3/4 正文-四级标题
     */
    void clickTextHeading(String heading);

    /**
     * 点击段落对齐
     *
     * @param align 0/1/2/3 两端对齐/左中右对齐
     */
    void clickParagraphAlign(String align);

    /**
     * 点击段落列表
     *
     * @param type 0/1 无序列表/有序列表
     */
    void clickParagraphList(String type);

    /**
     * 点击段落缩进
     */
    void clickParagraphIntent();

    /**
     * 点击段落取消缩进
     */
    void clickParagraphOutdent();

}
