package com.moyang.mote.edit.webview;

import static com.moyang.commons.constant.Constants.NoteEditStatus.EDIT;
import static com.moyang.commons.constant.Constants.NoteEditStatus.SHOW_DETAIL;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;

import com.moyang.commons.async.ThreadManager;
import com.moyang.mote.edit.IEditCallBack;
import com.moyang.mote.edit.image.ImageElement;
import com.moyang.mote.ui.MoWebView;
import com.moyang.mote.utils.MsonUtils;

import org.apache.commons.text.StringEscapeUtils;

import java.util.List;

/**
 * @Description: js接口函数实现
 * @author: moyang
 * @date: 2022/10/30 20:16
 */
public class WebViewBright implements IWebViewInterface, IJsCallback {
    private static final String TAG = "WebViewBright";
    private static final String MOTE_BRIDGE = "androidEditorBridge.";

    private static final String PRE_JAVASCRIPT = "javascript:";


    private final MoWebView mWebView;

    private final IEditCallBack mEditCallBack;

    private boolean editorCreated;

    private String lastRenderData;

    @SuppressLint("JavascriptInterface")
    public WebViewBright(MoWebView webView, IEditCallBack editCallBack) {
        this.mWebView = webView;
        this.mEditCallBack = editCallBack;
        this.mWebView.addJavascriptInterface(this, "moteAndroid");
    }

    @Override
    public void renderMote(boolean isHtml, boolean readonly, String content) {
        String renderData = TextUtils.isEmpty(content) ? "" : content;
        if (TextUtils.equals(lastRenderData, renderData)) {
            Log.i(TAG, "renderMote lastRenderData == renderData");
            return;
        }
        JsSetting jsSetting = new JsSetting();
        jsSetting.setReadonly(readonly);
        jsSetting.setIsHtml(isHtml);
        jsSetting.setAndroid(true);
        String method = "renderOneNote(" + MsonUtils.getJson(jsSetting) + ", '" + enUnicode(renderData) + "')";
        exeMoteScriptNoCheck(method, null);
        lastRenderData = renderData;
    }

    private String enUnicode(String content) {
        return StringEscapeUtils.escapeJava(content);
    }

    @Override
    public void getData(ValueCallback<String> valueCallback) {
        String method = "getData()";
        exeMoteScript(method, valueCallback);
    }

    @Override
    public void setEditStatus(boolean isEdit) {
        String method = "setEditStatus(" + isEdit + ")";
        exeMoteScript(method, null);
    }

    @Override
    public void todoList(boolean isCheck) {
        String method = isCheck ? "checkTodoList": "todoList()";
        exeMoteScript(method, null);
    }

    @Override
    public void textBold() {
        String method = "bold()";
        exeMoteScript(method, null);
    }

    @Override
    public void textItalic() {
        String method = "italic()";
        exeMoteScript(method, null);
    }

    @Override
    public void textUnderline() {
        String method = "underline()";
        exeMoteScript(method, null);
    }

    @Override
    public void textStrikethrough() {
        String method = "strikethrough()";
        exeMoteScript(method, null);
    }

    @Override
    public void textForeColor(String color) {
        String method = "fontColor('" + color + "')";
        exeMoteScript(method, null);
    }

    @Override
    public void textBackColor(String color) {
        String method = "fontBackgroundColor('" + color + "')";
        exeMoteScript(method, null);
    }

    @Override
    public void textFontSize(int size) {
        String method = "fontSize('" + size + "px' )";
        exeMoteScript(method, null);
    }

    @Override
    public void paragraph() {
        String method = "paragraph()";
        exeMoteScript(method, null);
    }

    @Override
    public void heading1() {
        String method = "heading1()";
        exeMoteScript(method, null);
    }

    @Override
    public void heading2() {
        String method = "heading2()";
        exeMoteScript(method, null);
    }

    @Override
    public void heading3() {
        String method = "heading3()";
        exeMoteScript(method, null);
    }

    @Override
    public void heading4() {
        String method = "heading4()";
        exeMoteScript(method, null);
    }

