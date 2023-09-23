package com.moyang.mote.send.app;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.moyang.mote.R;
import com.moyang.mote.send.MoActionListener;
import com.moyang.mote.utils.MoDataUtils;

import org.apache.commons.collections4.CollectionUtils;

import java.util.List;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/17 12:44
 */
public class ShareAppAdapter extends RecyclerView.Adapter<ShareAppAdapter.AppViewHolder> {

    private final List<MoAppInfo> mShareAppList;

    private MoActionListener<MoAppInfo> mListener;

    public ShareAppAdapter(List<MoAppInfo> shareAppList) {
        this.mShareAppList = shareAppList;
    }

    public ShareAppAdapter(List<MoAppInfo> shareAppList, MoActionListener<MoAppInfo> moActionListener) {
        this(shareAppList);
        this.mListener = moActionListener;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void updateDataList(List<MoAppInfo> shareAppList) {
        if (this.mShareAppList == null) {
            return;
        }
        this.mShareAppList.clear();
        this.mShareAppList.addAll(shareAppList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        final View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.share_app_list_item, parent, false);
        return new AppViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        if (CollectionUtils.isEmpty(mShareAppList)) {
            return;
        }
        holder.itemView.setOnClickListener(v -> {
            if (mListener != null) {
                mListener.moClick(mShareAppList.get(position));
            }
        });

        holder.setAppInfo(mShareAppList.get(position));
    }

    @Override
    public int getItemCount() {
        return MoDataUtils.getListSize(mShareAppList);
    }

    public static class AppViewHolder extends RecyclerView.ViewHolder {
        private final ImageView appIconIv;
        private final TextView appLabelTv;
        public AppViewHolder(@NonNull View itemView) {
            super(itemView);
            appIconIv = itemView.findViewById(R.id.app_icon);
            appLabelTv = itemView.findViewById(R.id.app_name);
        }
        public void setAppInfo(@NonNull MoAppInfo appInfo) {
            if (appIconIv != null) {
                appIconIv.setBackground(appInfo.getAppIcon());
            }
            if (appLabelTv != null) {
                appLabelTv.setText(appInfo.getLabel());
            }
        }
    }
}
