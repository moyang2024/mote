package com.moyang.mote.home.notelist.select;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.moyang.mote.R;
import com.moyang.mote.databinding.MoListBottomMenuBinding;
import com.moyang.mote.db.modao.bean.NoteListItem;

import org.apache.commons.collections4.CollectionUtils;

import java.util.HashSet;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/7 22:45
 */
public class MoBottomMenuBar extends LinearLayout {

    private MoListBottomMenuBinding mBinding;

    private HashSet<NoteListItem> mSelectedSet;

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
        Log.i("moyang99","onFinishInflate");
        mBinding = DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.mo_list_bottom_menu, this, true);
        super.onFinishInflate();
    }

    @Override
    protected void onAttachedToWindow() {
        Log.i("moyang99","onAttachedToWindow");
        super.onAttachedToWindow();
    }

    @Override
    protected void onDetachedFromWindow() {
        Log.i("moyang99","onDetachedFromWindow");
        super.onDetachedFromWindow();
    }

    public void onSelectDataSetChange(HashSet<NoteListItem> selectedSet, boolean isSelectAll) {
        this.mSelectedSet = selectedSet;
        mBinding.listMenuDelete.setEnabled(!CollectionUtils.isEmpty(this.mSelectedSet));
    }
}
