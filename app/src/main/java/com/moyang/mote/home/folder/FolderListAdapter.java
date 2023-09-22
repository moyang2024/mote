package com.moyang.mote.home.folder;

import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.moyang.mote.commons.CommonAdapter;
import com.moyang.mote.commons.CommonViewHolder;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.FolderItem;
import com.moyang.mote.home.notelist.MoItemTouchCallBack;
import com.moyang.mote.utils.MoDataUtils;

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
        return super.onCreateViewHolder(viewGroup, viewType);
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
}
