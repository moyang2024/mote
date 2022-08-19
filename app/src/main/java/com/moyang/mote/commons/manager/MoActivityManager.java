package com.moyang.mote.commons.manager;

import android.app.Activity;

import java.lang.ref.WeakReference;

/**
 * Activity管理类
 * @author moyang
 */
public class MoActivityManager {
    private static final MoActivityManager INSTANCE = new MoActivityManager();
    /**
     * 若引用当前Activity
     */
    private WeakReference<Activity> sCurrentActivityWeakRef;


    private MoActivityManager() {

    }

    public static MoActivityManager getInstance() {
        return INSTANCE;
    }

    /**
     * 获取当前的Activity
     *
     * @return 当前的Activity
     */
    public Activity getCurrentActivity() {
        Activity currentActivity = null;
        if (sCurrentActivityWeakRef != null) {
            currentActivity = sCurrentActivityWeakRef.get();
        }
        return currentActivity;
    }

    /**
     * 保存Activity
     *
     * @param activity 当前的Activity
     */
    public void setCurrentActivity(Activity activity) {
        sCurrentActivityWeakRef = new WeakReference<Activity>(activity);
    }
}
