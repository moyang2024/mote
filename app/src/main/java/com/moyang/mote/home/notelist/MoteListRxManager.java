package com.moyang.mote.home.notelist;

import static com.moyang.commons.constant.DbConstant.NO;
import static com.moyang.commons.constant.DbConstant.YES;

import com.moyang.commons.rxjava.MoObserver;
import com.moyang.commons.rxjava.RxMote;
import com.moyang.mote.db.modao.AppDataBase;

import java.util.Set;

import io.reactivex.rxjava3.core.Observable;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/10 12:32
 */
public class MoteListRxManager {

    public static void markTop(Set<String> uuids, boolean isTop, MoObserver<?> observer) {
        Observable<Boolean> observable = Observable.just(false).map(flag -> {
            AppDataBase.getInstance().noteDao().updateNoteSortIndexByUuid(isTop ? -1 : 0, uuids);
            return true;
        });
        RxMote.subscribe(observable, observer);
    }

    public static void markDelete(Set<String> uuids, boolean isDelete, MoObserver<?> observer) {
        Observable<Boolean> observable = Observable.just(isDelete).map(flag -> {
            final long now = System.currentTimeMillis();
            AppDataBase.getInstance().noteDao().updateNoteDeletedOrNotByUuId(flag ? YES : NO, now,  uuids);
            return true;
        });
        RxMote.subscribe(observable, observer);
    }
}
