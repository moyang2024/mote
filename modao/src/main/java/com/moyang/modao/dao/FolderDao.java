package com.moyang.modao.dao;

import androidx.room.Dao;
import androidx.room.Query;

import com.moyang.modao.entity.EntityFolder;
import com.moyang.modao.entity.EntityNote;

import java.util.List;

/**
 * @Description: 文件夹dao
 * @author: moyang
 * @date: 2022/8/12 23:24
 */
@Dao
public interface FolderDao {

    /**
     * 查询所有文件夹信息
     * @return 笔记文件夹列表
     */
    @Query("SELECT * FROM folder")
    public List<EntityFolder> loadAllFolders();
}
