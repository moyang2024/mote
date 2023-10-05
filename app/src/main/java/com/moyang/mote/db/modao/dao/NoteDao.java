package com.moyang.mote.db.modao.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.moyang.mote.db.modao.entity.EntityNote;

import java.util.List;
import java.util.Set;

/**
 * @Description: 笔记表对应dao
 * @author: moyang
 * @date: 2022/8/12 22:22
 */
@Dao
public interface NoteDao {

    /**
     * 插入笔记信息
     * @param note 笔记信息
     * @return noteId 笔记ID
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertNote(EntityNote note);

    /**
     * 更新笔记信息
     * @param notes 笔记信息
     */
    @Update
    void updateNotes(EntityNote... notes);


    /**
     * 删除笔记信息
     * @param notes 笔记信息
     */
    @Delete
    void deleteNotes(EntityNote... notes);


    /**
     * 查询文件夹下所有笔记信息
     * @param folderUuid 文件夹UUID
     * @return 笔记信息列表
     */
    @Query("SELECT * FROM note where fold_uuid = :folderUuid and deleted = 0 order by update_time desc")
    LiveData<List<EntityNote>> loadAllActiveNotesByFolder(String folderUuid);

    /**
     * 查询所有未删除笔记信息
     * @return 笔记信息列表
     */
    @Query("SELECT * FROM note where deleted = 0 order by update_time desc")
    LiveData<List<EntityNote>> loadAllActiveNotes();

    /**
     * 查询所有未删除笔记信息
     * @param day30 三十天前
     * @return 笔记信息列表
     */
    @Query("SELECT * FROM note where deleted = 1 and update_time >= :day30 order by update_time desc")
    LiveData<List<EntityNote>> loadRecentDeletedNotes(long day30);

    /**
     * 查询所有笔记信息
     * @return 笔记信息列表
     */
    @Query("SELECT * FROM note")
    LiveData<List<EntityNote>> loadAllNotes();

    /**
     * 根据ID查询一条笔记信息
     * @param noteUuid 笔记ID
     * @return 笔记信息
     */
    @Query("SELECT * FROM note where uuid = :noteUuid")
    LiveData<EntityNote> loadNoteByUuid(String noteUuid);


    /**
     * 根据ID查询一条笔记信息
     * @param uuid 笔记ID
     * @return 笔记信息
     */
    @Query("SELECT * FROM note where uuid = :uuid")
    EntityNote getNoteByUuid(String uuid);

    /**
     * 根据ID删除笔记信息
     * @param deleted 是否删除
     * @param now 更新时间
     * @param noteUuids 笔记uuid
     */
    @Query("update note set deleted = :deleted, update_time = :now  where uuid in (:noteUuids)  ")
    void updateNoteDeletedOrNotByUuId(int deleted, long now, Set<String> noteUuids);

    /**
     * 根据Folder uuid删除笔记信息
     * @param now 更新时间
     * @param folderUuid 笔记文件夹uuid
     */
    @Query("update note set deleted = 1, update_time = :now  where fold_uuid = :folderUuid and deleted = 0")
    void updateNoteDeletedByFolderUuId(long now, String folderUuid);

    /**
     * 根据ID更新笔记排序
     * @param sortIndex 排序索引
     * @param noteUuIds 笔记Id
     */
    @Query("update note set sort_index = :sortIndex where uuid in (:noteUuIds)  ")
    void updateNoteSortIndexByUuid(int sortIndex, Set<String> noteUuIds);
}
