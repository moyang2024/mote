package com.moyang.commons.async;

import android.util.Log;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/**
 * @Description:
 * @author: moyang
 * @date: 2022/11/3 23:46
 */
public class MoFutureTask<V> extends FutureTask<V> {

    private static final String TAG = "MoFutureTask";

    private int priority;

    private int taskId;

    private int content;

    private MoTask moTask;

    public MoFutureTask(Callable<V> callable) {
        super(callable);
    }

    public MoFutureTask(Runnable runnable, V result) {
        super(runnable, result);
    }

    @Override
    protected void done() {
        Log.i(TAG, "done() ......");
        super.done();
    }
}
