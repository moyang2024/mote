package com.moyang.mote;

import static com.moyang.mote.commons.manager.FolderConstants.SP_KEY_FOLDER_INIT;

import android.app.Activity;
import android.app.Application;
import android.content.ContentProvider;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import com.moyang.commons.async.ThreadManager;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.db.datasource.MoSharePreference;
import com.moyang.mote.db.modao.AppDataBase;
import com.moyang.mote.db.modao.bean.FolderBean;

/**
 * @Description: 应用程序
 * @author: moyang
 * @date: 2022/7/21 0:28
 */
public class MoteApplication extends Application {
    private static final String TAG = "MoteApplication";

    private static Context mContext;

    /**
     * Called when the application is starting, before any activity, service,
     * or receiver objects (excluding content providers) have been created.
     *
     * <p>Implementations should be as quick as possible (for example using
     * lazy initialization of state) since the time spent in this function
     * directly impacts the performance of starting the first activity,
     * service, or receiver in a process.</p>
     *
     * <p>If you override this method, be sure to call {@code super.onCreate()}.</p>
     *
     * <p class="note">Be aware that direct boot may also affect callback order on
     * Android {@link Build.VERSION_CODES#N} and later devices.
     * Until the user unlocks the device, only direct boot aware components are
     * allowed to run. You should consider that all direct boot unaware
     * components, including such {@link ContentProvider}, are
     * disabled until user unlock happens, especially when component callback
     * order matters.</p>
     */
    @Override
    public void onCreate() {
        super.onCreate();
        mContext = this;
        initActivityManager();
        initFolderData();
    }

    private void initFolderData() {
        final boolean isInitFolder = MoSharePreference.getInstance().getBoolean(SP_KEY_FOLDER_INIT);
        if (!isInitFolder) {
            initDefaultFolder();
            MoSharePreference.getInstance().put(SP_KEY_FOLDER_INIT, true);
        }
    }

    private void initDefaultFolder() {
        Log.i(TAG, "initDefaultFolder");
        ThreadManager.getInstance().execute(new Runnable() {
            @Override
            public void run() {
                final FolderBean folderAll = FolderBean.buildDefaultFolderAll();
                long id1 =  AppDataBase.getInstance().folderDao().insertFolder(folderAll);
                Log.i("moyang99", "id1 ==== " + id1);
                final FolderBean folderMine = FolderBean.buildDefaultFolderMine();
                long id2 = AppDataBase.getInstance().folderDao().insertFolder(folderMine);
                Log.i("moyang99", "id2 ==== " + id2);
            }
        });
    }

    public static Context getContext() {
        return mContext;
    }

    /**
     * 管理Activity
     */
    private void initActivityManager() {
        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                Log.i(TAG ,"onActivityCreated currentActivity == " + activity);
            }

            @Override
            public void onActivityStarted(Activity activity) {
                MoActivityManager.getInstance().setCurrentActivity(activity);
                Log.i(TAG ,"onActivityStarted currentActivity == " + activity);
            }

            @Override
            public void onActivityResumed(Activity activity) {
                Log.i(TAG ,"onActivityResumed currentActivity == " + activity);
            }

            @Override
            public void onActivityPaused(Activity activity) {
                Log.i(TAG ,"onActivityPaused currentActivity == " + activity);
            }

            @Override
            public void onActivityStopped(Activity activity) {
                Log.i(TAG ,"onActivityStopped currentActivity == " + activity);
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Log.i(TAG ,"onActivitySaveInstanceState currentActivity == " + activity);
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
                Log.i(TAG ,"onActivityDestroyed currentActivity == " + activity);
            }
        });
    }
}
