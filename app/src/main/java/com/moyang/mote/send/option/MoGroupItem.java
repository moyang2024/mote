package com.moyang.mote.send.option;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/17 15:29
 */
public class MoGroupItem<T> {

    private int groupId;

    private int groupTitle;

    private List<T> subItemList;

    public MoGroupItem(int groupId) {
        this.groupId = groupId;
    }

    public void addGroupItem(T item) {
        if (subItemList == null) {
            subItemList = new ArrayList<>();
        }
        subItemList.add(item);
    }

    public int getGroupId() {
        return groupId;
    }

    public int getGroupTitle() {
        return groupTitle;
    }

    public List<T> getSubItemList() {
        return subItemList;
    }
}
