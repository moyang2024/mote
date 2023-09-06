package com.moyang.mote.home.notelist.select;

import com.moyang.mote.db.modao.bean.NoteListItem;

import java.util.HashSet;

/**
 * @Description: 多选信息
 * @author: moyang
 * @date: 2023/9/6 23:09
 */
public class SelectedInfo {

    private HashSet<NoteListItem> mSelectedSet;

    private boolean isSelectAll;

    public HashSet<NoteListItem> getSelectedSet() {
        return mSelectedSet;
    }

    public boolean isSelectAll() {
        return isSelectAll;
    }

    public void setSelectedSet(HashSet<NoteListItem> mSelectedSet) {
        this.mSelectedSet = mSelectedSet;
    }

    public void setSelectAll(boolean selectAll) {
        isSelectAll = selectAll;
    }

    public void addSelectedItem() {

    }
}
