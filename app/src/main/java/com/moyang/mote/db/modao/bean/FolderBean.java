package com.moyang.mote.db.modao.bean;

import static com.moyang.commons.constant.DbConstant.NO;
import static com.moyang.commons.constant.DbConstant.YES;
import static com.moyang.mote.commons.FolderConstants.FOLDER_ALL_UUID;
import static com.moyang.mote.commons.FolderConstants.FOLDER_DELETED_UUID;
import static com.moyang.mote.commons.FolderConstants.FOLDER_MINE_UUID;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_DEFAULT;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_RECENT_DELETE;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_USER;

import com.moyang.mote.R;
import com.moyang.mote.db.modao.entity.EntityFolder;
import com.moyang.mote.utils.MoUtils;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/22 23:45
 */
public class FolderBean extends EntityFolder {

    public int noteCount;

    public int getSortIndex() {
        return this.sortIndex;
    }

    public static FolderBean getNewFolder(String result) {
        FolderBean folder = new FolderBean();
        folder.uuid = MoUtils.getFolderUuid();
        folder.name = result;
        folder.noteCount = 0;
        folder.color = 0;
        folder.type = TYPE_USER;
        folder.sortIndex = 0;
        folder.createNewFolder();
        return folder;
    }

    public void markDeleteFolder() {
        this.updateTime = System.currentTimeMillis();
        this.deleted = YES;
    }

    public void updateFolder() {
        this.updateTime = System.currentTimeMillis();
        this.deleted = NO;
    }

    public void createNewFolder() {
        long now = System.currentTimeMillis();
        this.createTime = now;
        this.updateTime = now;
        this.deleted = NO;
    }

    public void syncFolder(EntityFolder folder, int noteCount) {
        if (folder != null) {
            this.id = folder.id;
            this.uuid = folder.uuid;
            this.name = folder.name;
            this.noteCount = noteCount;
            this.color = folder.color;
            this.type = folder.type;
            this.sortIndex = folder.sortIndex;
            this.createTime = folder.createTime;
            this.updateTime = folder.updateTime;
            this.deleted = folder.deleted;
        }
    }

    public static FolderBean buildDefaultFolderAll(int sum) {
        FolderBean allFolder = new FolderBean();
        allFolder.id = 0;
        allFolder.uuid = FOLDER_ALL_UUID;
        allFolder.name = MoUtils.getString(R.string.default_folder_all);
        allFolder.noteCount = sum;
        allFolder.color = 0;
        allFolder.type = TYPE_DEFAULT;
        allFolder.sortIndex = -1;
        allFolder.createNewFolder();
        return allFolder;
    }

    public static FolderBean buildDefaultFolderMine() {
        FolderBean myFolder = new FolderBean();
        myFolder.id = 1;
        myFolder.uuid = FOLDER_MINE_UUID;
        myFolder.name = MoUtils.getString(R.string.default_folder_mine);
        myFolder.noteCount = 0;
        myFolder.color = 0;
        myFolder.type = TYPE_DEFAULT;
        myFolder.sortIndex = -1;
        myFolder.createNewFolder();
        return myFolder;
    }

    public static FolderBean buildDefaultFolderDeleted(int count) {
        FolderBean allFolder = new FolderBean();
        allFolder.id = 2;
        allFolder.uuid = FOLDER_DELETED_UUID;
        allFolder.name = MoUtils.getString(R.string.default_folder_deleted);
        allFolder.noteCount = count;
        allFolder.color = 0;
        allFolder.type = TYPE_RECENT_DELETE;
        allFolder.sortIndex = -1;
        allFolder.createNewFolder();
        return allFolder;
    }

}
