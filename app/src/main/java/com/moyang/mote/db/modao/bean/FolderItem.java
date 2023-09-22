package com.moyang.mote.db.modao.bean;

/**
 * @Description: 文件夹视图渲染item数据
 * @author: moyang
 * @date: 2023/9/22 23:41
 */
public class FolderItem extends FolderBean {

    public void buildFromFolder(FolderBean bean) {
        if (bean != null) {
            this.id = bean.id;
            this.name = bean.name;
            this.noteCount = bean.noteCount;
            this.color = bean.color;
            this.createTime = bean.createTime;
            this.updateTime = bean.updateTime;
            this.deleted = bean.deleted;
        }
    }
}
