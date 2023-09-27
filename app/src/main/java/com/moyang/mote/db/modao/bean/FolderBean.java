package com.moyang.mote.db.modao.bean;

import static com.moyang.commons.constant.DbConstant.NO;
import static com.moyang.commons.constant.DbConstant.YES;
import static com.moyang.mote.commons.FolderConstants.FOLDER_ALL_UUID;
import static com.moyang.mote.commons.FolderConstants.FOLDER_DELETED_UUID;
import static com.moyang.mote.commons.FolderConstants.FOLDER_MINE_UUID;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_DEFAULT;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_RECENT_DELETE;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_USER;

import android.os.Parcel;
import android.os.Parcelable;

import com.moyang.mote.R;
import com.moyang.mote.db.modao.entity.EntityFolder;
import com.moyang.mote.utils.MoUtils;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/22 23:45
 */
public class FolderBean extends EntityFolder implements Parcelable {

    public int noteCount;

    public FolderBean() {
    }

    protected FolderBean(Parcel in) {
        this.id = in.readLong();
        this.uuid = in.readString();
        this.name = in.readString();
        this.noteCount = in.readInt();
        this.color = in.readInt();
        this.type = in.readInt();
        this.sortIndex = in.readInt();
        this.createTime = in.readLong();
        this.updateTime = in.readLong();
        this.deleted = in.readInt();
    }

    public static final Creator<FolderBean> CREATOR = new Creator<>() {
        @Override
        public FolderBean createFromParcel(Parcel in) {
            return new FolderBean(in);
        }

        @Override
        public FolderBean[] newArray(int size) {
            return new FolderBean[size];
        }
    };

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

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(id);
        dest.writeString(uuid);
        dest.writeString(name);
        dest.writeInt(noteCount);
        dest.writeInt(color);
        dest.writeInt(type);
        dest.writeInt(sortIndex);
        dest.writeLong(createTime);
        dest.writeLong(updateTime);
        dest.writeInt(deleted);
    }
}
