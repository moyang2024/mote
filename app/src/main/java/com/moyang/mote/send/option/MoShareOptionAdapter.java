package com.moyang.mote.send.option;

import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_BOTTOM;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_MIDDLE;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_ONE;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_TOP;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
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
import java.util.stream.Collectors;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/17 15:33
 */
public class MoShareOptionAdapter extends RecyclerView.Adapter<MoShareOptionAdapter.OptionViewHolder> {



    private final List<MoGroupItem<MoShareOption>> mGroupList;

    private final List<MoShareOption> mOptionList = new ArrayList<>();

    private MoActionListener<MoShareOption> mListener;

    public MoShareOptionAdapter(@NonNull List<MoGroupItem<MoShareOption>> itemList) {
        this.mGroupList = itemList;
        mOptionList.clear();
        mGroupList.forEach(groupItem -> mOptionList.addAll(groupItem.getSubItemList().stream().distinct().collect(Collectors.toList())));
    }

    public void setMoActionListener(MoActionListener<MoShareOption> moActionListener) {
        this.mListener = moActionListener;
    }

    @NonNull
    @Override
    public MoShareOptionAdapter.OptionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        final View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.share_option_list_item, parent, false);
        return new OptionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MoShareOptionAdapter.OptionViewHolder holder, int position) {
        if (CollectionUtils.isEmpty(mOptionList)) {
            return;
        }
        final View itemView = holder.itemView;
        final MoShareOption shareOption = mOptionList.get(position);
        itemView.setOnClickListener(v -> {
            if (this.mListener != null && shareOption != null) {
                this.mListener.moClick(shareOption);
            }
        });
        buildGroup(itemView, shareOption);
        holder.setOption(shareOption);
    }

    private void buildGroup(View itemView, MoShareOption shareOption) {
        final int[] groupXY = getGroupXY(shareOption);
        final int groupType = groupXY[1];
        itemView.setTag(groupType);
        switch (groupType) {
            case GROUP_TYPE_TOP:
                final RecyclerView.LayoutParams params1 = (RecyclerView.LayoutParams) itemView.getLayoutParams();
                params1.topMargin = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_6);
                itemView.setLayoutParams(params1);
                itemView.setBackgroundResource(R.drawable.item_card_selector_top);
                break;
            case GROUP_TYPE_MIDDLE:
                itemView.setBackgroundResource(R.drawable.item_card_selector_middle);
                break;
            case GROUP_TYPE_BOTTOM:
                final RecyclerView.LayoutParams params2 = (RecyclerView.LayoutParams) itemView.getLayoutParams();
                params2.bottomMargin = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_6);
                itemView.setLayoutParams(params2);
                itemView.setBackgroundResource(R.drawable.item_card_selector_bottom);
                break;
            default:
                final RecyclerView.LayoutParams params = (RecyclerView.LayoutParams) itemView.getLayoutParams();
                params.bottomMargin = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_6);
                params.topMargin = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_6);
                itemView.setLayoutParams(params);
                itemView.setBackgroundResource(R.drawable.item_card_selector_one);
                break;

        }
    }

    private int[] getGroupXY(MoShareOption shareOption) {
        int [] array = new int[2];
        for (MoGroupItem<MoShareOption> groupItem : mGroupList) {
            final List<MoShareOption> subItemList = groupItem.getSubItemList();
            if (subItemList == null || !subItemList.contains(shareOption)) {
                continue;
            }
            array[0] = groupItem.getGroupId();
            final int size = subItemList.size();
            if (size <= 1) {
                array[1] = GROUP_TYPE_ONE;
                break;
            }
            final int index = subItemList.indexOf(shareOption);
            if (index == 0) {
                array[1] = GROUP_TYPE_TOP;
                break;
            }
            if (index == size -1) {
                array[1] = GROUP_TYPE_BOTTOM;
                break;
            }
            array[1] = GROUP_TYPE_MIDDLE;
        }
        return array;
    }

    @Override
    public int getItemCount() {
        return MoDataUtils.getListSize(mOptionList);
    }

    @Override
    public int getItemViewType(int position) {
        return mOptionList.get(position).getOptId();
    }


    public static class OptionViewHolder extends RecyclerView.ViewHolder {
        private final TextView optionNameTv;
        private final ImageView optionIconIv;
        public OptionViewHolder(@NonNull View itemView) {
            super(itemView);
            optionNameTv = itemView.findViewById(R.id.option_name);
            optionIconIv = itemView.findViewById(R.id.opt_icon);
        }
        public void setOption(@NonNull MoShareOption shareOption) {
            if (optionNameTv != null) {
                optionNameTv.setText(shareOption.getOptName());
            }
            if (optionIconIv != null && shareOption.getOptIcon() != null) {
                optionIconIv.setBackground(shareOption.getOptIcon());
            }
        }
    }

    public static class GroupItemDecoration extends RecyclerView.ItemDecoration {

        public static final int HORIZONTAL = 0;
        public static final int VERTICAL = 1;
        private static final String TAG = "DividerItem";
        private static final int[] ATTRS = new int[]{16843284};
        private Drawable mDivider;
        private int mOrientation;
        private final Rect mBounds = new Rect();

        public GroupItemDecoration(Context context, int orientation) {
            //获取的是主题中的@android:attr/listDivider属性
            TypedArray a = context.obtainStyledAttributes(ATTRS);
            this.mDivider = a.getDrawable(0);
            if (this.mDivider == null) {
                Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
            }
            a.recycle();
            //设置传入的绘制方向
            this.setOrientation(orientation);
        }

        public void setOrientation(int orientation) {
            if (orientation != 0 && orientation != 1) {
                throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
            } else {
                this.mOrientation = orientation;
            }
        }

        public void setDrawable(@NonNull Drawable drawable) {
            if (drawable == null) {
                throw new IllegalArgumentException("Drawable cannot be null.");
            } else {
                this.mDivider = drawable;
            }
        }

        @Override
        public void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
            if (parent.getLayoutManager() != null && this.mDivider != null) {
                //根据传入的方向进行区分绘制
                if (this.mOrientation == VERTICAL) {
                    this.drawVertical(c, parent);
                } else {
                    this.drawHorizontal(c, parent);
                }
            }
        }

        private void drawVertical(Canvas canvas, RecyclerView parent) {
            canvas.save();
            int left;
            int right;
            if (parent.getClipToPadding()) {
                left = parent.getPaddingLeft();
                right = parent.getWidth() - parent.getPaddingRight();
                canvas.clipRect(left, parent.getPaddingTop(), right, parent.getHeight() - parent.getPaddingBottom());
            } else {
                left = 0;
                right = parent.getWidth();
            }
            int childCount = parent.getChildCount();
            for(int i = 0; i < childCount; ++i) {
                View child = parent.getChildAt(i);
                // 自定义写法，去掉不需要画横线的情况
                boolean needDivider = isNeedDivider(child);
                if (!needDivider) {
                    continue;
                }
                parent.getDecoratedBoundsWithMargins(child, this.mBounds);
                int bottom = this.mBounds.bottom + Math.round(child.getTranslationY());
                int top = bottom - this.mDivider.getIntrinsicHeight();
                //绘制操作，由于是使用的Drawable所以可以使用shape，也可以使用图片
                this.mDivider.setBounds(left, top, right, bottom);
                this.mDivider.draw(canvas);
            }
            canvas.restore();
        }

        private void drawHorizontal(Canvas canvas, RecyclerView parent) {
            canvas.save();
            int top;
            int bottom;
            if (parent.getClipToPadding()) {
                top = parent.getPaddingTop();
                bottom = parent.getHeight() - parent.getPaddingBottom();
                canvas.clipRect(parent.getPaddingLeft(), top, parent.getWidth() - parent.getPaddingRight(), bottom);
            } else {
                top = 0;
                bottom = parent.getHeight();
            }
            int childCount = parent.getChildCount();
            for(int i = 0; i < childCount; ++i) {
                View child = parent.getChildAt(i);
                parent.getLayoutManager().getDecoratedBoundsWithMargins(child, this.mBounds);
                int right = this.mBounds.right + Math.round(child.getTranslationX());
                int left = right - this.mDivider.getIntrinsicWidth();
                this.mDivider.setBounds(left, top, right, bottom);
                this.mDivider.draw(canvas);
            }
            canvas.restore();
        }

        @Override
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            if (this.mDivider == null) {
                outRect.set(0, 0, 0, 0);
            } else {
                if (this.mOrientation == VERTICAL) {
                    outRect.set(-8, 0, -8, this.mDivider.getIntrinsicHeight());
                } else {
                    outRect.set(0, 0, this.mDivider.getIntrinsicWidth(), 0);
                }
            }
        }

        private static boolean isNeedDivider(View view) {
            final Object tag = view.getTag();
            boolean needDivider = false;
            if (tag instanceof Integer) {
                final int groupType = (Integer) tag;
                needDivider =  (groupType != GROUP_TYPE_BOTTOM) && (groupType != GROUP_TYPE_ONE);
            }
            return needDivider;
        }
    }
}
