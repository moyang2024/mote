package com.moyang.mote.record;

import static com.moyang.commons.constant.Constants.IntentKey.EDIT_STATUS;
import static com.moyang.commons.constant.Constants.IntentKey.NOTE_UUID;
import static com.moyang.commons.constant.Constants.IntentKey.RECORD_PATH;
import static com.moyang.commons.constant.Constants.IntentKey.RECORD_STATUS;
import static com.moyang.commons.constant.Constants.NoteEditStatus.SHOW_DETAIL;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;
import com.moyang.mote.edit.MoteEditFragment;

public class MoteRecordActivity extends BaseActivity {

    private static final String TAG = "MoteRecordActivity";

    private MoteRecordFragment mRecordFragment;

    public static void start(Context context, String recordPath, int recordStatus) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteRecordActivity.class);
        intent.putExtra(RECORD_PATH, recordPath);
        intent.putExtra(RECORD_STATUS, recordStatus);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_record);
        initFragment();
    }

    private void initFragment() {
        if (mRecordFragment == null) {
            mRecordFragment = MoteRecordFragment.newInstance();
        }
        final Intent intent = getIntent();
        mRecordFragment.setArguments(intent.getExtras());
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.record_fragment_container, mRecordFragment);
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

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
}
