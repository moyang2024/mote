package com.moyang.mote.edit.webview;

import android.text.TextUtils;

/**
 * @Description: js业务数据对象
 * @author: moyang
 * @date: 2022/11/9 20:30
 */
public class JsNoteData {

    private String text;

    private String html;

    public String getText() {
        return text;
    }

    public String getHtml() {
        return html;
    }

    public String getTitle() {
        String title = "";
        if (TextUtils.isEmpty(text)) {
            return title;
        }
        String[] paras = text.split("\n\n+");
        if (paras.length == 0) {
            return title;
        }
        if (!TextUtils.isEmpty(paras[0])) {
            return paras[0];
        }
        if (paras.length == 1) {
            return title;
        }
        return paras[1];
    }
}
