package com.moyang.mote.edit;

import static com.moyang.commons.constant.Constants.IntentKey.EDIT_STATUS;
import static com.moyang.commons.constant.Constants.IntentKey.NOTE_ID;
import static com.moyang.commons.constant.Constants.NoteEditStatus.INSERT;
import static com.moyang.commons.constant.Constants.NoteEditStatus.SHOW_DETAIL;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.fragment.app.FragmentTransaction;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;
import com.moyang.mote.utils.MsonUtils;

/**
 * @author moyang
 */
public class MoteEditActivity extends BaseActivity {

    private static final String TAG = "MoteEditActivity";

    private MoteEditFragment mEditFragment;

    public static void start(Context context) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteEditActivity.class);
        intent.putExtra(EDIT_STATUS, INSERT);
        context.startActivity(intent);
    }

    public static void start(Context context, long noteId) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteEditActivity.class);
        intent.putExtra(NOTE_ID, noteId);
        intent.putExtra(EDIT_STATUS, SHOW_DETAIL);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_edit);
        initFragment();
    }

    private void initFragment() {
        if (mEditFragment == null) {
            mEditFragment = MoteEditFragment.newInstance();
        }
        Log.i("moyang99", "activityIntent == " + MsonUtils.getJson(getIntent()));

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.edit_fragment_container, mEditFragment);
        transaction.commit();
    }
}