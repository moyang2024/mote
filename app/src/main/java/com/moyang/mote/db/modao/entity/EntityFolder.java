package com.moyang.mote.db.modao.entity;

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
    public long id;

    @ColumnInfo(name = "uuid")
    public String uuid;

    @ColumnInfo(name = "name")
    public String name;

    @ColumnInfo(name = "note_count")
    public int noteCount;

    @ColumnInfo(name = "color")
    public int color;

    @ColumnInfo(name = "type")
    public int type;

    @ColumnInfo(name = "sort_index")
    public int sortIndex;

    @ColumnInfo(name = "create_time")
    public long createTime;

    @ColumnInfo(name = "update_time")
    public long updateTime;

    @ColumnInfo(name = "deleted")
    public int deleted;
}
