package com.moyang.mote.home.search;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;

/**
 * @Description: 笔记搜索活动
 * @author: moyang
 * @date: 2023/9/7 21:51
 */
public class MoteSearchActivity extends BaseActivity {

    private static final String TAG = "MoteSearchActivity";

    public static void start(Context context) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteSearchActivity.class);
        context.startActivity(intent);
    }
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_search);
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
