package com.moyang.mote.utils;

import android.text.TextUtils;

import java.util.List;
import java.util.Set;

/**
 * @Description: 笔记数据处理
 * @author: moyang
 * @date: 2023/3/29 21:25
 */
public class MoDataUtils {

    /**
     * 获取笔记标题
     * @param plainText 笔记纯文本内容
     * @return 笔记标题
     */
    public static String getTitle(String plainText) {
        String title = "";
        if (TextUtils.isEmpty(plainText)) {
            return title;
        }
        String[] paras = plainText.split("\n\n+");
        if (paras.length == 0) {
            return title;
        }
        if (!TextUtils.isEmpty(paras[0])) {
            return paras[0];
        }
        if (paras.length == 1) {
            return title;
        }
        return paras[1];
    }

    public static int getListSize(List<?> list) {
        return list == null ? 0 : list.size();
    }

    public static int getSetSize(Set<?> set) {
        return set == null ? 0 : set.size();
    }

}
