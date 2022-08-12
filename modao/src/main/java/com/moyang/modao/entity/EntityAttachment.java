package com.moyang.modao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * @Description: 笔记附件表
 * @author: moyang
 * @date: 2022/8/12 0:54
 */
@Entity(tableName = "attachment")
public class EntityAttachment {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "name")
    private String fileName;

    @ColumnInfo(name = "content_uri")
    private String contentUri;

    @ColumnInfo(name = "parent_id")
    private long parentId;

    @ColumnInfo(name = "type")
    private int type;

    @ColumnInfo(name = "size")
    private float size;

    @ColumnInfo(name = "create_time")
    private long createTime;

    @ColumnInfo(name = "update_time")
    private long updateTime;

    @ColumnInfo(name = "deleted")
    private int deleted;
}
