package com.moyang.mote.utils;

import android.util.Log;

import com.moyang.mote.db.modao.bean.NoteBean;

import org.apache.commons.text.StringEscapeUtils;

/**
 * @Description: Js接口处理
 * @author: moyang
 * @date: 2022/11/4 23:55
 */
public class JsUtils {

    private static final String TAG = "JsUtils";

    public static NoteBean buildNoteData(String value) {
        Log.i(TAG, "buildNoteData value === " + value);
        String content = StringEscapeUtils.unescapeEcmaScript(value);
        NoteBean noteBean = new NoteBean();
        noteBean.htmlContent = content;
        return noteBean;
    }
}
