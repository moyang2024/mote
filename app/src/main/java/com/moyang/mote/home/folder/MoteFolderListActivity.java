package com.moyang.mote.home.folder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;

/**
 * @Description: 文件夹活动
 * @author: moyang
 * @date: 2023/9/6 19:54
 */
public class MoteFolderListActivity extends BaseActivity {
    private static final String TAG = "MoteFolderListActivity";

    public static void start(Context context) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteFolderListActivity.class);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_folder_list);
    }

    @Override
    protected void handleIntent(Intent intent) {
        super.handleIntent(intent);
    }

    @Override
    protected boolean isNoActionBar() {
        return super.isNoActionBar();
    }
}
