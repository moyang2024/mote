package com.moyang.mote.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * @Description: 自定义WebView
 * @author: moyang
 * @date: 2022/8/14 15:03
 */
public class MoWebView extends WebView {
    private static final String TAG = "MoWebView";

    public MoWebView(@NonNull Context context) {
        super(context);
        init();
    }

    public MoWebView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public MoWebView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        Log.i(TAG, "MoWebView init ... ");
        setHorizontalScrollBarEnabled(false);
        this.setWebViewClient(new WebViewClient(){
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                Log.i(TAG, "onPageStarted ... ");
                super.onPageStarted(view, url, favicon);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                Log.i(TAG, "onPageFinished ... ");
                super.onPageFinished(view, url);
            }

            @Override
            public void onLoadResource(WebView view, String url) {
                Log.i(TAG, "onLoadResource ... ");
                super.onLoadResource(view, url);
            }

            @Override
            public void onPageCommitVisible(WebView view, String url) {
                Log.i(TAG, "onPageCommitVisible ... ");
                super.onPageCommitVisible(view, url);
            }
        });
        WebSettings webSettings = this.getSettings();
        webSettings.setAllowFileAccess(true);
        loadUrl("file:///android_asset/static/index.html");
    }
}
