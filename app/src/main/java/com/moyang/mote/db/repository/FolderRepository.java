package com.moyang.mote.db.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;

import com.moyang.mote.db.modao.AppDataBase;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.dao.FolderDao;
import com.moyang.mote.db.modao.entity.EntityFolder;

import org.apache.commons.collections4.CollectionUtils;

import java.util.ArrayList;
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
                .folderDao().loadAllFolders();
        return Transformations.map(entityFolderList, this::entityFolderList2Bean);
    }

    private List<FolderBean> entityFolderList2Bean(List<EntityFolder> entityFolderList) {
        List<FolderBean> folderBeanList = new ArrayList<>();
        if (CollectionUtils.isEmpty(entityFolderList)) {
            return folderBeanList;
        }
        for (EntityFolder folder : entityFolderList) {
            FolderBean folderBean = new FolderBean();
            folderBean.syncFolder(folder);
            folderBeanList.add(folderBean);
        }
        return folderBeanList;
    }

    /**
     * 插入文件文件夹
     * @param folderBean 文件及数据
     * @return 文件夹id
     */
    public long insertOrReplaceFolder(FolderBean folderBean) {
        final FolderDao folderDao = AppDataBase.getInstance().folderDao();
        return folderDao.insertFolder(folderBean);
    }
}
