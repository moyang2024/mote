package com.moyang.mote.commons;

import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_COPY;

import androidx.annotation.IntDef;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/17 15:23
 */
public class CommonConstants {

    @IntDef(OPTION_COPY)
    //表示注解所存活的时间,在运行时,而不会存在. class 文件.
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShareOption {
        int OPTION_COPY = 0;
        int OPTION_PRINT = 1;
        int OPTION_LINK = 2;
        int OPTION_SAVE_FILE = 3;
    }

}
