package com.moyang.mote.send;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.moyang.mote.base.BaseActivity;
import com.moyang.mote.edit.MoteEditActivity;

/**
 * @Description: 外部分享中转活动
 *  <a href="http://zero.moyang.pro/room/mote/[笔记uuid]">...</a>
 * @author: moyang
 * @date: 2023/9/9 0:42
 */
public class MoteReceiveSendActivity extends BaseActivity {
    private static final String TAG = "MoteReceiveSendActivity";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    protected void handleIntent(@NonNull Intent intent) {
        super.handleIntent(intent);
        // ATTENTION: This was auto-generated to handle app links.
        String appLinkAction = intent.getAction();
        Uri appLinkData = intent.getData();
        if (Intent.ACTION_VIEW.equals(appLinkAction) && appLinkData != null){
            String moteUuid = appLinkData.getLastPathSegment();
            Log.i(TAG, "appLinkData moteUuid == " + moteUuid);
            MoteEditActivity.start(this, moteUuid);
            finish();
        }
    }
}
