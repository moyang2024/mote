package com.moyang.mote.db.repository;

import static com.moyang.commons.constant.DbConstant.YES;

import android.text.format.DateUtils;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;

import com.moyang.mote.db.modao.AppDataBase;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.dao.NoteDao;
import com.moyang.mote.db.modao.entity.EntityNote;

import org.apache.commons.collections4.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @Description: 笔记数据仓库
 * @author: moyang
 * @date: 2022/8/13 23:43
 */
public class NoteRepository {

    /**
     * 查询文件夹下所有文件
     * @param folderUuid 文件夹UUID
     * @return 笔记列表展示信息
     */
    public LiveData<List<NoteBean>> getNoteListByFolderUuid(String folderUuid) {
        LiveData<List<EntityNote>> entityNoteList = AppDataBase.getInstance()
                .noteDao().loadAllActiveNotesByFolder(folderUuid);
        return Transformations.map(entityNoteList, this::entityNoteList2Bean);
    }

    /**
     * 查询文件夹下所有文件
     * @return 笔记列表展示信息
     */
    public LiveData<List<NoteBean>> getAllNote() {
        LiveData<List<EntityNote>> entityNoteList = AppDataBase.getInstance()
                .noteDao().loadAllActiveNotes();
        return Transformations.map(entityNoteList, this::entityNoteList2Bean);
    }

    /**
     * 查询文件夹下所有文件
     * @return 笔记列表展示信息
     */
    public LiveData<List<NoteBean>> getRecentDeletedNote() {
        long day30 = System.currentTimeMillis() - 30 * DateUtils.DAY_IN_MILLIS;
        LiveData<List<EntityNote>> entityNoteList = AppDataBase.getInstance()
                .noteDao().loadRecentDeletedNotes(day30);
        return Transformations.map(entityNoteList, this::entityNoteList2Bean);
    }

    public NoteBean getNoteByUuid(String noteUuid) {
        EntityNote entityNote = AppDataBase.getInstance()
                .noteDao().getNoteByUuid(noteUuid);
        NoteBean noteBean = new NoteBean();
        noteBean.syncNote(entityNote);
        return noteBean;
    }

    public long insertOrReplaceNote(NoteBean noteBean) {
        final NoteDao noteDao = AppDataBase.getInstance().noteDao();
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

    public void updateNoteDeletedByUuid(String noteUuid) {
        final NoteDao noteDao = AppDataBase.getInstance().noteDao();
        Set<String> uuidSet = new HashSet<>(Collections.singleton(noteUuid));
        noteDao.updateNoteDeletedOrNotByUuId(YES, System.currentTimeMillis(), uuidSet);
    }
}
