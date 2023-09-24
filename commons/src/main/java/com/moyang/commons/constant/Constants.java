package com.moyang.commons.constant;


/**
 * 全局常量
 * @author moyang
 */
public final class Constants {

    public static final class IntentKey {
        public static final String NOTE_UUID = "noteUuid";
        public static final String EDIT_STATUS = "editStatus";
        public static final String NEW_NOTE = "newNote";
        public static final String FOLDER_UUID = "folderUuid";
        public static final String FOLDER_NAME = "folderName";
    }

    public static final class NoteEditStatus {
        public static final int SHOW_DETAIL = 0;
        public static final int EDIT = 1;
    }

    /**
     * 编辑页面 菜单按钮
     */
    public static final class NoteEditMenuIndex {
        public static final int DEFAULT = -1;
        public static final int TODO = 0;
        public static final int FONT = 1;
        public static final int PARAGRAPH = 2;
        public static final int IMAGE = 3;
        public static final int MORE = 4;
    }

    public static final class DefaultValue {
        public static final long DEFAULT_NOTE_ID = -1L;
    }

    public static final class ActivityResult {
        public static final int CODE_TAKE_PHOTO = 1;
        public static final int CODE_SELECT_PICTURE = 2;
    }

}
