package com.moyang.mote.send;

import android.graphics.drawable.Drawable;

/**
 * @Description: app信息
 * @author: moyang
 * @date: 2023/9/17 12:44
 */
public class MoAppInfo {

    private Drawable appIcon;

    private String packageName;

    private String label;

    public MoAppInfo(Drawable appIcon, String packageName, String label) {
        this.appIcon = appIcon;
        this.packageName = packageName;
        this.label = label;
    }

    public Drawable getAppIcon() {
        return appIcon;
    }

    public void setAppIcon(Drawable appIcon) {
        this.appIcon = appIcon;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}
