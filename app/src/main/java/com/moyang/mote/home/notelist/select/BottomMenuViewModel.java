package com.moyang.mote.home.notelist.select;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseViewModel;
import com.moyang.mote.commons.bean.ObservableData;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/9 11:34
 */
public class BottomMenuViewModel extends BaseViewModel {

    private boolean mIsSelectAll;

    private boolean mIsSelectAllTop;

    private final ObservableData<String> mSelectAllDes = new ObservableData<>(getResources().getString(R.string.select_all));

    private final ObservableData<String> mTopDes = new ObservableData<>(getResources().getString(R.string.mark_top));

    public BottomMenuViewModel() {
    }

    public boolean isSelectAll() {
        return mIsSelectAll;
    }

    public boolean isAllTop() {
        return mIsSelectAllTop;
    }

    public ObservableData<String> getSelectAllDes() {
        return mSelectAllDes;
    }

    public ObservableData<String> getTopDes() {
        return mTopDes;
    }

    /**
     * 当前是不是全部选中
     *
     * @param selectAll true 是
     */
    public void onSelectAllChange(boolean selectAll) {
        if (mIsSelectAll != selectAll) {
            this.mSelectAllDes.setObj(getResources().getString(selectAll ? R.string.cancel_select_all : R.string.select_all));
            this.mIsSelectAll = selectAll;
        }
    }

    /**
     * 当前选中的是不是全部为置顶
     *
     * @param isAllTop true 是
     */
    public void onSelectIsTopChange(boolean isAllTop) {
        if (mIsSelectAllTop != isAllTop) {
            this.mTopDes.setObj(getResources().getString(isAllTop ? R.string.cancel_mark_top : R.string.mark_top));
            this.mIsSelectAllTop = isAllTop;
        }
    }
}
