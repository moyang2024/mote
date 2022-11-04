package com.moyang.mote.db.modao.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.moyang.mote.db.modao.entity.EntityNote;

import java.util.List;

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
     * 查询所有笔记信息
     * @return 笔记信息列表
     */
    @Query("SELECT * FROM note")
    List<EntityNote> loadAllNotes();

    /**
     * 根据ID查询一条笔记信息
     * @param noteId 笔记ID
     * @return 笔记信息
     */
    @Query("SELECT * FROM note where id = :noteId")
    EntityNote loadNoteById(long noteId);
}
