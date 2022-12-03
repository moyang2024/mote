package com.moyang.mote.ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import com.moyang.commons.constant.Constants;
import com.moyang.mote.R;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.databinding.EditorPanelFontBinding;
import com.moyang.mote.edit.text.TextStyle;
import com.moyang.mote.edit.webview.IWebViewInterface;
import com.moyang.mote.edit.text.OnEditorTextClick;
import com.moyang.mote.edit.text.TextEditorViewModel;
import com.moyang.mote.utils.MoUtils;
import com.moyang.mote.utils.MsonUtils;

/**
 * @Description: menu选项弹出底部面板
 * @author: moyang
 * @date: 2022/8/28 22:59
 */
public class MoEditorMenuPanel extends FrameLayout implements OnEditorTextClick {

    private static final String TAG = "MoEditorMenuPanel";
    private final Context mContext;
    private final LayoutInflater layoutInflater;
    private TextEditorViewModel mTextEditorViewModel;

    private int mCurrentOpenIndex;

    private EditorPanelFontBinding mFontDataBinding;

    private IWebViewInterface webViewBridge;

    public MoEditorMenuPanel(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        layoutInflater = currentActivity.getLayoutInflater();
    }

    public void init(IWebViewInterface webViewInterface, TextEditorViewModel textEditorViewModel, LifecycleOwner viewLifecycleOwner) {
        webViewBridge = webViewInterface;
        mTextEditorViewModel = textEditorViewModel;
        mTextEditorViewModel.getTextStyleLiveData().observe(viewLifecycleOwner, new Observer<TextStyle>() {
            @Override
            public void onChanged(TextStyle textStyle) {
                Log.i("moyang99", "getTextStyleLiveData onChanged .... " + MsonUtils.getJson(textStyle));
                switch (mCurrentOpenIndex) {
                    case Constants.NoteEditMenuIndex.FONT:
                        updateFontByTextStyle(textStyle);
                        break;
                    case Constants.NoteEditMenuIndex.PARAGRAPH:
                        updateParagraphByTextStyle(textStyle);
                        break;
                    default:
                        break;
                }
            }
        });
    }

    private void updateFontByTextStyle(TextStyle textStyle) {
        if (textStyle == null) {
            return;
        }
        Log.i("moyang99", "updateFontByTextStyle");
        mFontDataBinding.textBold.setSelected(textStyle.isBold());
        mFontDataBinding.textItalic.setSelected(textStyle.isItalic());
        mFontDataBinding.textUnderline.setSelected(textStyle.isUnderline());
        mFontDataBinding.textStrikethrough.setSelected(textStyle.isStrikethrough());
    }

    private void updateParagraphByTextStyle(TextStyle textStyle) {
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
                mFontDataBinding = DataBindingUtil.inflate(layoutInflater, R.layout.editor_panel_font,this, true);
                mFontDataBinding.setViewModel(mTextEditorViewModel);
                mFontDataBinding.setClick(this);
                updateFontByTextStyle(mTextEditorViewModel.getTextStyleLiveData().getValue());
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
        Log.i("moyang99","clickTextBold 1");
        if (webViewBridge == null) {
            return;
        }
        Log.i("moyang99","clickTextBold 2");
//        mTextEditorViewModel.clickBold();
        Log.i("moyang99","clickTextBold 3");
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
