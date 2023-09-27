package com.moyang.mote.db.modao.bean;

import com.moyang.mote.db.modao.entity.EntityFolder;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

/**
 * @Description: 文件夹视图渲染item数据
 * @author: moyang
 * @date: 2023/9/22 23:41
 */
public class FolderItem extends FolderBean {

    public void buildFromFolder(FolderBean bean) {
        if (bean != null) {
            this.id = bean.id;
            this.uuid = bean.uuid;
            this.name = bean.name;
            this.noteCount = bean.noteCount;
            this.type = bean.type;
            this.sortIndex = bean.sortIndex;
            this.color = bean.color;
            this.createTime = bean.createTime;
            this.updateTime = bean.updateTime;
            this.deleted = bean.deleted;
        }
    }

    public int getSortIndex() {
        return this.sortIndex;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EntityFolder)) {
            return false;
        }
        EntityFolder folder = (EntityFolder) o;
        return new EqualsBuilder().append(uuid, folder.uuid)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(uuid).toHashCode();
    }
}
