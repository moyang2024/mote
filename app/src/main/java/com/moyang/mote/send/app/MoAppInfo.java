package com.moyang.mote.send.app;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;

import org.apache.commons.lang3.builder.HashCodeBuilder;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof MoAppInfo)) {
            return false;
        }

        MoAppInfo moAppInfo = (MoAppInfo) o;

        if (!TextUtils.equals(this.packageName, moAppInfo.packageName)) {
            return false;
        }

        return TextUtils.equals(this.label, moAppInfo.label);
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(packageName).append(label).toHashCode();
    }

    @Override
    public String toString() {
        return "MoAppInfo{" +
                "appIcon=" + appIcon +
                ", packageName='" + packageName + '\'' +
                ", label='" + label + '\'' +
                '}';
    }
}
