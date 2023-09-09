package com.moyang.mote.home.sort;

import android.util.Log;

import com.moyang.mote.db.modao.bean.NoteListItem;

import java.util.Comparator;

/**
 * @Description: 排序
 * @author: moyang
 * @date: 2023/9/9 14:46
 */
public class MoSortComparator implements Comparator<NoteListItem> {

    private final SortModel mSortModel;

    public MoSortComparator(SortModel sortModel) {
        this.mSortModel = sortModel;
    }

    @Override
    public int compare(NoteListItem last, NoteListItem next) {
        if (mSortModel == null) {
            return defaultCompare(last, next);
        }
        return compareBySortModel(last, next);
    }

    private int compareBySortModel(NoteListItem last, NoteListItem next) {
        return 0;
    }

    private int defaultCompare(NoteListItem last, NoteListItem next) {
        if (last.isTop() == next.isTop()) {
            return 0;
        }
        if (last.isTop()) {
            return -1;
        }
        if (next.isTop()) {
            return 1;
        }
        return 0;
    }
}
