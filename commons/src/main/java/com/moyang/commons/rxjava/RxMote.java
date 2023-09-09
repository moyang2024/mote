package com.moyang.commons.rxjava;

import androidx.annotation.NonNull;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * @Description: 笔记Rxjava使用
 * @author: moyang
 * @date: 2023/9/9 13:15
 */
public class RxMote {

    public static void subscribe(@NonNull Observable<?> observable, @NonNull MoObserver observer) {
        observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(observer);
    }

}
