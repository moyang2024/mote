package com.moyang.modao.entity;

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
    private long id;

    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "html_content")
    private String htmlContent;

    @ColumnInfo(name = "fold_id")
    private String foldId;

    @ColumnInfo(name = "fold_name")
    private String foldName;

    @ColumnInfo(name = "note_type")
    private String noteType;

    @ColumnInfo(name = "sort_index")
    private int sortIndex;

    @ColumnInfo(name = "has_checkList")
    private int hasCheckList;

    @ColumnInfo(name = "has_image")
    private int hasImage;

    @ColumnInfo(name = "has_table")
    private int hasTable;

    @ColumnInfo(name = "has_favorite")
    private int hasFavorite;

    @ColumnInfo(name = "create_time")
    private long createTime;

    @ColumnInfo(name = "update_time")
    private long updateTime;

    @ColumnInfo(name = "deleted")
    private int deleted;
}
