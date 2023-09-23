package com.moyang.mote.commons;

import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_BOTTOM;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_MIDDLE;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_ONE;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_TOP;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_COPY;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_LINK;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_PRINT;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_SAVE_FILE;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_DOC;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_HTML;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_PDF;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_TXT;

import androidx.annotation.IntDef;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/17 15:23
 */
public class CommonConstants {

    @IntDef({OPTION_COPY, OPTION_PRINT, OPTION_LINK, OPTION_SAVE_FILE})
    //表示注解所存活的时间,在运行时,而不会存在. class 文件.
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShareOption {
        int OPTION_COPY = 0;
        int OPTION_PRINT = 1;
        int OPTION_LINK = 2;
        int OPTION_SAVE_FILE = 3;
    }

    @IntDef({TYPE_TXT, TYPE_HTML, TYPE_DOC, TYPE_PDF})
    //表示注解所存活的时间,在运行时,而不会存在. class 文件.
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShareType {
        int TYPE_TXT = 0;
        int TYPE_HTML = 1;
        int TYPE_DOC = 2;
        int TYPE_PDF = 3;
    }

    @IntDef({GROUP_TYPE_TOP, GROUP_TYPE_ONE, GROUP_TYPE_MIDDLE, GROUP_TYPE_BOTTOM})
    //表示注解所存活的时间,在运行时,而不会存在. class 文件.
    @Retention(RetentionPolicy.SOURCE)
    public @interface GroupType {
        int GROUP_TYPE_TOP = 1;
        int GROUP_TYPE_ONE = 0;
        int GROUP_TYPE_MIDDLE = 2;
        int GROUP_TYPE_BOTTOM = 3;
    }

}
