package com.moyang.mote.home.folder;

import com.moyang.mote.db.modao.bean.FolderItem;

import java.util.Comparator;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/27 0:44
 */
public class FolderCompare implements Comparator<FolderItem>{

    private final SortModel mSortModel;

    public FolderCompare(SortModel sortModel) {
        this.mSortModel = sortModel;
    }

    @Override
    public int compare(FolderItem o1, FolderItem o2) {
        return 0;
    }
}
