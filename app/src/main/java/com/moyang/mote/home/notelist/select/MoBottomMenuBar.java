package com.moyang.mote.home.notelist.select;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.moyang.mote.R;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/7 22:45
 */
public class MoBottomMenuBar extends LinearLayout {
    public MoBottomMenuBar(Context context) {
        super(context);
    }

    public MoBottomMenuBar(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public MoBottomMenuBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onFinishInflate() {
        DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.mo_list_bottom_menu, this, true);
        super.onFinishInflate();
    }
}
