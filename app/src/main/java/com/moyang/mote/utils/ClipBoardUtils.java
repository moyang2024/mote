package com.moyang.mote.utils;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;

import com.moyang.mote.commons.manager.MoActivityManager;

/**
 * @Description: 剪切板操作工具类
 * @author: moyang
 * @date: 2023/4/5 1:21
 */
public class ClipBoardUtils {

    /**
     * 获取剪切板内容(只能在可见页面使用)
     */
    public static String getClipboardPlainText() {
        Activity activity = MoActivityManager.getInstance().getCurrentActivity();
        if (activity == null) {
            return null;
        }
        ClipboardManager manager = (ClipboardManager) activity.getSystemService(Context.CLIPBOARD_SERVICE);
        if (manager != null) {
            if (manager.hasPrimaryClip() && manager.getPrimaryClip().getItemCount() > 0) {
                CharSequence text = manager.getPrimaryClip().getItemAt(0).getText();
                String plainTextString = String.valueOf(text);
                if (!TextUtils.isEmpty(plainTextString)) {
                    return plainTextString;
                }
            }
        }
        return "";
    }


}
