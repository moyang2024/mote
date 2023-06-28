package com.moyang.mote.business.collect;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.moyang.mote.utils.AppLogUtils;
import com.moyang.mote.utils.MsonUtils;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;

/**
 * @Description: 网页收藏 webView
 * @author: moyang
 * @date: 2023/2/17 0:22
 */
public class CollectWebView extends WebView {
    private static final String TAG = "CollectWebView";

    private String mHost;

    public CollectWebView(@NonNull Context context) {
        super(context);
        init();
    }

    public CollectWebView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public CollectWebView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    @SuppressLint({"SetJavaScriptEnabled", "JavascriptInterface"})
    private void init() {
        Log.i(TAG, "CollectWebView init ... ");
        setHorizontalScrollBarEnabled(false);
        addJavascriptInterface(CollectWebView.this, "moStore");
        setWebViewClient(new WebViewClient(){
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                Log.i(TAG, "onPageStarted ... ");
                if (!TextUtils.isEmpty(url)) {
                    mHost = Uri.parse(url).getHost();
                }
                super.onPageStarted(view, url, favicon);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                Log.i(TAG, "onPageFinished ... " + getProgress());
                if (getProgress() == 100) {
                    String entry = " var article = new MoStore(document,\"\").startParse(); window.moStore.parseComplete(article);";
                    String collectScript = "let collectScript = document.createElement(\"script\");";
                    collectScript += "collectScript.src=\"https://"+ mHost +"/mostore.js\";";
                    collectScript += "collectScript.onload = function(){"+
                            entry  +"};";
                    collectScript += "document.head.appendChild(collectScript);";
                    if (view != null) {
                        view.loadUrl("javascript: " + collectScript, null);
                    }
                }
                super.onPageFinished(view, url);
            }

            @Nullable
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                String interceptUrl = "https://" + mHost + "/mostore.js";
                WebResourceResponse response = null;
                if (request == null) {
                    return null;
                }
                if (TextUtils.equals(request.getUrl().toString(),interceptUrl)) {
                    InputStream localJs = null;
                    String mimeType = null;
                    Log.i(TAG,"shouldInterceptRequest request url " + request.getUrl());
                    try {
                        localJs = getResources().getAssets().open("mostore.js");
                        mimeType = URLConnection.guessContentTypeFromStream(localJs);
                    } catch (IOException e) {
                        Log.e(TAG,"shouldInterceptRequest IOException " + e);
                    }

                    response = new WebResourceResponse(mimeType,"UTF-8", localJs);
                } else {
                    return null;
                }
                return response;
            }


        });
        setWebChromeClient(new WebChromeClient(){
            @Override
            public void onRequestFocus(WebView view) {
                Log.i(TAG, "onRequestFocus ... ");
                super.onRequestFocus(view);
            }

            @Override
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                AppLogUtils.info(TAG, "onConsoleMessage "
                        + "--- sourceId ---" + consoleMessage.sourceId()
                        + " --- lineNumber --- " + consoleMessage.lineNumber()
                        + " --- message --- " + consoleMessage.message());
                return super.onConsoleMessage(consoleMessage);
            }
        });
        WebSettings webSettings = getSettings();
        webSettings.setAllowFileAccess(true);
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDefaultTextEncodingName("utf-8");
        setWebContentsDebuggingEnabled(true);
    }

    @JavascriptInterface
    public void parseComplete(String articleInfo) {
        AppLogUtils.info(TAG,"parseComplete articleInfo = " + articleInfo);
        ArticleParseResult parseResult = MsonUtils.getObjectFromJson(articleInfo, ArticleParseResult.class);
        // 保存结果到数据库
        CollectManager.saveNoteContent(parseResult);
    }
}
