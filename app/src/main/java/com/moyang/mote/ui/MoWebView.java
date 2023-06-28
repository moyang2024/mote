package com.moyang.mote.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.moyang.mote.utils.MsonUtils;

/**
 * @Description: 自定义WebView
 * @author: moyang
 * @date: 2022/8/14 15:03
 */
public class MoWebView extends WebView {
    private static final String TAG = "MoWebView";

    private PageFinishListener mListener;
    private static final int PROGRESS_FINISHED = 100;

    public MoWebView(@NonNull Context context) {
        super(context);
        init();
    }

    public MoWebView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        Log.i("moyang99", "attrs 1 == " + MsonUtils.getJson(attrs));
        init();
    }

    public MoWebView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        Log.i("moyang99", "attrs 2 == " + MsonUtils.getJson(attrs));
        init();
    }

    @SuppressLint("SetJavaScriptEnabled")
    private void init() {
        Log.i(TAG, "MoWebView init ... ");
        setHorizontalScrollBarEnabled(false);
        setWebViewClient(new WebViewClient(){

            @Override
            public void onPageFinished(WebView view, String url) {
                Log.i(TAG, "onPageFinished ... ");
                if (mListener != null) {
                    mListener.pageFinish();
                    mListener = null;
                }
                super.onPageFinished(view, url);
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
                Log.i(TAG, "onConsoleMessage "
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
        loadUrl("file:///android_asset/static/index.html");
    }

    @Override
    public boolean onCheckIsTextEditor() {
        return true;
    }

    @Override
    public void evaluateJavascript(@NonNull String script, @Nullable ValueCallback<String> resultCallback) {
        Log.i(TAG, "evaluateJavascript " + " --- script --- " + script);
        super.evaluateJavascript(script, resultCallback);
    }

    public void setPageListener(PageFinishListener pageListener) {
        mListener = pageListener;
        if (getProgress() == PROGRESS_FINISHED && mListener != null) {
            mListener.pageFinish();
            mListener = null;
        }
    }

    public interface PageFinishListener {
        /**
         * 页面加载完
         */
        void pageFinish();
    }
}
