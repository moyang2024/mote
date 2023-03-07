package com.moyang.mote.edit.image;

/**
 * @Description: 图片元素
 * @author: moyang
 * @date: 2023/2/10 23:24
 */
public class ImageElement {

    private String uuid;

    private String url;

    private String type;

    private String altText = "img";

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }
}
