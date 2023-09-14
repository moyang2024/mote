package com.moyang.mote.ui.main;

import android.view.MotionEvent;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.moyang.mote.ui.MoNoteListView;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/14 23:57
 */
public class MoListTouchListener implements RecyclerView.OnItemTouchListener {

    @Override
    public boolean onInterceptTouchEvent(@NonNull RecyclerView rv, @NonNull MotionEvent e) {
        if (rv instanceof MoNoteListView) {
            MoNoteListView listView = (MoNoteListView) rv;
            return listView.isTouchOnCheck();
        }
        return true;
    }

    @Override
    public void onTouchEvent(@NonNull RecyclerView rv, @NonNull MotionEvent e) {

    }

    @Override
    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {

    }
}
