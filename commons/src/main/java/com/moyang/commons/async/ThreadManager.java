package com.moyang.commons.async;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Description: 线程池管理
 * @author: moyang
 * @date: 2022/8/14 0:05
 */
public class ThreadManager {

    private static final String TAG = "ThreadManager";

    private static final int MAX_REQUEST = 10;

    private volatile static ThreadManager sInstance;

    /**
     * 核心线程池的数量，同时能够执行的线程数量
     * 给corePoolSize赋值：当前设备可用处理器核心数*2 + 1,能够让cpu的效率得到最大程度执行（有研究论证的）
     */
    private static final int CORE_POOL_SIZE = Runtime.getRuntime().availableProcessors() * 2 + 1;

    /**
     * 最大线程池数量，表示当缓冲队列满的时候能继续容纳的等待任务的数量
     */
    private static final int MAXIMUM_POOL_SIZE = CORE_POOL_SIZE;

    /**
     * 存活时间
     */
    private static final long KEEP_ALIVE_TIME = 1;

    private final TimeUnit unit = TimeUnit.HOURS;

    private ThreadPoolExecutor executor;

    private final Handler mMainHandler = new Handler(Looper.getMainLooper());

    private final AtomicBoolean isInit = new AtomicBoolean(false);

    private List<MoTask> readyTasks = new ArrayList<>();

    private List<MoTask> runningTasks = new ArrayList<>();

    /**
     * 懒汉多线程单例
     *
     * @return 实例化对象
     */
    public static ThreadManager getInstance() {
        if (sInstance == null) {
            synchronized (ThreadManager.class) {
                if (sInstance == null) {
                    sInstance = new ThreadManager();
                }
            }
        }
        return sInstance;
    }

    private ThreadManager() {
        init();
    }

    private void init() {
        if (!isInit.compareAndSet(false, true)) {
            Log.i(TAG, "ThreadManager already initialized.");
            return;
        }
        //
        executor = new ThreadPoolExecutor(
                //当某个核心任务执行完毕，会依次从缓冲队列中取出等待任务
                CORE_POOL_SIZE,
                //5,先corePoolSize,然后new LinkedBlockingQueue<Runnable>(),然后maximumPoolSize,但是它的数量是包含了corePoolSize的
                MAXIMUM_POOL_SIZE,
                //表示的是maximumPoolSize当中等待任务的存活时间
                KEEP_ALIVE_TIME,
                unit,
                //缓冲队列，用于存放等待任务，Linked的先进先出
                new LinkedBlockingQueue<>(),
                //创建线程的工厂
                //  Executors.defaultThreadFactory(),
                new DefaultThreadFactory(Thread.NORM_PRIORITY, "mote-pool-"),
                //用来对超出maximumPoolSize的任务的处理策略
                new ThreadPoolExecutor.AbortPolicy()
        );
    }

    /**
     * 创建线程的工厂，设置线程的优先级，group，以及命名
     */
    private static class DefaultThreadFactory implements ThreadFactory {
        /**
         * 线程池的计数
         */
        private static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);

        /**
         * 线程的计数
         */
        private final AtomicInteger threadNumber = new AtomicInteger(1);

        private final ThreadGroup group;
        private final String namePrefix;
        private final int threadPriority;

        DefaultThreadFactory(int threadPriority, String threadNamePrefix) {
            this.threadPriority = threadPriority;
            SecurityManager securityManager = System.getSecurityManager();
            this.group = securityManager != null ?
                    securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            namePrefix = threadNamePrefix + POOL_NUMBER.getAndIncrement() + "-thread-";
        }

        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(group, r, namePrefix + threadNumber.getAndIncrement(), 0);
            if (t.isDaemon()) {
                t.setDaemon(false);
            }
            t.setPriority(threadPriority);
            return t;
        }
    }


    /**
     * 执行任务
     *
     * @param runnable 可运行线程
     */
    public void execute(Runnable runnable) {
        checkIsInit();
        if (runnable != null) {
            enqueue(new MoTask.Builder()
                    .setRunnable(runnable)
                    .setPriority(0)
                    .build());
        }
    }

    /**
     * 移除任务
     * @param runnable 可执行线程
     */
    public void remove(Runnable runnable) {
        checkIsInit();
        if (runnable != null) {
            executor.remove(runnable);
        }
    }

    /**
     * 执行任务在主线程
     *
     * @param runnable 可运行线程
     */
    public void runOnMain(Runnable runnable) {
        checkIsInit();
        if (runnable != null) {
            mMainHandler.post(runnable);
        }
    }

    /**
     * 执行任务在主线程
     *
     * @param runnable 可运行线程
     * @param delayMillis 延时时间单位ms
     */
    public void runOnMainDelay(Runnable runnable, long delayMillis) {
        checkIsInit();
        if (runnable != null) {
            mMainHandler.postDelayed(runnable, delayMillis);
        }
    }

    /**
     * 执行任务
     *
     * @param asyncTask 可运行线程
     */
    public int enqueue(MoAsyncTask asyncTask) {
        checkIsInit();
        return enqueue(new MoTask.Builder()
                .setMoAsyncTask(asyncTask)
                .setPriority(0)
                .build());
    }

    /**
     * 执行任务
     *
     * @param moCall 可运行线程
     */
    public void enqueue(MoCall moCall) {
        checkIsInit();
        if (moCall != null) {
            executor.submit(moCall);
        }

    }

    private int enqueue(MoTask moTask) {
        if (moTask == null) {
            return 0;
        }
        synchronized (this) {
            readyTasks.add(moTask);
            if (moTask.getPriority() != 0) {
                Collections.sort(readyTasks);
            }
        }
        promoteAndExecute();
        return moTask.getTaskId();
    }

    private void promoteAndExecute() {
        List<MoTask> executableCalls = new ArrayList<>();
        for (Iterator<MoTask> iterator = readyTasks.listIterator(); iterator.hasNext();) {
            MoTask moTask = iterator.next();
            if (runningTasks.size() >= MAX_REQUEST) {
                break;
            }
            iterator.remove();
            executableCalls.add(moTask);
            runningTasks.add(moTask);
        }
        // Execute
        for (MoTask moTask : executableCalls) {
            if (moTask.getRunnable() != null) {
                executor.execute(moTask.getRunnable());
            } else if (moTask.getMoAsyncTask() != null){
                moTask.getMoAsyncTask().executeOnExecutor(executor, null);
            }
        }
    }


    private void checkIsInit() {
        if (!isInit.get()) {
            Log.e(TAG, "ThreadManager has not been initialized yet.");
            init();
        }
    }
}
