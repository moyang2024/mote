package com.moyang.mote.edit.webview;

import com.moyang.mote.db.modao.bean.MoElementInfo;

/**
 * @Description: js业务数据对象
 * @author: moyang
 * @date: 2022/11/9 20:30
 */
public class JsNoteData {

    private String plainText;

    private String json;

    private String html;

    private MoElementInfo elementInfo;

    public String getPlainText() {
        return plainText;
    }

    public String getHtml() {
        return html;
    }

    public String getJson() {
        return json;
    }

    public MoElementInfo getElementInfo() {
        return elementInfo;
    }
}
