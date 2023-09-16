package com.moyang.mote.send;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.moyang.mote.R;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 分享类型
 * @author: moyang
 * @date: 2023/9/17 1:20
 */
public class ShareTypeAdapter extends BaseAdapter {
    private final Context mContext;

    private final List<MoTextImageData> mList = new ArrayList<>();

    public ShareTypeAdapter(Context context) {
        mContext = context;
        mList.add(new MoTextImageData(R.string.html, R.drawable.ic_html_type));
        mList.add(new MoTextImageData(R.string.word, R.drawable.ic_word_type));
        mList.add(new MoTextImageData(R.string.pdf, R.drawable.ic_pdf_type));
    }

    @Override
    public int getCount() {
        return mList.size();
    }

    @Override
    public Object getItem(int position) {
        return mList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("ViewHolder")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (mContext == null) {
            return null;
        }
        ViewHolder viewHolder;
        if (convertView == null) {
            viewHolder = new ViewHolder();
            convertView = LayoutInflater.from(mContext).inflate(R.layout.spinner_item_share_type, null);
            viewHolder.textView = convertView.findViewById(R.id.share_type_des);
            viewHolder.imageView = convertView.findViewById(R.id.share_type_icon);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.textView.setText(mList.get(position).getTitle());
        viewHolder.imageView.setImageResource(mList.get(position).getImgResId());
        return convertView;
    }

    private static final class ViewHolder {
        ImageView imageView;
        TextView textView;
    }
}
