package com.moyang.mote.db.repository;

import com.moyang.mote.MoteApplication;
import com.moyang.mote.db.modao.AppDataBase;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.dao.NoteDao;
import com.moyang.mote.db.modao.entity.EntityNote;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 笔记数据仓库
 * @author: moyang
 * @date: 2022/8/13 23:43
 */
public class NoteRepository {

    /**
     * 查询文件夹下所有文件
     * @param folderId 文件夹ID
     * @return 笔记列表展示信息
     */
    public List<NoteBean> getNoteListByFolderId(long folderId) {

        List<EntityNote> entityNoteList = AppDataBase.getInstance(MoteApplication.getContext())
                .noteDao().loadAllNotes();
        return entityNoteList2Bean(entityNoteList);
    }

    public NoteBean getNoteById(long noteId) {
        EntityNote entityNote = AppDataBase.getInstance(MoteApplication.getContext())
                .noteDao().loadNoteById(noteId);
        NoteBean noteBean = new NoteBean();
        noteBean.syncNote(entityNote);
        return noteBean;
    }

    public long insertOrReplaceNote(NoteBean noteBean) {
        final NoteDao noteDao = AppDataBase.getInstance(MoteApplication.getContext()).noteDao();
        return noteDao.insertNote(noteBean);
    }

    private List<NoteBean> entityNoteList2Bean(List<EntityNote> entityNoteList) {
        List<NoteBean> noteBeanList = new ArrayList<>();
        for (EntityNote note : entityNoteList) {
            NoteBean noteBean = new NoteBean();
            noteBean.syncNote(note);
            noteBeanList.add(noteBean);
        }
        return noteBeanList;
    }
}
