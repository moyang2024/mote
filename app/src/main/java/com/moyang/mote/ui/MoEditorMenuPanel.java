package com.moyang.mote.ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.moyang.commons.constant.Constants;
import com.moyang.mote.R;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.databinding.EditorPanelFontBinding;
import com.moyang.mote.edit.webview.IWebViewInterface;
import com.moyang.mote.text.OnEditorTextClick;
import com.moyang.mote.text.TextEditorViewModel;
import com.moyang.mote.utils.MoUtils;

/**
 * @Description: menu选项弹出底部面板
 * @author: moyang
 * @date: 2022/8/28 22:59
 */
public class MoEditorMenuPanel extends FrameLayout implements OnEditorTextClick {

    private static final String TAG = "MoEditorMenuPanel";
    private final Context mContext;
    private final LayoutInflater layoutInflater;
    private final TextEditorViewModel textEditorViewModel;

    private int mCurrentOpenIndex;

    private EditorPanelFontBinding mFontDataBinding;

    private IWebViewInterface webViewBridge;

    public MoEditorMenuPanel(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        layoutInflater = currentActivity.getLayoutInflater();
        textEditorViewModel = new TextEditorViewModel();
    }

    public void setWebViewBridge(IWebViewInterface webViewInterface) {
        webViewBridge = webViewInterface;
    }

    /**
     * 打开或关闭面板
     */
    public void openOrClose(int index) {
        Log.i(TAG, "openOrClose index = " + index);
        switch (index) {
            case Constants.NoteEditMenuIndex.FONT:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_font, this);
                if (mFontDataBinding == null) {
                    mFontDataBinding = DataBindingUtil.inflate(layoutInflater, R.layout.editor_panel_font,this, true);
                    mFontDataBinding.setViewModel(textEditorViewModel);
                    mFontDataBinding.setClick(this);
                }
                break;
            case Constants.NoteEditMenuIndex.PARAGRAPH:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_paragraph, this);
                break;
            case Constants.NoteEditMenuIndex.IMAGE:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_image, this);
                break;
            case Constants.NoteEditMenuIndex.MORE:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_more, this);
                break;
            default:
                setVisibility(GONE);
                MoUtils.showSoftInput();
                mCurrentOpenIndex = index;
                break;
        }
    }

    private void setCurrentIndex(int index) {
        int visibility = getVisibility();
        if (mCurrentOpenIndex == index && visibility == VISIBLE) {
            setVisibility(GONE);
            mCurrentOpenIndex = Constants.NoteEditMenuIndex.DEFAULT;
            MoUtils.showSoftInput();
        } else {
            MoUtils.hideSoftInput();
            setVisibility(VISIBLE);
            mCurrentOpenIndex = index;
        }
    }

    @Override
    public void clickTextBold() {
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.textBold();
    }

    @Override
    public void clickTextItalic() {
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.textItalic();
    }

    @Override
    public void clickTextUnderline() {
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.textUnderline();
    }

    @Override
    public void clickTextStrikethrough() {
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.textUnderline();
    }
}
