package com.moyang.mote.db.modao.bean;

import android.text.TextUtils;

/**
 * @Description: 笔记查询参数
 * @author: moyang
 * @date: 2022/11/6 0:23
 */
public class QueryParam {

    private String folderUuid;

    private String keywords;

    private int delete;


    public String getFolderUuid() {
        return folderUuid;
    }

    public void setFolderUuid(String folderUuid) {
        this.folderUuid = folderUuid;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public int getDelete() {
        return delete;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }

    public boolean isAllFolder() {
        return TextUtils.isEmpty(folderUuid);
    }
}
