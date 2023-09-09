package com.moyang.mote.home.notelist.select;

import android.content.Context;

import com.moyang.commons.rxjava.MoObserver;
import com.moyang.commons.rxjava.RxMote;
import com.moyang.mote.R;
import com.moyang.mote.db.modao.AppDataBase;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.ui.DeleteDialog;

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

    public static void showDeleteDialog(Context context, DeleteDialog.DialogClickListener dialogClickListener) {
        DeleteDialog dialog = new DeleteDialog(context, R.style.Dialog_style);
        dialog.setClickListener(dialogClickListener);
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
