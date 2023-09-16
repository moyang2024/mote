package com.moyang.mote.send;

import androidx.annotation.IdRes;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/17 1:26
 */
public class MoTextImageData {

    @IdRes
    private int titleResId;

    @IdRes
    private int imgResId;

    public MoTextImageData(int titleResId, int imgResId) {
        this.titleResId = titleResId;
        this.imgResId = imgResId;
    }

    public int getTitle() {
        return titleResId;
    }

    public void setTitle(int titleResId) {
        this.titleResId = titleResId;
    }

    public int getImgResId() {
        return imgResId;
    }

    public void setImgResId(int imgResId) {
        this.imgResId = imgResId;
    }
}
