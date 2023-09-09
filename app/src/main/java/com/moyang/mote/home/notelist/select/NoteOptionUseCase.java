package com.moyang.mote.home.notelist.select;

import android.app.AlertDialog;
import android.content.Context;

import com.moyang.commons.rxjava.MoObserver;
import com.moyang.commons.rxjava.RxMote;
import com.moyang.mote.db.modao.AppDataBase;
import com.moyang.mote.db.modao.bean.NoteListItem;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import io.reactivex.rxjava3.core.Observable;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/8 23:56
 */
public class NoteOptionUseCase {

    public static void showDeleteDialog(Context context, NoteListItem selectedNote) {
        HashSet<NoteListItem> hashSet = new HashSet<>();
        hashSet.add(selectedNote);
        showDeleteDialog(context, hashSet);
    }

    public static void showDeleteDialog(Context context, HashSet<NoteListItem> selectedSet) {
        AlertDialog dialog = new AlertDialog.Builder(context).create();
        dialog.setTitle("1111111");
        dialog.show();
    }

    public static void markTop(HashSet<NoteListItem> mSelectedSet, boolean isTop, MoObserver<?> observer) {
        Observable<Boolean> observable = Observable.just(false).map(flag -> {
            final long now = System.currentTimeMillis();
            final Set<String> uuids = mSelectedSet.stream().map(item -> item.uuid).collect(Collectors.toSet());
            AppDataBase.getInstance().noteDao().updateNoteSortIndexByUuid(isTop ? -1 : 0, now,  uuids);
            return true;
        });
        RxMote.subscribe(observable, observer);
    }
}
