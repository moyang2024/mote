package com.moyang.mote.utils;

import android.util.Log;

import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.edit.webview.JsNoteData;

/**
 * @Description: Js接口处理
 * @author: moyang
 * @date: 2022/11/4 23:55
 */
public class JsUtils {

    private static final String TAG = "JsUtils";

    public static NoteBean buildNoteData(String value) {
        Log.i(TAG, "buildNoteData value === " + value);
        JsNoteData noteData = MsonUtils.getObjectFromJson(value, JsNoteData.class);
        NoteBean noteBean = new NoteBean();
        if (noteData == null) {
            return noteBean;
        }
        noteBean.htmlContent = noteData.getHtml();
        noteBean.title = noteData.getTitle();
        return noteBean;
    }
}
