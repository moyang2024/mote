package com.moyang.mote.edit.image;

import static com.moyang.mote.commons.ElementConstants.IMAGE_ELEMENT_TYPE_DEFAULT;

/**
 * @Description: 图片元素
 * @author: moyang
 * @date: 2023/2/10 23:24
 */
public class ImageElement {

    private String uuid;

    private String src;

    private String subType;

    private String altText;

    public ImageElement(String uuid, String src) {
        this(uuid, src, IMAGE_ELEMENT_TYPE_DEFAULT);
    }

    public ImageElement(String uuid, String src, String subType) {
        this(uuid, src, subType, "");
    }

    public ImageElement(String uuid, String src, String subType, String altText) {
        this.uuid = uuid;
        this.src = src;
        this.subType = subType;
        this.altText = altText;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getSrc() {
        return src;
    }

    public void setSrc(String src) {
        this.src = src;
    }

    public String getSubType() {
        return subType;
    }

    public void setSubType(String subType) {
        this.subType = subType;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }
}
