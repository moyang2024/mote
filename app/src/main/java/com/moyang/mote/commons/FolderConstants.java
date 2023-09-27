package com.moyang.mote.commons;

import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_DEFAULT;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_RECENT_DELETE;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_SMART;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_USER;

import androidx.annotation.IntDef;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * @Description: 文件夹相关常量
 * @author: moyang
 * @date: 2023/9/23 12:53
 */
public class FolderConstants {

    public static final String SP_KEY_FOLDER_INIT = "folder_init";

    public static final String FOLDER_ALL_UUID = "FOLDER_00000000";

    public static final String FOLDER_MINE_UUID = "FOLDER_11111111";

    public static final String FOLDER_DELETED_UUID = "FOLDER_99999999";

    @IntDef({TYPE_DEFAULT, TYPE_USER, TYPE_SMART, TYPE_RECENT_DELETE})
    //表示注解所存活的时间,在运行时,而不会存在. class 文件.
    @Retention(RetentionPolicy.SOURCE)
    public @interface FolderType {
        int TYPE_DEFAULT = 0;
        int TYPE_USER = 1;
        int TYPE_SMART = 2;
        int TYPE_RECENT_DELETE = 3;
    }
}
