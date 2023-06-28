package com.moyang.mote.edit.webview;

/**
 * @Description: 渲染配置参数
 * @author: moyang
 * @date: 2022/10/30 20:45
 */
public class JsSetting {

    private boolean readonly;

    private boolean isHtml;

    private boolean isAndroid;

    public boolean isReadonly() {
        return readonly;
    }

    public void setReadonly(boolean readonly) {
        this.readonly = readonly;
    }

    public boolean isHtml() {
        return isHtml;
    }

    public void setIsHtml(boolean isHtml) {
        this.isHtml = isHtml;
    }

    public boolean isAndroid() {
        return isAndroid;
    }

    public void setAndroid(boolean android) {
        isAndroid = android;
    }
}
