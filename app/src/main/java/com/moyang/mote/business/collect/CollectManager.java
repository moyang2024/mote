package com.moyang.mote.business.collect;

import android.text.TextUtils;
import android.util.Log;

import com.moyang.mote.MoteApplication;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/2/17 0:30
 */
public class CollectManager {

    private static CollectWebView collectWebView;

    private static final String COLLECT_SCRIPT = "";


    public static void startCollect(String url) {
        url = "https://mp.weixin.qq.com/s/xwhuQGfhcQsjDUU80N4CCw";
        if (collectWebView == null) {
            collectWebView = new CollectWebView(MoteApplication.getContext());
        }
        if (TextUtils.isEmpty(url)) {
            return;
        }
        Log.i("moyang","startCollect url == " + url);
        collectWebView.loadUrl(url);
    }
}
