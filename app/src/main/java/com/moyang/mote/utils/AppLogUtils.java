package com.moyang.mote.utils;

import android.util.Log;

/**
 * @Description: 笔记打印log
 * @author: moyang
 * @date: 2023/2/18 15:02
 */
public class AppLogUtils {
    /**
     * 规定每段显示的长度
     */
    private static final int LOG_MAX_LENGTH = 2000;

    public static void info(String tag, String msg) {
        int strLength = msg.length();
        int start = 0;
        int end = LOG_MAX_LENGTH;
        for (int i = 0; i < (strLength / LOG_MAX_LENGTH) + 1; i++) {
            //剩下的文本还是大于规定长度则继续重复截取并输出
            if (strLength > end) {
                Log.i(tag + i, msg.substring(start, end));
                start = end;
                end = end + LOG_MAX_LENGTH;
            } else {
                Log.i(tag, msg.substring(start, strLength));
                break;
            }
        }
    }
}
