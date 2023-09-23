package com.moyang.mote.commons;


import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * 通用的Adapter
 *
 * @author devel
 */
public abstract class CommonAdapter<T> extends RecyclerView.Adapter<CommonViewHolder> {


    protected List<T> mList;
    /**
     * 布局id
     */
    private final int defaultLayout;
    /**
     * variable key(name)
     */
    private int brId;


    /**
     * 构造器
     * @param defaultLayout 布局ID
     * @param brId variable key(name)
     */
    public CommonAdapter(int defaultLayout, int brId) {
        this.defaultLayout = defaultLayout;
        this.brId = brId;
    }

    /**
     * 构造器
     * @param list 数据
     * @param defaultLayout 布局ID
     * @param brId variable key(name)
     */
    public CommonAdapter(List<T> list, int defaultLayout, int brId) {
        this.mList = list;
        this.defaultLayout = defaultLayout;
        this.brId = brId;
    }

    /**
     * 获取全部数据
     * @return list
     */
    public List<T> getDataList() {
        return mList;
    }

    /**
     * 添加监听回调
     *
     * @param root 根布局
     * @param itemData item
     * @param position 索引
     */
    public void addListener(View root, T itemData, int position) {
    }

    /**
     * 改变数据
     *
     * @param newItemData 新数据
     */
    @SuppressLint("NotifyDataSetChanged")
    public void onItemDataChanged(List<T> newItemData) {
        this.mList = newItemData;
        notifyDataSetChanged();
    }

    /**
     * 改变部分数据
     *
     * @param newItemData 新数据
     * @param positionStart 索引值起始
     * @param itemCount 数量
     */
    public void onItemRangeChanged(List<T> newItemData, int positionStart, int itemCount) {
        this.mList = newItemData;
        notifyItemRangeChanged(positionStart, itemCount);
    }

    /**
     * 插入数据
     *
     * @param newItemData 新数据
     * @param positionStart 索引值起始
     * @param itemCount 数量
     */
    protected void onItemRangeInserted(List<T> newItemData, int positionStart, int itemCount) {
        this.mList = newItemData;
        notifyItemRangeInserted(positionStart, itemCount);
    }

    /**
     * 移除某个数据
     *
     * @param newItemData 新数据
     * @param positionStart 索引值起始
     * @param itemCount 数量
     */
    protected void onItemRangeRemoved(List<T> newItemData, int positionStart, int itemCount) {
        this.mList = newItemData;
        notifyItemRangeRemoved(positionStart, itemCount);
    }

    public int getItemLayout(T itemData) {
        return defaultLayout;
    }


    @Override
    public int getItemViewType(int position) {
        return getItemLayout(mList.get(position));
    }


    @NonNull
    @Override
    public CommonViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        ViewDataBinding dataBinding = DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), viewType, viewGroup, false);
        return new CommonViewHolder(dataBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull CommonViewHolder commonViewHolder, int position) {
        //绑定数据
        commonViewHolder.binding.setVariable(brId, mList.get(position));
        addListener(commonViewHolder.binding.getRoot(), mList.get(position), position);
        //防止数据闪烁
        commonViewHolder.binding.executePendingBindings();
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

}
