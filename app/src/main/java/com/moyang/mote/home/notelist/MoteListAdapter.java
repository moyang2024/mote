package com.moyang.mote.home.notelist;

import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_HEAD;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_INVALID;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_NOTE;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_STORE;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_TITLE;

import android.annotation.SuppressLint;
import android.graphics.BitmapFactory;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

import com.moyang.mote.MoteApplication;
import com.moyang.mote.R;
import com.moyang.mote.commons.CommonAdapter;
import com.moyang.mote.commons.CommonViewHolder;
import com.moyang.mote.databinding.MoNoteListItemBinding;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.home.notelist.select.MultiSelectInterface;
import com.moyang.mote.home.notelist.select.SelectViewHelper;
import com.moyang.mote.utils.DensityUtils;
import com.moyang.mote.utils.ScreenUtils;
import com.moyang.mote.utils.ThumbnailUtils;
import com.moyang.moui.widgets.MoImageView;
import com.moyang.moui.widgets.SwipeInterface;
import com.moyang.moui.widgets.SwipeItemLayout;

import org.apache.commons.collections4.CollectionUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description: 笔记列表适配器
 * @author: moyang
 * @date: 2023/3/12 22:21
 */
public class MoteListAdapter<N extends NoteBean> extends CommonAdapter<NoteListItem> implements
        SwipeInterface, MoItemTouchCallBack.OnItemTouchListener, MultiSelectInterface {

    private static final String TAG = "MoteListAdapter";
    private int mLastSelectedPos;

    private SwipeItemLayout mSwipedItem;

    private boolean mIsCheckState;

    private HashSet<NoteListItem> mSelectedSet;

    private SelectListener mSelectListener;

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
        if (getItemViewType(position) == ITEM_TYPE_NOTE && commonViewHolder instanceof MoteListViewHolder) {
            makeNoteItemView((NoteItemView) commonViewHolder.getBindItemView(), position);
        }
        if (getItemViewType(position) != ITEM_TYPE_NOTE) {
            makeOtherItemView(commonViewHolder.itemView, position);
        }
        if (CollectionUtils.isNotEmpty(mList)) {
            RecyclerView.LayoutParams lp = (RecyclerView.LayoutParams) commonViewHolder.itemView.getLayoutParams();
            lp.bottomMargin = position == getItemCount() - 1 ? DensityUtils.dip2px(80) : 0;
            commonViewHolder.itemView.setLayoutParams(lp);
        }
    }

    private void makeOtherItemView(View itemView, int position) {
        if (itemView == null) {
            return;
        }
        final View cancelBtn = itemView.findViewById(R.id.cancel_store);
        final View goBtn = itemView.findViewById(R.id.go_store);
        SelectViewHelper.setEnableOnLayout(itemView, !isCheckState());
        SelectViewHelper.setEnableOnClickView(goBtn, !isCheckState());
        SelectViewHelper.setEnableOnClickView(cancelBtn, !isCheckState());
    }

    private void makeNoteItemView(NoteItemView noteItemView, int position) {
        if (noteItemView == null) {
            return;
        }
        SwipeItemLayout swipeLayout = noteItemView.getSwipeItemLayout();
        if (swipeLayout != null) {
            swipeLayout.setEnableSwipe(getItemViewType(position) == ITEM_TYPE_NOTE && !isCheckState());
            swipeLayout.setSwipeListener(this);
        }
        final NoteListItem listItem = mList.get(position);
        ImageView topMenu = noteItemView.getMenuTop();
        String desTop = MoteApplication.getContext().getString(listItem.isTop() ? R.string.cancel_mark_top : R.string.mark_top);
        topMenu.setContentDescription(desTop);
        topMenu.setImageResource(listItem.isTop() ? R.drawable.ic_moui_not_top : R.drawable.ic_moui_top);
        LinearLayout contentItem = noteItemView.getNoteItem();
        boolean isPad = ScreenUtils.isPad(contentItem.getContext());
        // 手机形态不支持选中item
        if (isPad) {
            contentItem.setSelected(mLastSelectedPos == position);
        }

        final View checkBoxBlock = noteItemView.getCheckBoxBlock();
        checkBoxBlock.setVisibility(mIsCheckState ? View.VISIBLE : View.GONE);
        CheckBox checkBox = noteItemView.getCheckBox();
        checkBox.setVisibility(mIsCheckState ? View.VISIBLE : View.GONE);
        checkBox.setChecked(mSelectedSet != null && mSelectedSet.contains(listItem));
        MoImageView moImageView = noteItemView.getMoImageView();
        showImageThumbnail(moImageView, listItem);

    }

    private void showImageThumbnail(MoImageView moImageView, NoteListItem noteListItem) {
        if (noteListItem == null || moImageView == null) {
            return;
        }
        File noteThumbnailFile = ThumbnailUtils.getNoteThumbnailFile(noteListItem.uuid);
        if (noteThumbnailFile == null || !noteThumbnailFile.exists()) {
            moImageView.setVisibility(View.GONE);
        } else {
            try {
                FileInputStream fileInputStream = new FileInputStream(noteThumbnailFile);
                moImageView.setImageBitmap(BitmapFactory.decodeStream(fileInputStream));
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @NonNull
    @Override
    public CommonViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        Log.i(TAG, "onCreateViewHolder");
        switch (viewType) {
            case ITEM_TYPE_NOTE:
                MoNoteListItemBinding dataBinding = DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()),
                        R.layout.mo_note_list_item, viewGroup, false);
                return new MoteListViewHolder(dataBinding);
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

    public void setSelectListener(SelectListener selectListener) {
        this.mSelectListener = selectListener;
    }

    @Override
    public void toggleSelect(NoteListItem itemData, int position) {
        if (!isCheckState()) {
            return;
        }
        // 选中集合
        if (mSelectedSet != null && !mSelectedSet.contains(itemData)) {
            mSelectedSet.add(itemData);
        } else if (mSelectedSet != null){
            mSelectedSet.remove(itemData);
        }
        onSelectSetChange();
        notifyItemChanged(position);
    }

    @Override
    public boolean toCheckState(NoteListItem itemData) {
        Log.i(TAG, "toCheckState " + mIsCheckState);
        if (isCheckState()) {
            return false;
        }
        this.mIsCheckState = true;
        mSelectedSet = new HashSet<>();
        mSelectedSet.add(itemData);
        notifyNoteDataSetChanged();
        return true;
    }

    @Override
    public void quitCheckState() {
        Log.i(TAG, "toCheckState " + mIsCheckState);
        if (!isCheckState()) {
            return;
        }
        this.mIsCheckState = false;
        mSelectedSet = null;
        notifyNoteDataSetChanged();
    }

    @Override
    public void selectAllOrNone(Boolean isSelectAll) {
        Log.i(TAG, "selectAllOrNone " + isSelectAll);
        if (!isCheckState()) {
            return;
        }
        if (isSelectAll && isSelectAll()) {
            return;
        }
        if (!isSelectAll && CollectionUtils.isEmpty(mSelectedSet)) {
            return;
        }
        final List<NoteListItem> normalNoteList = getNormalNoteList();
        if (CollectionUtils.isEmpty(normalNoteList)) {
            return;
        }
        if (!isSelectAll) {
            mSelectedSet.clear();
        } else {
            for (NoteListItem itemData : normalNoteList) {
                // 选中集合
                if (mSelectedSet != null) {
                    mSelectedSet.add(itemData);
                }
            }
        }
        notifyNoteDataSetChanged();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void notifyNoteDataSetChanged() {
        onSelectSetChange();
        notifyDataSetChanged();
    }

    private void onSelectSetChange() {
        Log.i(TAG,"onSelectSetChange");
        if (mSelectListener != null) {
            mSelectListener.onSelectedChange(mSelectedSet, isSelectAll());
        }
    }

    private boolean isSelectAll() {
        if (mSelectedSet == null || mSelectedSet.size() == 0) {
            return false;
        }
        int noteListSize = mList == null ? 0 : mList.stream().filter(NoteListItem::isNormalType).collect(Collectors.toSet()).size();
        return noteListSize == mSelectedSet.size();
    }

    private List<NoteListItem> getNormalNoteList() {
        if (mList == null) {
            return null;
        }
        return mList.stream().filter(NoteListItem::isNormalType).collect(Collectors.toList());
    }

    @Override
    public boolean isCheckState() {
        return mIsCheckState;
    }

    @Override
    public void swipeToOpen(SwipeItemLayout swipeItemLayout, boolean isLeft) {
        Log.i(TAG, "swipeToOpen " + isLeft);
        if (mSwipedItem != null) {
            mSwipedItem.smoothCloseMenu();
        }
        mSwipedItem = swipeItemLayout;
    }

    @Override
    public void swipeToClose(SwipeItemLayout swipeItemLayout) {
        if (mSwipedItem == swipeItemLayout) {
            mSwipedItem = null;
        }
    }

    @Override
    public boolean hasSwipedItem() {
        return mSwipedItem != null;
    }

    @Override
    public void closeSwipedItem() {
        if (mSwipedItem != null) {
            mSwipedItem.smoothCloseMenu();
        }
    }

    public void onSelectedPosChange(int selectedPos) {
        // 原来的去掉selected
        this.notifyItemChanged(mLastSelectedPos);
        this.notifyItemChanged(selectedPos);
        this.mLastSelectedPos = selectedPos;
    }

    @Override
    public void onMove(int fromPosition, int toPosition) {
        if (fromPosition < toPosition) {
            for (int i = fromPosition; i < toPosition; i++) {
                Collections.swap(mList, i, i + 1);
            }
        } else {
            for (int i = fromPosition; i > toPosition; i--) {
                Collections.swap(mList, i, i - 1);
            }
        }
        notifyItemMoved(fromPosition, toPosition);
    }

    public int isChecked(int position) {
        if (!isCheckState() || getItemViewType(position) != ITEM_TYPE_NOTE) {
            return 0;
        }
        if (CollectionUtils.isEmpty(mList) || mSelectedSet == null) {
            return 0;
        }
        final NoteListItem itemData = mList.get(position);
        return mSelectedSet.contains(itemData) ? 1 : -1;
    }

    public void toggleCheckByPosition(int itemPosition, boolean toCheck) {
        if (!isCheckState() || getItemViewType(itemPosition) != ITEM_TYPE_NOTE) {
            return;
        }
        final NoteListItem itemData = mList.get(itemPosition);

        // 选中集合
        if (mSelectedSet != null && !mSelectedSet.contains(itemData) && toCheck) {
            mSelectedSet.add(itemData);
        } else if (mSelectedSet != null && !toCheck){
            mSelectedSet.remove(itemData);
        }
        onSelectSetChange();
        notifyItemChanged(itemPosition);
    }

    public static class MoteListViewHolder extends CommonViewHolder{
        public final NoteItemView noteItemView;
        public MoteListViewHolder(@NonNull MoNoteListItemBinding binding) {
            super(binding);
            noteItemView = new NoteItemView() {
                @Override
                public View getRoot() {
                    return binding.getRoot();
                }

                @Override
                public SwipeItemLayout getSwipeItemLayout() {
                    return binding.noteItemContainer;
                }

                @Override
                public LinearLayout getNoteItem() {
                    return binding.noteItem;
                }

                @Override
                public MoImageView getMoImageView() {
                    return binding.noteThumbnail;
                }

                @Override
                public CheckBox getCheckBox() {
                    return binding.noteCheck;
                }

                @Override
                public ImageView getMenuTop() {
                    return binding.topNoteItem;
                }

                @Override
                public View getCheckBoxBlock() {
                    return binding.noteCheckBlock;
                }
            };
        }

        @Override
        public BaseItemView getBindItemView() {
            return noteItemView;
        }
    }

    public interface NoteItemView extends CommonViewHolder.BaseItemView{
        View getRoot();
        SwipeItemLayout getSwipeItemLayout();
        LinearLayout getNoteItem();
        MoImageView getMoImageView();
        CheckBox getCheckBox();
        ImageView getMenuTop();
        default View getCheckBoxBlock(){ return null;}
    }

    public interface SelectListener {
        /**
         * 选中的数据发生变化
         * @param selectedSet 选中信息
         */
        void onSelectedChange(HashSet<NoteListItem> selectedSet, boolean isSelectAll);
    }
}
