package com.moyang.commons.rxjava;

import android.util.Log;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.disposables.Disposable;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/9 12:42
 */
public abstract class MoObserver<T> implements Observer<T> {

    private static final String TAG = "MoObserver";

    @Override
    public void onSubscribe(@NonNull Disposable d) {
        Log.i(TAG, "onSubscribe ... ");
    }

    public abstract void onNext(@NonNull T t) ;

    @Override
    public void onError(@NonNull Throwable e) {
        Log.i(TAG, "onError ... ");
    }

    @Override
    public void onComplete() {
        Log.i(TAG, "onComplete ... ");
    }
}
