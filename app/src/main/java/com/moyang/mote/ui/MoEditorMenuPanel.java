package com.moyang.mote.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.moyang.commons.constant.Constants;
import com.moyang.mote.R;
import com.moyang.mote.utils.MoUtils;

/**
 * @Description: menu选项弹出底部面板
 * @author: moyang
 * @date: 2022/8/28 22:59
 */
public class MoEditorMenuPanel extends FrameLayout {

    private static final String TAG = "MoEditorMenuPanel";
    private final Context mContext;

    private int mCurrentOpenIndex;

    public MoEditorMenuPanel(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
    }

    /**
     * 打开面板
     */
    public void openOrClose(int index) {
        Log.i(TAG, "openOrClose index = " + index);
        switch (index) {
            case Constants.NoteEditMenuIndex.FONT:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_font, this);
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

}
