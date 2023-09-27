package com.moyang.mote.db.repository;

import androidx.lifecycle.LiveData;

import com.moyang.mote.db.modao.AppDataBase;
import com.moyang.mote.db.modao.CombineMediatorLiveData;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.dao.FolderDao;
import com.moyang.mote.db.modao.entity.EntityFolder;
import com.moyang.mote.db.modao.entity.EntityNote;

import java.util.List;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/22 23:46
 */
public class FolderRepository {

    /**
     * 查询所有文件夹
     * @return 文件夹列表展示信息
     */
    public LiveData<List<FolderBean>> getAllFolder() {
        LiveData<List<EntityFolder>> entityFolderList = AppDataBase.getInstance()
                .folderDao().loadAllActiveFolder();
        LiveData<List<EntityNote>> entityNoteList = AppDataBase.getInstance()
                .noteDao().loadAllNotes();
        CombineMediatorLiveData<List<FolderBean>> mediatorLiveData = new CombineMediatorLiveData<>();
        mediatorLiveData.addSources(entityFolderList, entityNoteList);

        return mediatorLiveData;
    }

    /**
     * 插入文件文件夹
     * @param folderBean 文件及数据
     * @return 文件夹id
     */
    public long insertOrReplaceFolder(FolderBean folderBean) {
        final FolderDao folderDao = AppDataBase.getInstance().folderDao();
        final int sortIndex = folderDao.loadLastSortIndexFolder();
        folderBean.sortIndex = sortIndex + 1;
        return folderDao.insertFolder(folderBean);
    }
}
