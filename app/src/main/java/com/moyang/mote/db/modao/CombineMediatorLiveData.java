package com.moyang.mote.db.modao;

import static com.moyang.commons.constant.DbConstant.NO;
import static com.moyang.commons.constant.DbConstant.YES;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;

import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.FolderItem;
import com.moyang.mote.db.modao.entity.EntityFolder;
import com.moyang.mote.db.modao.entity.EntityNote;
import com.moyang.mote.home.folder.FolderCompare;
import com.moyang.mote.utils.MoDataUtils;

import org.apache.commons.collections4.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/27 1:07
 */
public class CombineMediatorLiveData <T> extends MediatorLiveData<List<FolderBean>> {

    private List<EntityFolder> mFolderList;

    private List<EntityNote> mNoteList;

    @Override
    public <S> void addSource(@NonNull LiveData<S> source, @NonNull Observer<? super S> onChanged) {
        super.addSource(source, onChanged);
    }

    public void addSources(LiveData<List<EntityFolder>> entityFolderList, LiveData<List<EntityNote>> entityNoteList) {
        this.addSource(entityFolderList, folderList -> {
            mFolderList = folderList;
            this.setValue(combine(folderList, mNoteList));
        });

        this.addSource(entityNoteList, noteList -> {
            mNoteList = noteList;
            setValue(combine(mFolderList, noteList));
        });

    }

    private List<FolderBean> combine(List<EntityFolder> folderList, List<EntityNote> noteList) {
        if (CollectionUtils.isEmpty(noteList) || CollectionUtils.isEmpty(folderList)) {
            final List<FolderBean> beanList = this.entityFolderList2Bean(folderList, null);
            return addConfigFolder(beanList, null);
        }
        final Map<Integer, List<EntityNote>> listMap = noteList.stream().collect(Collectors.groupingBy(item -> item.deleted));
        final List<EntityNote> activeNotes = listMap.get(NO);
        if (CollectionUtils.isNotEmpty(activeNotes)) {
            final Map<String, Long> map = activeNotes.stream().collect(Collectors.groupingBy(item -> item.foldUuid, Collectors.counting()));
            final List<FolderBean> beanList = this.entityFolderList2Bean(folderList, map);
            return addConfigFolder(beanList, listMap);
        }
        return addConfigFolder(new ArrayList<>(), listMap);
    }

    private List<FolderBean> entityFolderList2Bean(List<EntityFolder> entityFolderList,@Nullable Map<String, Long> map) {
        List<FolderBean> folderBeanList = new ArrayList<>();
        if (CollectionUtils.isEmpty(entityFolderList)) {
            return folderBeanList;
        }
        for (@NonNull EntityFolder folder : entityFolderList) {
            FolderBean folderBean = new FolderBean();
            final Long count = map == null ? Long.valueOf(0L) : map.getOrDefault(folder.uuid, 0L);
            int noteCount = count == null ? 0 : count.intValue();
            folderBean.syncFolder(folder, noteCount);
            folderBeanList.add(folderBean);
        }
        return folderBeanList.stream().sorted(new FolderCompare(null)).collect(Collectors.toList());
    }


    private List<FolderBean> addConfigFolder(@NonNull List<FolderBean> beanList, Map<Integer, List<EntityNote>> listMap) {
        final List<EntityNote> deletedNotes = listMap == null ? null : listMap.get(YES);
        final List<EntityNote> activeNotes = listMap == null ? null : listMap.get(NO);
        int sum = MoDataUtils.getListSize(activeNotes);
        int deletedCount = MoDataUtils.getListSize(deletedNotes);
        // 添加全部笔记文件夹
        final FolderBean folderAll = FolderBean.buildDefaultFolderAll(sum);
        FolderItem folderItem = new FolderItem();
        folderItem.buildFromFolder(folderAll);
        beanList.add(0, folderItem);
        // 添加最新删除文件夹
        final FolderBean folderDeleted = FolderBean.buildDefaultFolderDeleted(deletedCount);
        FolderItem folderDeletedItem = new FolderItem();
        folderDeletedItem.buildFromFolder(folderDeleted);
        beanList.add(folderDeletedItem);
        return beanList;
    }
}
