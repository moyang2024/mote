package com.moyang.modao.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * @Description: 文件夹信息表
 * @author: moyang
 * @date: 2022/8/12 1:36
 */
@Entity(tableName = "folder")
public class EntityFolder {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "note_count")
    private int noteCount;

    @ColumnInfo(name = "color")
    private int color;

    @ColumnInfo(name = "create_time")
    private long createTime;

    @ColumnInfo(name = "update_time")
    private long updateTime;

    @ColumnInfo(name = "deleted")
    private int deleted;
}
