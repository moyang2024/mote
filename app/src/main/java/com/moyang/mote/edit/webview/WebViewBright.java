package com.moyang.mote.edit.webview;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;

import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.ui.MoWebView;
import com.moyang.mote.utils.MsonUtils;

/**
 * @Description: js接口函数实现
 * @author: moyang
 * @date: 2022/10/30 20:16
 */
public class WebViewBright implements IWebViewInterface, IJsCallback {
    private static final String TAG = "WebViewBright";
    private static final String MOTE_BRIDGE = "moteBridge.";

    private static final String PRE_JAVASCRIPT = "javascript:";


    private final MoWebView mWebView;

    @SuppressLint("JavascriptInterface")
    public WebViewBright(MoWebView webView) {
        this.mWebView = webView;
        this.mWebView.addJavascriptInterface(this, "moteAndroid");
    }

    @Override
    public void renderMote(boolean readonly, String content) {
        String html = TextUtils.isEmpty(content) ? "" : content;
        JsSetting jsSetting = new JsSetting();
        jsSetting.setReadonly(readonly);
        String method = "renderOneNote('" + MsonUtils.getJson(jsSetting) + "', " + html + ")";
        exeMoteScript(method, null);
    }

    @Override
    public void getContent(ValueCallback<String> valueCallback) {
        String method = "getContent()";
        exeMoteScript(method, valueCallback);
    }

    @Override
    public void textBold() {
        String method = "bold()";
        exeMoteScript(method, null);
    }

    private void exeMoteScript(String method, ValueCallback<String> valueCallback) {
        if (mWebView == null) {
            return;
        }
        mWebView.evaluateJavascript(PRE_JAVASCRIPT + MOTE_BRIDGE + method, valueCallback);
    }

    @Override
    @JavascriptInterface
    public void onContentChange(String text) {
        Log.i(TAG, "onContentChange text == " + text);
        MoActivityManager.getInstance().getCurrentActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                getContent(value -> {
                    Log.i(TAG, "getContent value == " + value);
                });
            }
        });
    }
}
