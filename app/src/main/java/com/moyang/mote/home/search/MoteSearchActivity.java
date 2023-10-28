package com.moyang.mote.home.search;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;

import androidx.annotation.Nullable;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;
import com.moyang.mote.utils.MoInputUtils;

/**
 * @Description: 笔记搜索活动
 * @author: moyang
 * @date: 2023/9/7 21:51
 */
public class MoteSearchActivity extends BaseActivity {

    private static final String TAG = "MoteSearchActivity";

    private MoSearchView mSearchView;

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
        initView();
    }

    @Override
    protected void onResume() {
        super.onResume();
        mSearchView.requestFocus();
        MoInputUtils.showSoftInputDelay(mSearchView);
    }

    private void initView() {
        final ImageView backView = findViewById(R.id.search_back);
        backView.setOnClickListener(v -> finish());
        mSearchView = findViewById(R.id.search_view);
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
