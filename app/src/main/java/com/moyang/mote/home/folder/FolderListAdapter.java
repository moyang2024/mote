package com.moyang.mote.home.folder;

import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_BOTTOM;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_MIDDLE;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_ONE;
import static com.moyang.mote.commons.CommonConstants.GroupType.GROUP_TYPE_TOP;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_RECENT_DELETE;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_USER;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_INVALID;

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
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.moyang.mote.R;
import com.moyang.mote.commons.CommonAdapter;
import com.moyang.mote.commons.CommonViewHolder;
import com.moyang.mote.databinding.FolderListItemBinding;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.FolderItem;
import com.moyang.mote.home.notelist.MoItemTouchCallBack;
import com.moyang.mote.utils.MoDataUtils;
import com.moyang.moui.widgets.SwipeInterface;
import com.moyang.moui.widgets.SwipeItemLayout;

import org.apache.commons.collections4.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/23 0:11
 */
public class FolderListAdapter<N extends FolderBean> extends CommonAdapter<FolderItem>
        implements MoItemTouchCallBack.OnItemTouchListener, SwipeInterface {

    private static final String TAG = "FolderListAdapter";

    private SwipeItemLayout mSwipedItem;

    private int mSwipedGroupType = GROUP_TYPE_ONE;

    private Map<Integer, List<FolderItem>> mGroupMap;

    public FolderListAdapter(int defaultLayout, int brId) {
        super(defaultLayout, brId);
    }

    @Override
    public List<FolderItem> getDataList() {
        return super.getDataList();
    }

    @Override
    public int getItemViewType(int position) {
        if (mList == null || mList.isEmpty() || mList.get(position) == null) {
            return ITEM_TYPE_INVALID;
        }
        return mList.get(position).type;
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
        if (commonViewHolder instanceof MoFolderViewHolder) {
            final FolderItemView folderItemView = (FolderItemView) commonViewHolder.getBindItemView();
            setGroupBackground(folderItemView, position);
            if (getItemViewType(position) == TYPE_RECENT_DELETE) {
                final ImageView itemIcon = folderItemView.getItemIcon();
                itemIcon.setImageResource(R.drawable.ic_recent_delete);
            }
            SwipeItemLayout swipeLayout = folderItemView.getSwipeItemLayout();
            if (swipeLayout != null) {
                swipeLayout.setEnableSwipe(getItemViewType(position) == TYPE_USER);
                swipeLayout.setSwipeListener(this);
            }
        }
    }

    private void setGroupBackground(final FolderItemView itemView, int position) {
        LinearLayout folderItemView = itemView.getFolderItem();
        final View root = itemView.getRoot();
        final int groupType = getGroupType(position);
        folderItemView.setTag(groupType);
        switch (groupType) {
            case GROUP_TYPE_TOP:
                final RecyclerView.LayoutParams params1 = (RecyclerView.LayoutParams) root.getLayoutParams();
                params1.topMargin = root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_6);
                params1.bottomMargin = 0;
                root.setLayoutParams(params1);
                folderItemView.setBackgroundResource(R.drawable.selector_group_item_top);
                break;
            case GROUP_TYPE_MIDDLE:
                final RecyclerView.LayoutParams params3 = (RecyclerView.LayoutParams) root.getLayoutParams();
                params3.topMargin = 0;
                params3.bottomMargin = 0;
                root.setLayoutParams(params3);
                folderItemView.setBackgroundResource(R.drawable.selector_group_item_middle);
                break;
            case GROUP_TYPE_BOTTOM:
                final RecyclerView.LayoutParams params2 = (RecyclerView.LayoutParams) root.getLayoutParams();
                params2.topMargin = 0;
                params2.bottomMargin = root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_6);
                root.setLayoutParams(params2);
                folderItemView.setBackgroundResource(R.drawable.selector_group_item_bottom);
                break;
            default:
                final RecyclerView.LayoutParams params = (RecyclerView.LayoutParams) root.getLayoutParams();
                params.bottomMargin = root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_6);
                params.topMargin = root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_6);
                root.setLayoutParams(params);
                folderItemView.setBackgroundResource(R.drawable.selector_group_item_one);
                break;

        }
    }

    private int getGroupType(int position) {
        final int viewType = getItemViewType(position);
        final List<FolderItem> folderItemList = mGroupMap.get(viewType);
        final int listSize = MoDataUtils.getListSize(folderItemList);
        if (CollectionUtils.isEmpty(folderItemList) || listSize <= 1) {
            return GROUP_TYPE_ONE;
        }
        final FolderItem folderItem = mList.get(position);
        final int index = folderItemList.indexOf(folderItem);
        if (index == 0) {
            return GROUP_TYPE_TOP;
        }
        if (index == listSize - 1) {
            return GROUP_TYPE_BOTTOM;
        }
        return GROUP_TYPE_MIDDLE;
    }

    @Override
    public int getItemCount() {
        return MoDataUtils.getListSize(mList);
    }

    @Override
    public void onMove(int fromPosition, int toPosition) {

    }

    @Override
    public void onItemDataChanged(List<FolderItem> newItemData) {
        buildGroup(newItemData);
        super.onItemDataChanged(newItemData);
    }

    private void buildGroup(@NonNull List<FolderItem> newItemData) {
        if (CollectionUtils.isEmpty(newItemData)) {
            return;
        }
        mGroupMap = newItemData.stream().collect(Collectors.groupingBy(item -> item.type));
    }

    @Override
    public void swipeToOpen(SwipeItemLayout swipeItemLayout, boolean isLeft) {
        Log.i(TAG, "swipeToOpen " + isLeft);
        if (mSwipedItem != null) {
            mSwipedItem.smoothCloseMenu();
        }
        LinearLayout layout = swipeItemLayout.findViewById(R.id.folder_item);
        layout.setBackgroundResource(R.drawable.shape_group_item_swiped);
        final Object tag = layout.getTag();
        if (tag instanceof Integer) {
            mSwipedGroupType = (int)tag;
        }
        mSwipedItem = swipeItemLayout;
    }

    @Override
    public void swipeToClose(SwipeItemLayout swipeItemLayout) {
        LinearLayout layout = swipeItemLayout.findViewById(R.id.folder_item);
        switch (mSwipedGroupType) {
            case GROUP_TYPE_TOP:
                layout.setBackgroundResource(R.drawable.shape_group_item_top);
                break;
            case GROUP_TYPE_ONE:
                layout.setBackgroundResource(R.drawable.shape_group_item_one);
                break;
            case GROUP_TYPE_BOTTOM:
                layout.setBackgroundResource(R.drawable.shape_group_item_bottom);
                break;
            default:
                layout.setBackgroundResource(R.drawable.shape_group_item_middle);
                break;
        }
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

                @Override
                public TextView getNoteCount() {
                    return binding.folderNoteCount;
                }

                @Override
                public ImageView getItemIcon() {
                    return binding.folderItemIcon;
                }
            };
        }

        @Override
        public BaseItemView getBindItemView() {
            return folderItemView;
        }
    }

    public interface FolderItemView extends CommonViewHolder.BaseItemView{
        View getRoot();
        SwipeItemLayout getSwipeItemLayout();
        LinearLayout getFolderItem();
        TextView getNoteCount();
        ImageView getItemIcon();
    }

    public static class FolderItemDecoration extends RecyclerView.ItemDecoration {

        public static final int HORIZONTAL = 0;
        public static final int VERTICAL = 1;
        private static final String TAG = "DividerItem";
        private static final int[] ATTRS = new int[]{16843284};
        private Drawable mDivider;
        private int mOrientation;
        private final Rect mBounds = new Rect();

        public FolderItemDecoration(Context context, int orientation) {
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
                    outRect.set(0, 0, 0, this.mDivider.getIntrinsicHeight());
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
