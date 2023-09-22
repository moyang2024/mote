package com.moyang.mote.db.modao.bean;

import com.moyang.mote.db.modao.entity.EntityFolder;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/22 23:45
 */
public class FolderBean extends EntityFolder {

    public void syncFolder(EntityFolder folder) {
        if (folder != null) {
            this.id = folder.id;
            this.name = folder.name;
            this.noteCount = folder.noteCount;
            this.color = folder.color;
            this.createTime = folder.createTime;
            this.updateTime = folder.updateTime;
            this.deleted = folder.deleted;
        }
    }
}
