package com.moyang.mote.db.modao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * @Description: 笔记主表信息
 * @author: moyang
 * @date: 2022/8/12 0:49
 */
@Entity(tableName = "note")
public class EntityNote {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    public long id;

    @ColumnInfo(name = "uuid")
    public String uuid;

    @ColumnInfo(name = "title")
    public String title;

    @ColumnInfo(name = "html_content")
    public String htmlContent;

    @ColumnInfo(name = "json_content")
    public String jsonContent;

    @ColumnInfo(name = "plain_text")
    public String plainText;

    @ColumnInfo(name = "fold_uuid")
    public String foldUuid;

    @ColumnInfo(name = "fold_name")
    public String foldName;

    @ColumnInfo(name = "note_type")
    public String noteType;

    @ColumnInfo(name = "sort_index")
    public int sortIndex;

    @ColumnInfo(name = "text_count")
    public int textCount;

    @ColumnInfo(name = "checkList_count")
    public int checkListCount;

    @ColumnInfo(name = "image_count")
    public int imageCount;

    @ColumnInfo(name = "table_count")
    public int tableCount;

    @ColumnInfo(name = "has_favorite")
    public int hasFavorite;

    @ColumnInfo(name = "create_time")
    public long createTime;

    @ColumnInfo(name = "update_time")
    public long updateTime;

    /**
     * 0 未删除
     */
    @ColumnInfo(name = "deleted")
    public int deleted;
}
