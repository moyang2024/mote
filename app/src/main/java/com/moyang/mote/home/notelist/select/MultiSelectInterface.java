package com.moyang.mote.home.notelist.select;

import com.moyang.mote.db.modao.bean.NoteListItem;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/6 23:11
 */
public interface MultiSelectInterface {

    /**
     *
     * @param itemData
     * @return
     */
    boolean toCheckState(NoteListItem itemData);

    /**
     *
     * @param itemData
     * @param position
     */
    void toggleSelect(NoteListItem itemData, int position);

    /**
     *
     */
    void quitCheckState();

    /**
     *
     * @return
     */
    boolean isCheckState();

    /**
     *
     * @param isSelectAll
     */
    void selectAllOrNone(Boolean isSelectAll);

}
