package com.moyang.mote.db.modao.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.entity.EntityFolder;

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
     * @return 文件夹列表
     */
    @Query("SELECT * FROM folder")
    public LiveData<List<EntityFolder>> loadAllFolders();

    /**
     * 查询所有未被删除的文件夹信息
     * @return 文件夹列表
     */
    @Query("SELECT * FROM folder where deleted = 0")
    public LiveData<List<EntityFolder>> loadAllActiveFolder();

    /**
     * 查询文件夹里最大sortIndex
     * @return sortIndex
     */
    @Query("SELECT sort_index FROM folder order by sort_index desc limit 1 ")
    public int loadLastSortIndexFolder();

    /**
     * 插入文件夹信息
     * @param folder 文件夹信息
     * @return folderId 文件夹ID
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertFolder(EntityFolder folder);

    /**
     * 查询所有文件夹信息
     * @return 文件夹列表
     */
    @Query("SELECT f.id,f.name,f.sort_index,f.color,f.type,f.uuid,f.deleted," +
            "f.create_time,f.update_time,count(n.uuid) as noteCount FROM folder as f " +
            "left outer join note as n on n.fold_uuid = f.uuid and n.deleted = 0 " +
            "group by n.fold_uuid")
    public LiveData<List<FolderBean>> getFolderAllInfo();

    /**
     * 根据uuid删除文件夹信息
     * @param deleted 是否删除
     * @param now 更新时间
     * @param folderUuid 文件夹uuid
     */
    @Query("update folder set deleted = :deleted, update_time = :now  where uuid = :folderUuid")
    void updateFolderDeletedOrNotByUuId(int deleted, long now, String folderUuid);

    /**
     * 更新文件夹信息
     * @param folder 文件夹信息
     */
    @Update
    void updateFolder(EntityFolder folder);
}
