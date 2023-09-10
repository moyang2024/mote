package com.moyang.mote.ui;

import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_NOTE;

import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.moyang.mote.R;
import com.moyang.mote.home.notelist.MoteListAdapter;


/**
 * @Description: 首页笔记列表list view
 * @author: moyang
 * @date: 2022/7/22 0:18
 */
public class MoNoteListView extends RecyclerView {

    private static final String TAG = "MoNoteListView";
    private final Context mContext;

    public MoNoteListView(@NonNull Context context) {
        super(context);
        mContext = context;
        hotspotHeight = getResources().getDimensionPixelSize(R.dimen.note_item_height);
    }

    public MoNoteListView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
        hotspotHeight = getResources().getDimensionPixelSize(R.dimen.note_item_height);
    }

    public MoNoteListView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        mContext = context;
        initSwipe(context);
        hotspotHeight = getResources().getDimensionPixelSize(R.dimen.note_item_height);
    }

    private void initSwipe(Context context) {
        Log.i(TAG, "initSwipe ...");
    }

    @Override
    public boolean onGenericMotionEvent(MotionEvent event) {
        return super.onGenericMotionEvent(event);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        return super.dispatchTouchEvent(ev);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (hotspotHeight > 0) {
            hotspotTopBoundStart = - hotspotHeight;
            hotspotTopBoundEnd = 0;
            hotspotBottomBoundStart = getMeasuredHeight() - hotspotHeight;
            hotspotBottomBoundEnd = getMeasuredHeight();
        }
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                mLastX = (int) event.getRawX();
                mLastY = (int) event.getRawY();
                final var adapter = getAdapter();
                Log.i("mono","ACTION_DOWN == " + adapter);
                if (adapter instanceof MoteListAdapter<?>) {
                    mListAdapter = (MoteListAdapter<?>) adapter;
                }
                break;
            default:
                break;
        }
        return super.onInterceptTouchEvent(event);
    }

    private int mLastX;
    private int mLastY;
    private static final int MOVE_DISTANCE = 20;
    private MoteListAdapter mListAdapter;
    private int mLastCheckPosition = -1;
    /**
     * 第一个勾选的是不是选中状态
     */
    private int mFirstChecked = 0;
    private static final int SCROLL_TOP = -1;
    private static final int SCROLL_BOTTOM = 1;
    private static final int AUTO_SCROLL_DELAY = 10;
    private int hotspotTopBoundStart;
    private int hotspotTopBoundEnd;
    private int hotspotBottomBoundStart;
    private int hotspotBottomBoundEnd;
    private boolean isAutoScroll;
    private int hotspotHeight;


    private Handler autoScrollHandler =  new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case SCROLL_TOP:
                    scrollBy(0, -msg.arg1);
                    Message messageTop = new Message();
                    messageTop.what = msg.what;
                    messageTop.arg1 = msg.arg1;
                    autoScrollHandler.sendMessageDelayed(messageTop, AUTO_SCROLL_DELAY);
                    break;
                case SCROLL_BOTTOM:
                    scrollBy(0, msg.arg1);
                    Message messageBottom = new Message();
                    messageBottom.what = msg.what;
                    messageBottom.arg1 = msg.arg1;
                    autoScrollHandler.sendMessageDelayed(messageBottom, AUTO_SCROLL_DELAY);
                    break;
                default:
                    break;
            }
        }
    };

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        switch (action) {
            case MotionEvent.ACTION_MOVE:
                final float rawX =  event.getRawX();
                final float rawY = event.getRawY();
                int dx = (int) (rawX - mLastX);
                int dy = (int) (rawY - mLastY);
                // 如果滑动距离大于设置的距离并且在item的checkBox上，我们认为是在滑动勾选
                Log.i("mono","rawY == " + rawY);
                Log.i("mono","y == " + event.getY());
                Log.i("mono","hotspotTopBoundStart == " + hotspotTopBoundStart);
                Log.i("mono","hotspotTopBoundEnd == " + hotspotTopBoundEnd);
                Log.i("mono","dy == " + dy);
                if ((Math.abs(dy) >= MOVE_DISTANCE || isAutoScroll)
                        && mListAdapter != null && mListAdapter.isCheckState()) {
                    if (isAboveTopItem(event.getY())) {
                        autoScrollHandler.removeMessages(SCROLL_TOP);
                        Message message = new Message();
                        message.what = SCROLL_TOP;
                        float simulatedFactor = hotspotTopBoundEnd - hotspotTopBoundStart;
                        float simulatedY = event.getY() - hotspotTopBoundStart;
                        message.arg1 = (int) ((simulatedFactor - simulatedY) / 2);
                        autoScrollHandler.sendMessage(message);
                        isAutoScroll = true;
                    } else if (isBelowBottomItem(event.getY())) {
                        autoScrollHandler.removeMessages(SCROLL_BOTTOM);
                        Message message = new Message();
                        message.what = SCROLL_BOTTOM;
                        float simulatedY = event.getY() + hotspotBottomBoundEnd;
                        float simulatedFactor = hotspotBottomBoundEnd + hotspotBottomBoundStart;
                        message.arg1 = (int) ((simulatedY - simulatedFactor) / 2);
                        autoScrollHandler.sendMessage(message);
                        isAutoScroll = true;
                    }
                    final int itemPosition = getItemPosition(event);
                    Log.i("mono","itemPosition == " + itemPosition);
                    if (itemPosition == NO_POSITION || mLastCheckPosition == itemPosition) {
                        return super.onTouchEvent(event);
                    }
                    final View checkBox = findCheckBox(itemPosition);
                    Log.i("mono","checkBox == " + checkBox);
                    if (isOnCheckBox(checkBox, rawX, rawY)) {
                        mLastCheckPosition = itemPosition;
                        final int checked = mListAdapter.isChecked(itemPosition);
                        if (checked != 0 && mFirstChecked == 0) {
                            mFirstChecked = checked;
                        }
                        boolean toCheck = mFirstChecked <= 0;
                        mListAdapter.toggleCheckByPosition(itemPosition, toCheck);
                    }
                    mLastX = (int) event.getRawX();
                    mLastY = (int) event.getRawY();
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                mLastCheckPosition = -1;
                mFirstChecked = 0;
                autoScrollHandler.removeCallbacksAndMessages(null);
                isAutoScroll = false;
                break;
            default:
                break;
        }
        return super.onTouchEvent(event);
    }

    private boolean isBelowBottomItem(float y) {
        return y >= hotspotBottomBoundStart && y <= hotspotBottomBoundEnd;
    }

    private boolean isAboveTopItem(float y) {
        return y >= hotspotTopBoundStart && y <= hotspotTopBoundEnd;
    }

    private View findCheckBox(int itemPosition) {
        if (mListAdapter == null) {
            return null;
        }
        final ViewHolder viewHolder = findViewHolderForAdapterPosition(itemPosition);
        final int itemViewType = mListAdapter.getItemViewType(itemPosition);
        if (itemViewType == ITEM_TYPE_NOTE && viewHolder instanceof MoteListAdapter.MoteListViewHolder) {
            MoteListAdapter.MoteListViewHolder moteListVh = (MoteListAdapter.MoteListViewHolder) viewHolder;
            return moteListVh.noteItemView.getCheckBoxBlock();
        }
        return null;
    }

    private boolean isOnCheckBox(View view, float rawX, float rawY) {
        if (view == null) {
            return false;
        }
        // View view;
        RectF rect = calcViewScreenLocation(view);
        rect.left = rect.left - MOVE_DISTANCE;
        rect.top = rect.top - MOVE_DISTANCE;
        rect.bottom = rect.bottom + MOVE_DISTANCE;
        rect.right = rect.right + MOVE_DISTANCE;
        Log.i("mono","rect == " + rect);
        Log.i("mono","isOnCheckBox rawX == " + rawX + " rawY === " + rawY);
        Log.i("mono","rect == " + rect.contains(rawX, rawY));
        return rect.contains(rawX, rawY);
    }

    /**
     * 计算指定的 View 在屏幕中的坐标。
     */
    public static RectF calcViewScreenLocation(View view) {
        int[] location = new int[2];
        // 获取控件在屏幕中的位置，返回的数组分别为控件左顶点的 x、y 的值
        view.getLocationOnScreen(location);
        return new RectF(location[0], location[1], location[0] + view.getWidth(),
                location[1] + view.getHeight());
    }

    private int getItemPosition(MotionEvent event) {
        final View viewUnder = findChildViewUnder(event.getX(), event.getY());
        return viewUnder == null ? RecyclerView.NO_POSITION : getChildAdapterPosition(viewUnder);
    }

}
