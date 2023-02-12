package com.moyang.mote.utils;

import android.text.TextUtils;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

/**
 * @Description: json 操作工具类
 * @author: moyang
 * @date: 2022/10/30 20:48
 */
public class MsonUtils {
    private static final String TAG = "MsonUtils";
    private static Gson gson;

    /**
     * json字符串转object
     * @param json json字符串
     * @param className 实体类
     * @param <T> 泛型类型
     * @return 实体类对象
     */
    public static <T> T getObjectFromJson(String json, Class<T> className) {
        if (TextUtils.isEmpty(json)) {
            return null;
        }
        if (gson == null) {
            gson = new Gson();
        }
        try {
            T result = gson.fromJson(json, className);
            if (result == null) {
                Log.e(TAG, "getObjectFromJson fail, result is null");
            }
            return result;
        } catch (JsonSyntaxException exception) {
            Log.e(TAG, "getObjectFromJson error, result is null" + exception.getMessage());
        }
        return null;
    }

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
