package com.moyang.mote.edit.image;

/**
 * @Description: 图片功能按钮点击事件
 * @author: moyang
 * @date: 2023/2/10 23:02
 */
public interface OnEditImageClick {

    /**
     * 点击拍照按钮
     */
    void clickTakePhoto();

    /**
     * 点击图库按钮
     */
    void clickGallery();
}
