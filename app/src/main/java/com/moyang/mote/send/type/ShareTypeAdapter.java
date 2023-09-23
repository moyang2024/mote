package com.moyang.mote.send.type;

import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_DOC;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_HTML;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_PDF;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_TXT;

import android.annotation.SuppressLint;
import android.content.Context;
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

import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 分享类型
 * @author: moyang
 * @date: 2023/9/17 1:20
 */
public class ShareTypeAdapter extends RecyclerView.Adapter<ShareTypeAdapter.SpinnerViewHolder> {
    private final Context mContext;

    private final List<MoTextImageData> mList = new ArrayList<>();

    private int mSelectedPos = 0;

    private final MoActionListener<MoTextImageData> mListener;

    public ShareTypeAdapter(Context context, MoActionListener<MoTextImageData> moActionListener) {
        mContext = context;
        mList.add(new MoTextImageData(TYPE_TXT, R.string.txt, R.drawable.ic_txt_type));
        mList.add(new MoTextImageData(TYPE_HTML, R.string.html, R.drawable.ic_html_type));
        mList.add(new MoTextImageData(TYPE_DOC, R.string.word, R.drawable.ic_word_type));
        mList.add(new MoTextImageData(TYPE_PDF, R.string.pdf, R.drawable.ic_pdf_type));
        this.mListener = moActionListener;
    }

    @NonNull
    @Override
    public SpinnerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View convertView = LayoutInflater.from(mContext).inflate(R.layout.spinner_item_share_type, parent, false);
        return new SpinnerViewHolder(convertView);
    }

    @Override
    public void onBindViewHolder(@NonNull SpinnerViewHolder holder, @SuppressLint("RecyclerView") int position) {
        if (position == 0) {
            holder.itemView.setBackgroundResource(R.drawable.popup_item_selector_top);
        } else if (position == getItemCount() - 1) {
            holder.itemView.setBackgroundResource(R.drawable.popup_item_selector_bottom);
        } else {
            holder.itemView.setBackgroundResource(R.drawable.popup_item_selector);
        }
        holder.textView.setText(mList.get(position).getTitle());
        holder.imageView.setImageResource(mList.get(position).getImgResId());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mListener != null) {
                    mListener.moClick(mList.get(position));
                }
            }
        });
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return MoDataUtils.getListSize(mList);
    }

    public MoTextImageData getSelectedItemData() {
        if (CollectionUtils.isEmpty(mList)) {
            return null;
        }
        return mList.get(mSelectedPos);
    }

    public static final class SpinnerViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;

        public SpinnerViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.share_type_des);
            imageView = itemView.findViewById(R.id.share_type_icon);
        }
    }
}
