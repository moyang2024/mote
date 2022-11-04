package com.moyang.commons.constant;


/**
 * 全局常量
 * @author moyang
 */
public final class Constants {

    public static final class IntentKey {
        public static final String NOTE_ID = "noteId";
        public static final String EDIT_STATUS = "editStatus";
    }

    public static final class NoteEditStatus {
        public static final String EDIT = "edit";
        public static final String INSERT = "insert";
        public static final String SHOW_DETAIL = "showDetail";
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

}
