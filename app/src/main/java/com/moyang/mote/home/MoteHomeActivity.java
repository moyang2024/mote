package com.moyang.mote.home;

import static com.moyang.commons.constant.Constants.IntentKey.FOLDER_NAME;
import static com.moyang.commons.constant.Constants.IntentKey.FOLDER_UUID;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentTransaction;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;
import com.moyang.mote.edit.MoteEditFragment;
import com.moyang.mote.home.room.PerBrandFragment;
import com.moyang.mote.ui.main.MoBottomNavigationView;
import com.moyang.mote.utils.ScreenUtils;

/**
 * @author moyang
 */
public class MoteHomeActivity extends BaseActivity {

    private static final String TAG = "MoteHomeActivity";
    private MoteHomeFragment mHomeFragment;

    private PerBrandFragment mBrandFragment;

    private MoteEditFragment mEditFragment;

    MoBottomNavigationView mNavView;

    public static void start(Context context, String folderUuid, String name) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteHomeActivity.class);
        intent.putExtra(FOLDER_UUID, folderUuid);
        intent.putExtra(FOLDER_NAME, name);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_main);
        mNavView = findViewById(R.id.nav_view);
        mNavView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_menu_note) {
                initMoteFragment();
                return true;
            }
            if (item.getItemId() == R.id.nav_menu_brand) {
                initPerFragment();
                return true;
            }
            return false;
        });
        //initFragment();
        mNavView.setSelectedItemId(R.id.nav_menu_note);
        boolean isPad = ScreenUtils.isPad(MoteHomeActivity.this);
        if (isPad) {
            initEditFragment();
        }
        setCallBack();
    }

    private void setCallBack() {
        DataChangeCallBack callBack = new DataChangeCallBack() {
            @Override
            public void onSelectedNoteChange(String uuid) {
                if (mEditFragment != null) {
                    mEditFragment.resetAll(uuid);
                }
            }

            @Override
            public void onSelectSetChange(boolean checkState) {
                if (mNavView != null) {
                    mNavView.setVisibility(checkState ? View.GONE : View.VISIBLE);
                }
            }
        };
        if (mHomeFragment != null) {
            mHomeFragment.setDataChangeCallBack(callBack);
        }
    }

    private void initPerFragment() {
        if (mBrandFragment == null) {
            mBrandFragment = PerBrandFragment.newInstance();
        }
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.list_fragment_container, mBrandFragment);
        transaction.commit();
    }

    private void initMoteFragment() {
        if (mHomeFragment == null) {
            mHomeFragment = MoteHomeFragment.newInstance();
        }
        final Intent intent = getIntent();
        mHomeFragment.setArguments(intent.getExtras());
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.list_fragment_container, mHomeFragment);
        transaction.commit();
    }

    private void initEditFragment() {
        if (mEditFragment == null) {
            mEditFragment = MoteEditFragment.newInstance();
        }
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.editor_fragment_container, mEditFragment);
        transaction.commit();
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean isPad = ScreenUtils.isPadByConfig(newConfig);
        if (isPad) {
            initEditFragment();
        }
    }



}