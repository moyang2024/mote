package com.moyang.mote.home.folder;

import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_DEFAULT;
import static com.moyang.mote.commons.FolderConstants.FolderType.TYPE_RECENT_DELETE;

import com.moyang.mote.db.modao.bean.FolderBean;

import java.util.Comparator;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/27 0:44
 */
public class FolderCompare implements Comparator<FolderBean>{

    private final SortModel mSortModel;

    public FolderCompare(SortModel sortModel) {
        this.mSortModel = sortModel;
    }

    @Override
    public int compare(FolderBean last, FolderBean next) {
        if (last == null || next == null) {
            return 0;
        }
        if (last.type == next.type) {
            return Integer.compare(next.getSortIndex(), last.getSortIndex());
        }
        if (last.type == TYPE_DEFAULT || next.type == TYPE_RECENT_DELETE) {
            // -1 last 在上
            return -1;
        }
        if (next.type == TYPE_DEFAULT || last.type == TYPE_RECENT_DELETE) {
            return 1;
        }
       return Integer.compare(next.getSortIndex(), last.getSortIndex());
    }
}
