package com.moyang.mote.db.modao.entity;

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
    public long id;

    @ColumnInfo(name = "uuid")
    public String uuid;

    @ColumnInfo(name = "name")
    public String fileName;

    @ColumnInfo(name = "content_uri")
    public String contentUri;

    @ColumnInfo(name = "parent_id")
    public long parentId;

    @ColumnInfo(name = "type")
    public int type;

    @ColumnInfo(name = "size")
    public float size;

    @ColumnInfo(name = "create_time")
    public long createTime;

    @ColumnInfo(name = "update_time")
    public long updateTime;

    @ColumnInfo(name = "deleted")
    public int deleted;
}
