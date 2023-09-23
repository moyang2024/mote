package com.moyang.mote.home.folder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;

/**
 * @Description: 文件夹活动
 * @author: moyang
 * @date: 2023/9/6 19:54
 */
public class MoteFolderActivity extends BaseActivity {
    private static final String TAG = "MoteFolderActivity";

    private MoteFolderFragment mFolderFragment;

    public static void start(Context context) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteFolderActivity.class);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_folder);
        initFragment();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }


    private void initFragment() {
        if (mFolderFragment == null) {
            mFolderFragment = MoteFolderFragment.newInstance();
        }
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.folder_fragment_container, mFolderFragment);
        transaction.commit();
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
