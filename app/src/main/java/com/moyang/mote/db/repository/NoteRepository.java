package com.moyang.mote.db.repository;

import static com.moyang.commons.constant.DbConstant.YES;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;

import com.moyang.mote.MoteApplication;
import com.moyang.mote.db.modao.AppDataBase;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.dao.NoteDao;
import com.moyang.mote.db.modao.entity.EntityNote;

import org.apache.commons.collections4.CollectionUtils;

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
    public LiveData<List<NoteBean>> getNoteListByFolderId(long folderId) {
        LiveData<List<EntityNote>> entityNoteList = AppDataBase.getInstance(MoteApplication.getContext())
                .noteDao().loadAllNotes(folderId);
        return Transformations.map(entityNoteList, this::entityNoteList2Bean);
    }

    public LiveData<NoteBean> getNoteLiveDataByUuid(String noteUuid) {
        LiveData<EntityNote> entityNote = AppDataBase.getInstance(MoteApplication.getContext())
                .noteDao().loadNoteByUuid(noteUuid);
        return Transformations.map(entityNote, note -> {
            NoteBean noteBean = new NoteBean();
            noteBean.syncNote(note);
            return noteBean;
        });
    }

    public NoteBean getNoteByUuid(String noteUuid) {
        EntityNote entityNote = AppDataBase.getInstance(MoteApplication.getContext())
                .noteDao().getNoteByUuid(noteUuid);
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
        if (CollectionUtils.isEmpty(entityNoteList)) {
            return noteBeanList;
        }
        for (EntityNote note : entityNoteList) {
            NoteBean noteBean = new NoteBean();
            noteBean.syncNote(note);
            noteBeanList.add(noteBean);
        }
        return noteBeanList;
    }

    public void updateNoteDeletedById(long noteUuid) {
        final NoteDao noteDao = AppDataBase.getInstance(MoteApplication.getContext()).noteDao();
        noteDao.updateNoteDeletedOrNotById(YES, System.currentTimeMillis(), noteUuid);
    }
}
