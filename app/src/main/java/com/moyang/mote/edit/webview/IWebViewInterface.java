package com.moyang.mote.edit.webview;

import android.webkit.ValueCallback;

import com.moyang.mote.edit.image.ImageElement;

/**
 * @Description: Js 交互接口定义
 * @author: moyang
 * @date: 2022/10/30 20:15
 */
public interface IWebViewInterface {

    /**
     * 渲染笔记内容
     *
     * @param readonly 是否只读
     * @param content 笔记html内容
     */
    void renderMote(boolean readonly, String content);

    /**
     * 获取正文内容
     * @param valueCallback 返回值回调
     */
    void getData(ValueCallback<String> valueCallback);

    /**
     * 通知JS设置编辑状态,主要是设置查看状态
     * @param isEdit true编辑状态,false查看状态
     */
    void setEditStatus(boolean isEdit);

    /**
     * 添加清单/勾选清单
     * @param isCheck 是否勾选
     */
    void todoList(boolean isCheck);

    /**
     * 段落文字加粗
     */
    void textBold();

    /**
     * 段落文字斜体
     */
    void textItalic();

    /**
     * 段落文字下划线
     */
    void textUnderline();

    /**
     * 段落文字删除线
     */
    void textStrikethrough();

    /**
     * 文字颜色
     *
     * @param color 颜色值
     */
    void textForeColor(String color);

    /**
     * 文字背景颜色
     *
     * @param color 颜色值
     */
    void textBackColor(String color);


    /**
     * 文字高亮颜色
     *
     * @param colorMarker yellowMarker等
     */
    void highLightMarker(String colorMarker);

    /**
     * 段落文字字号
     *
     * @param size 字号大小
     */
    void textFontSize(int size);

    /**
     * 段落正文
     */
    void paragraph();

    /**
     * 段落一级标题
     */
    void heading1();

    /**
     * 段落二级标题
     */
    void heading2();

    /**
     * 段落三级标题
     */
    void heading3();

    /**
     * 段落四级标题
     */
    void heading4();

    /**
     * 段落居左对齐
     */
    void justifyLeft();

    /**
     * 段落居中对齐
     */
    void justifyCenter();

    /**
     * 段落居右对齐
     */
    void justifyRight();

    /**
     * 段落两端对齐
     */
    void justifyFull();

    /**
     * 段落缩进
     */
    void indent();

    /**
     * 段落取消缩进
     */
    void outdent();

    /**
     * 项目符号-123
     */
    void numberedList();

    /**
     * 项目符号-...
     */
    void bulletedList();

    /**
     * 项目符号-缩进adc
     */
    void indentList();

    /**
     * 项目符号-取消缩进
     */
    void outdentList();

    /**
     * 操作撤销
     */
    void undo();

    /**
     * 操作恢复
     */
    void redo();

    /**
     * 添加图片
     * @param imageElement 图片信息
     */
    void addImage(ImageElement imageElement);
}