    @Override
    public void justifyLeft() {
        String method = "justifyLeft()";
        exeMoteScript(method, null);
    }

    @Override
    public void justifyCenter() {
        String method = "justifyCenter()";
        exeMoteScript(method, null);
    }

    @Override
    public void justifyRight() {
        String method = "justifyRight()";
        exeMoteScript(method, null);
    }

    @Override
    public void justifyFull() {
        String method = "justifyFull()";
        exeMoteScript(method, null);
    }

    @Override
    public void indent() {
        String method = "indent()";
        exeMoteScript(method, null);
    }

    @Override
    public void outdent() {
        String method = "outdent()";
        exeMoteScript(method, null);
    }

    @Override
    public void numberedList() {
        String method = "numberedList()";
        exeMoteScript(method, null);
    }

    @Override
    public void bulletedList() {
        String method = "bulletedList()";
        exeMoteScript(method, null);
    }

    @Override
    public void undo() {
        String method = "undo()";
        exeMoteScript(method, null);
    }

    @Override
    public void redo() {
        String method = "redo()";
        exeMoteScript(method, null);
    }

    @Override
    public void addImage(ImageElement imageElement) {
        String method = "insertImage('" + MsonUtils.getJson(imageElement) + "')";
        exeMoteScript(method, null);
    }

    @Override
    public void addImageList(List<ImageElement> imageElementList) {
        String method = "insertImageList('" + MsonUtils.getJson(imageElementList) + "')";
        exeMoteScript(method, null);
    }

    private void exeMoteScript(String method, ValueCallback<String> valueCallback) {
        if (mWebView == null || !editorCreated) {
            return;
        }
        mWebView.evaluateJavascript(PRE_JAVASCRIPT + MOTE_BRIDGE + method, valueCallback);
    }

    private void exeMoteScriptNoCheck(String method, ValueCallback<String> valueCallback) {
        if (mWebView == null) {
            return;
        }
        mWebView.evaluateJavascript(PRE_JAVASCRIPT + MOTE_BRIDGE + method, valueCallback);
    }

    @Override
    @JavascriptInterface()
    public void onContentChange(String text) {
        Log.i(TAG, "onContentChange text == " + text);
    }

    @Override
    @JavascriptInterface()
    public void onLoaded() {
        Log.i(TAG, "onLoaded");
        ThreadManager.getInstance().runOnMain(new Runnable() {
            @Override
            public void run() {
                editorCreated  = true;
                mEditCallBack.onLoaded();
            }
        });
    }

    @Override
    @JavascriptInterface()
    public void onSwitchStatus(boolean isEdit) {
        Log.i(TAG, "onSwitchStatus isEdit == " + isEdit);
        ThreadManager.getInstance().runOnMain(new Runnable() {
            @Override
            public void run() {
                int status = isEdit ? EDIT : SHOW_DETAIL;
                mEditCallBack.onEditorModeChange(status);
            }
        });
    }

    @Override
    @JavascriptInterface()
    public void onTextStyleChange(String textStyle) {
        Log.i(TAG, "onTextStyleChange textStyle == " + textStyle);
        mEditCallBack.onTextStyleChange(textStyle);
    }

    @Override
    @JavascriptInterface()
    public void onUndoStackChange(boolean isEnable) {
        ThreadManager.getInstance().runOnMain(new Runnable() {
            @Override
            public void run() {
                mEditCallBack.onUndoChange(isEnable);
            }
        });
    }

    @Override
    @JavascriptInterface()
    public void onRedoStackChange(boolean isEnable) {
        ThreadManager.getInstance().runOnMain(new Runnable() {
            @Override
            public void run() {
                mEditCallBack.onRedoChange(isEnable);
            }
        });
    }

    @Override
    @JavascriptInterface()
    public void onClickEditor() {
        ThreadManager.getInstance().runOnMain(new Runnable() {
            @Override
            public void run() {
                mEditCallBack.onClickEditor();
            }
        });
    }
}
