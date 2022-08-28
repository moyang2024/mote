package com.moyang.mote.ui;

import android.content.Context;
import android.util.AttributeSet;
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
        switch (index) {
            case Constants.NoteEditMenuIndex.FONT:
                inflate(mContext, R.layout.editor_panel_font, this);
                setCurrentIndex(index);
                break;
            case Constants.NoteEditMenuIndex.PARAGRAPH:
                inflate(mContext, R.layout.editor_panel_paragraph, this);
                setCurrentIndex(index);
                break;
            case Constants.NoteEditMenuIndex.IMAGE:
                inflate(mContext, R.layout.editor_panel_image, this);
                setCurrentIndex(index);
                break;
            case Constants.NoteEditMenuIndex.MORE:
                inflate(mContext, R.layout.editor_panel_more, this);
                setCurrentIndex(index);
                break;
            default:
                setVisibility(GONE);
                mCurrentOpenIndex = index;
                MoUtils.showSoftInput();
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
