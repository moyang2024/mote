package com.moyang.mote.utils;

import android.text.TextUtils;
import android.util.Log;

import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.edit.webview.JsNoteData;

import org.apache.commons.text.StringEscapeUtils;

/**
 * @Description: Js接口处理
 * @author: moyang
 * @date: 2022/11/4 23:55
 */
public class JsUtils {

    private static final String TAG = "JsUtils";

    private static final String NULL = "null";

    private static final String SYMBOL_QUOTE = "\"";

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

    public static String dealJsString(String value) {
        if (TextUtils.isEmpty(value) || TextUtils.equals(NULL, value)) {
            return "";
        }
        if (value.startsWith(SYMBOL_QUOTE) && value.endsWith(SYMBOL_QUOTE)) {
            value = value.substring(1, value.length()-1);
        }
        return StringEscapeUtils.unescapeEcmaScript(value);
    }
}
