package com.moyang.mote.home.folder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.moyang.mote.R;
import com.moyang.mote.commons.CommonAdapter;
import com.moyang.mote.commons.CommonViewHolder;
import com.moyang.mote.databinding.FolderListItemBinding;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.FolderItem;
import com.moyang.mote.home.notelist.MoItemTouchCallBack;
import com.moyang.mote.utils.MoDataUtils;
import com.moyang.moui.widgets.SwipeItemLayout;

import java.util.List;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/23 0:11
 */
public class FolderListAdapter<N extends FolderBean> extends CommonAdapter<FolderItem> implements MoItemTouchCallBack.OnItemTouchListener {
    public FolderListAdapter(int defaultLayout, int brId) {
        super(defaultLayout, brId);
    }

    public FolderListAdapter(List<FolderItem> list, int defaultLayout, int brId) {
        super(list, defaultLayout, brId);
    }

    @Override
    public List<FolderItem> getDataList() {
        return super.getDataList();
    }

    @Override
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    @NonNull
    @Override
    public CommonViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        FolderListItemBinding dataBinding = DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()),
                R.layout.folder_list_item, viewGroup, false);
        return new MoFolderViewHolder(dataBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull CommonViewHolder commonViewHolder, int position) {
        super.onBindViewHolder(commonViewHolder, position);
    }

    @Override
    public int getItemCount() {
        return MoDataUtils.getListSize(mList);
    }

    @Override
    public void onMove(int fromPosition, int toPosition) {

    }

    public static class MoFolderViewHolder extends CommonViewHolder{
        public final FolderItemView folderItemView;
        public MoFolderViewHolder(@NonNull FolderListItemBinding binding) {
            super(binding);
            folderItemView = new FolderItemView() {
                @Override
                public View getRoot() {
                    return binding.getRoot();
                }

                @Override
                public SwipeItemLayout getSwipeItemLayout() {
                    return binding.folderItemContainer;
                }

                @Override
                public LinearLayout getFolderItem() {
                    return binding.folderItem;
                }
            };
        }

        @Override
        public BaseItemView getBindItemView() {
            return null;
        }
    }

    public interface FolderItemView extends CommonViewHolder.BaseItemView{
        View getRoot();
        SwipeItemLayout getSwipeItemLayout();
        LinearLayout getFolderItem();
    }
}
