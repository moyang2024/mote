package com.moyang.mote.home;

import android.content.res.Configuration;
import android.os.Bundle;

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

    private MoteHomeFragment mHomeFragment;

    private PerBrandFragment mBrandFragment;

    private MoteEditFragment mEditFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_main);
        MoBottomNavigationView navView = findViewById(R.id.nav_view);
        navView.setOnItemSelectedListener(item -> {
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
        navView.setSelectedItemId(R.id.nav_menu_note);
        boolean isPad = ScreenUtils.isPad(MoteHomeActivity.this);
        if (isPad) {
            initEditFragment();
        }
        setCallBack();
    }

    private void setCallBack() {
        DataChangeCallBack callBack = uuid -> {
            if (mEditFragment != null) {
                mEditFragment.resetAll(uuid);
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