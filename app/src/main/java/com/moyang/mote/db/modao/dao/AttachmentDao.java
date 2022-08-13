package com.moyang.mote.db.modao.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.moyang.mote.db.modao.entity.EntityAttachment;

import java.util.List;

/**
 * @Description: 笔记附件表dao
 * @author: moyang
 * @date: 2022/8/12 23:29
 */
@Dao
public interface AttachmentDao {

    /**
     * 插入笔记附件信息
     * @param attachments 笔记附件信息
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public void insertAttachments(EntityAttachment... attachments);

    /**
     * 更新笔记附件信息
     * @param attachments 笔记附件信息
     */
    @Update
    public void updateAttachments(EntityAttachment... attachments);


    /**
     * 删除笔记附件信息
     * @param attachments 笔记附件信息
     */
    @Delete
    public void deleteAttachments(EntityAttachment... attachments);


    /**
     * 查询所有笔记附件信息
     * @return 笔记附件信息列表
     */
    @Query("SELECT * FROM attachment")
    public List<EntityAttachment> loadAllAttachments();


    /**
     * 查询当前笔记附件信息
     * @param noteId 笔记Id
     * @return 笔记附件信息列表
     */
    @Query("SELECT * FROM attachment where parent_id = :noteId")
    public List<EntityAttachment> getAttachmentsByNoteId(long noteId);
}
