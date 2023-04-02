package com.moyang.mote.db.modao.bean;

import static com.moyang.commons.constant.DbConstant.NO;

import com.moyang.mote.db.modao.entity.EntityNote;

/**
 * @Description: 笔记信息
 * @author: moyang
 * @date: 2022/8/13 20:46
 */
public class NoteBean extends EntityNote {

    /**
     * bean 转化
     * @param entityNote 数据库表信息
     */
    public void syncNote(EntityNote entityNote) {
        if (entityNote != null) {
            this.id = entityNote.id;
            this.uuid = entityNote.uuid;
            this.title = entityNote.title;
            this.htmlContent = entityNote.htmlContent;
            this.plainText = entityNote.plainText;
            this.jsonContent = entityNote.jsonContent;
            this.foldId = entityNote.foldId;
            this.foldName = entityNote.foldName;
            this.noteType = entityNote.noteType;
            this.sortIndex = entityNote.sortIndex;
            this.checkListCount = entityNote.checkListCount;
            this.textCount = entityNote.textCount;
            this.imageCount = entityNote.imageCount;
            this.tableCount = entityNote.tableCount;
            this.hasFavorite = entityNote.hasFavorite;
            this.createTime = entityNote.createTime;
            this.updateTime = entityNote.updateTime;
            this.deleted = entityNote.deleted;
        }
    }

    public void updateNote() {
        this.updateTime = System.currentTimeMillis();
        this.deleted = NO;
    }

    public void createNewNote() {
        long now = System.currentTimeMillis();
        this.createTime = now;
        this.updateTime = now;
        this.deleted = NO;
    }

    public String formatUpdateDate() {
        return "2022/1/8";
    }

    /**
     * 笔记内容是否空
     * @return true 笔记内容为空
     */
    public boolean isEmptyContent() {
        return this.textCount == 0 && this.imageCount == 0 && this.checkListCount == 0;
    }
}
