package com.moyang.mote.db.modao.bean;

import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_NOTE;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_STORE;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * @Description: 列表展示的item
 * @author: moyang
 * @date: 2023/3/10 0:13
 */
public class NoteListItem extends NoteBean {

    private int itemType;

    private String headTitle;

    private String storeUrl;
    
    public void buildFromNote(NoteBean bean) {
        if (bean != null) {
            this.id = bean.id;
            this.uuid = bean.uuid;
            this.title = bean.title;
            this.htmlContent = bean.htmlContent;
            this.plainText = bean.plainText;
            this.jsonContent = bean.jsonContent;
            this.foldUuid = bean.foldUuid;
            this.foldName = bean.foldName;
            this.noteType = bean.noteType;
            this.sortIndex = bean.sortIndex;
            this.checkListCount = bean.checkListCount;
            this.textCount = bean.textCount;
            this.imageCount = bean.imageCount;
            this.tableCount = bean.tableCount;
            this.hasFavorite = bean.hasFavorite;
            this.createTime = bean.createTime;
            this.updateTime = bean.updateTime;
            this.deleted = bean.deleted;
            this.itemType = ITEM_TYPE_NOTE;
            this.storeUrl = "";
        }
    }

    public int getItemType() {
        return itemType;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public String getHeadTitle() {
        return headTitle;
    }

    public void setHeadTitle(String headTitle) {
        this.headTitle = headTitle;
    }

    public String getStoreUrl() {
        return storeUrl;
    }

    public void setStoreUrl(String storeUrl) {
        this.storeUrl = storeUrl;
    }

    public boolean isNormalType() {
        return itemType == ITEM_TYPE_NOTE;
    }

    public boolean isStoreType() {
        return itemType == ITEM_TYPE_STORE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NoteListItem)) {
            return false;
        }

        NoteListItem that = (NoteListItem) o;
        return Objects.equals(uuid, that.uuid);
    }

    @Override
    public int hashCode() {
        return uuid.hashCode();
    }

    @NonNull
    @Override
    public String toString() {
        return "NoteListItem{" +
                "itemType=" + itemType +
                ", headTitle='" + headTitle + '\'' +
                ", storeUrl='" + storeUrl + '\'' +
                ", id=" + id +
                ", uuid='" + uuid + '\'' +
                ", title='" + title + '\'' +
                ", htmlContent='" + htmlContent + '\'' +
                ", jsonContent='" + jsonContent + '\'' +
                ", plainText='" + plainText + '\'' +
                ", foldUuid=" + foldUuid +
                ", foldName='" + foldName + '\'' +
                ", noteType='" + noteType + '\'' +
                ", sortIndex=" + sortIndex +
                ", textCount=" + textCount +
                ", checkListCount=" + checkListCount +
                ", imageCount=" + imageCount +
                ", tableCount=" + tableCount +
                ", hasFavorite=" + hasFavorite +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", deleted=" + deleted +
                '}';
    }
}
