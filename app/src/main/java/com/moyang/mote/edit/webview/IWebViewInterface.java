package com.moyang.mote.edit.webview;

import android.webkit.ValueCallback;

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
    void getContent(ValueCallback<String> valueCallback);


    /**
     * 段落文字加粗
     */
    void textBold();
}
