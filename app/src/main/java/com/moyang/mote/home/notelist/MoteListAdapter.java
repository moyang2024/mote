package com.moyang.mote.home.notelist;

import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_HEAD;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_INVALID;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_NOTE;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_STORE;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_TITLE;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.moyang.mote.R;
import com.moyang.mote.commons.CommonAdapter;
import com.moyang.mote.commons.CommonViewHolder;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.ui.SwipeItemLayout;
import com.moyang.mote.utils.ScreenUtils;

import java.util.List;

/**
 * @Description: 笔记列表适配器
 * @author: moyang
 * @date: 2023/3/12 22:21
 */
public class MoteListAdapter<N extends NoteBean> extends CommonAdapter<NoteListItem> implements SwipeListener{

    private int mLastSelectedPos;

    MoteListSwipeHelper mMoteListSwipeHelper = new MoteListSwipeHelper();

    public MoteListAdapter(int defaultLayout, int brId) {
        super(defaultLayout, brId);
    }

    public MoteListAdapter(List<NoteListItem> list, int defaultLayout, int brId) {
        super(list, defaultLayout, brId);
    }

    @Override
    public List<NoteListItem> getDataList() {
        return super.getDataList();
    }

    @Override
    public int getItemViewType(int position) {
        if (mList == null || mList.isEmpty() || mList.get(position) == null) {
            return ITEM_TYPE_INVALID;
        }
        return mList.get(position).getItemType();
    }


    @Override
    public void onBindViewHolder(@NonNull CommonViewHolder commonViewHolder, int position) {
        super.onBindViewHolder(commonViewHolder, position);
        if (mList == null || mList.isEmpty() || mList.get(position) == null) {
            return;
        }
        SwipeItemLayout swipeLayout = commonViewHolder.itemView.findViewById(R.id.note_item_container);
        LinearLayout contentItem = commonViewHolder.itemView.findViewById(R.id.note_item);
        boolean isPad = ScreenUtils.isPad(contentItem.getContext());
        // 手机形态不支持选中item
        if (isPad) {
            contentItem.setSelected(mLastSelectedPos == position);
        }
        if (swipeLayout != null) {
            mMoteListSwipeHelper.bindSwipeLayout(mList.get(position).uuid, swipeLayout);
            swipeLayout.setSwipeListener(this);
        }
    }

    @NonNull
    @Override
    public CommonViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        switch (viewType) {
            case ITEM_TYPE_NOTE:
                ViewDataBinding dataBinding = DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()),
                        R.layout.mo_note_list_item, viewGroup, false);
                return new CommonViewHolder(dataBinding);
            case ITEM_TYPE_TITLE:
                break;
            case ITEM_TYPE_HEAD:
                break;
            case ITEM_TYPE_STORE:
                ViewDataBinding dataBindingStore = DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()),
                        R.layout.mo_note_store_item, viewGroup, false);
                return new CommonViewHolder(dataBindingStore);
            default:
                break;
        }
        return null;
    }

    /**
     * 添加监听回调
     *
     * @param root 根布局
     * @param itemData item
     * @param position 索引
     */
    @Override
    public void addListener(View root, NoteListItem itemData, int position) {
        super.addListener(root, itemData, position);
    }

    @Override
    public void swipeToOpen(SwipeItemLayout swipeItemLayout) {
        mMoteListSwipeHelper.onItemSwiped(swipeItemLayout);
    }

    @Override
    public void swipeToClose(SwipeItemLayout swipeItemLayout) {
        mMoteListSwipeHelper.onSwipedItemClosed(swipeItemLayout);
    }

    public boolean hasSwipedItem() {
        return mMoteListSwipeHelper.hasSwipedItem();
    }

    public void closeSwipedItem() {
        mMoteListSwipeHelper.closeSwipedItem();
    }

    public void onSelectedPosChange(int selectedPos) {
        // 原来的去掉selected
        this.notifyItemChanged(mLastSelectedPos);
        this.notifyItemChanged(selectedPos);
        this.mLastSelectedPos = selectedPos;
    }
}
