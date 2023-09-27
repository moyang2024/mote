package com.moyang.mote.home.notelist.select;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.moyang.commons.rxjava.MoObserver;
import com.moyang.mote.R;
import com.moyang.mote.databinding.MoListBottomMenuBinding;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.home.notelist.MoteListRxManager;
import com.moyang.mote.ui.DialogDataListener;
import com.moyang.mote.ui.MoDialogUseCase;
import com.moyang.mote.utils.MoDataUtils;
import com.moyang.mote.utils.MoUtils;

import org.apache.commons.collections4.CollectionUtils;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/7 22:45
 */
public class MoBottomMenuBar extends LinearLayout {

    private MoListBottomMenuBinding mBinding;

    private HashSet<NoteListItem> mSelectedSet;

    private BottomMenuViewModel mViewModel;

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
        mBinding = DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.mo_list_bottom_menu, this, true);
        mViewModel = new BottomMenuViewModel();
        mBinding.setViewModel(mViewModel);
        super.onFinishInflate();
    }

    public void onSelectDataSetChange(HashSet<NoteListItem> selectedSet, boolean isSelectAll) {
        this.mSelectedSet = selectedSet;
        mBinding.listMenuTop.setEnabled(!CollectionUtils.isEmpty(this.mSelectedSet));
        mBinding.listMenuTop.setSelected(isAllTop(selectedSet));
        mViewModel.onSelectIsTopChange(isAllTop(selectedSet));
        SelectViewHelper.setEnableOnClickView(mBinding.listMenuShare, MoDataUtils.getSetSize(selectedSet) == 1);
        mBinding.listMenuMove.setEnabled(!CollectionUtils.isEmpty(this.mSelectedSet));
        mBinding.listMenuDelete.setEnabled(!CollectionUtils.isEmpty(this.mSelectedSet));
        mViewModel.onSelectAllChange(isSelectAll);
        mBinding.listMenuSelectAll.setSelected(isSelectAll);
    }

    private boolean isAllTop(HashSet<NoteListItem> selectedSet) {
        if (CollectionUtils.isEmpty(selectedSet)) {
            return false;
        }
        for (NoteListItem item : selectedSet) {
            if (item.sortIndex >= 0) {
                return false;
            }
        }
        return true;
    }

    public void initByCheckState(Boolean checkState,@NonNull ListBottomMenuListener bottomMenuListener) {
        mBinding.listMenuTop.setOnClickListener(checkState ? v -> {
            final Set<String> uuids = mSelectedSet.stream().map(item -> item.uuid).collect(Collectors.toSet());
            MoteListRxManager.markTop(uuids, !mViewModel.isAllTop(), new MoObserver<>() {
                @Override
                public void onNext(Object o) {
                    bottomMenuListener.quitSelect();
                }
            });
        } : null);
        mBinding.listMenuShare.setOnClickListener(checkState ? v -> {
            final HashSet<NoteListItem> selectedSet = this.mSelectedSet;
            Iterator<NoteListItem> it = selectedSet.iterator();
            if(it.hasNext()) {
                final NoteListItem item = it.next();
                MoDialogUseCase.showShareDialog(getContext(), item, new DialogDataListener() {
                    @Override
                    public void onOk() {
                        bottomMenuListener.quitSelect();
                    }
                });
            }
        } : null);
        mBinding.listMenuMove.setOnClickListener(checkState ? v -> {

        } : null);
        mBinding.listMenuDelete.setOnClickListener(checkState ? v -> {
            final HashSet<NoteListItem> selectedSet = this.mSelectedSet;
            MoDialogUseCase.showConfirmDialog(getContext(), new DialogDataListener() {
                @Override
                public void onOk() {
                    // 删除数据
                    final Set<String> uuids = mSelectedSet.stream().map(item -> item.uuid).collect(Collectors.toSet());
                    MoteListRxManager.markDelete(uuids, true, new MoObserver<>() {
                        @Override
                        public void onNext(Object o) {
                            bottomMenuListener.quitSelect();
                        }
                    });
                }

                @Override
                public String getDialogTitle() {
                    int size = MoDataUtils.getSetSize(selectedSet);
                    return size != 1 ?
                            MoUtils.getString(R.string.delete_notes_tip, size)
                            : MoUtils.getString(R.string.delete_note_tip);
                }
            });
        } : null);
        mBinding.listMenuSelectAll.setOnClickListener(checkState ? v -> {
            final boolean selectAll = mViewModel.isSelectAll();
            mBinding.listMenuSelectAll.setSelected(!selectAll);
            mViewModel.onSelectAllChange(!selectAll);
            bottomMenuListener.onClickSelectAll(!selectAll);
        } : null);
    }

    public static interface ListBottomMenuListener {
        /**
         * 点击全选/取消全选按钮
         * @param selectAll  是否全选 false取消全选
         */
        void onClickSelectAll(boolean selectAll);

        /**
         * 退出多选
         */
        void quitSelect();
    }

}
