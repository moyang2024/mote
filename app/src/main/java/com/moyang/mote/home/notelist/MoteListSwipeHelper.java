package com.moyang.mote.home.notelist;

import com.moyang.mote.ui.SwipeItemLayout;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description: 列表操作helper
 * @author: moyang
 * @date: 2023/3/19 22:39
 */
public class MoteListSwipeHelper {

    private final Map<String, SwipeItemLayout> mItemLayoutMaps = new HashMap<>();
    private final String TAG = "MoteListSwipeHelper";

    private SwipeItemLayout mSwipedItem;

    public MoteListSwipeHelper() {
        if (!mItemLayoutMaps.isEmpty()) {
            mItemLayoutMaps.clear();
        }
    }

    public void bindSwipeLayout(String key, SwipeItemLayout swipeItemLayout) {
        mItemLayoutMaps.put(key, swipeItemLayout);
    }

    public boolean hasSwipedItem() {
        return mSwipedItem != null;
    }

    public void onItemSwiped(SwipeItemLayout swipeItemLayout) {
        if (mSwipedItem != null) {
            mSwipedItem.smoothCloseMenu();
        }
        mSwipedItem = swipeItemLayout;
    }

    public void onSwipedItemClosed(SwipeItemLayout swipeItemLayout) {
        if (mSwipedItem == swipeItemLayout) {
            mSwipedItem = null;
        }
    }

    public void closeSwipedItem() {
        if (mSwipedItem != null) {
            mSwipedItem.smoothCloseMenu();
        }
    }
}
