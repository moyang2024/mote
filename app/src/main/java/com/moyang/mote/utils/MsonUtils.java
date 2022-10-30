package com.moyang.mote.utils;

import com.google.gson.Gson;

/**
 * @Description: json 操作工具类
 * @author: moyang
 * @date: 2022/10/30 20:48
 */
public class MsonUtils {
    private static final String TAG = "MsonUtils";
    private static Gson gson;

    /**
     * Object to Json String
     *
     * @param object java对象
     * @return string
     */
    public static String getJson(Object object) {
        if (object == null) {
            return null;
        }
        if (gson == null) {
            gson = new Gson();
        }
        return gson.toJson(object);
    }
}
