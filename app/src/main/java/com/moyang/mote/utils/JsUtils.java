package com.moyang.mote.utils;

import android.text.TextUtils;
import android.util.Log;

import com.moyang.mote.db.modao.bean.MoElementInfo;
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
        MoElementInfo elementInfo = noteData.getElementInfo();
        String plainText = noteData.getPlainText();
        // 笔记标题
        noteBean.title = MoDataUtils.getTitle(plainText);
        // 笔记纯文本内容
        noteBean.plainText = plainText;
        // 笔记json格式内容
        noteBean.jsonContent = noteData.getJson();
        // 笔记富文本内容
        noteBean.htmlContent = noteData.getHtml();

        if (elementInfo != null) {
            // 纯文本个数
            noteBean.textCount = elementInfo.getTextCount();
            // 图片个数
            noteBean.imageCount = elementInfo.getImageCount();
            // 清单个数
            noteBean.checkListCount = elementInfo.getCheckListCount();
        }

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
