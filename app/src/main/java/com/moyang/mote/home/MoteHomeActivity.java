package com.moyang.mote.home;

import android.os.Bundle;

import androidx.fragment.app.FragmentTransaction;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;

/**
 * @author moyang
 */
public class MoteHomeActivity extends BaseActivity {

    private MoteHomeFragment mHomeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_main);
        initFragment();
    }

    private void initFragment() {
        if (mHomeFragment == null) {
            mHomeFragment = MoteHomeFragment.newInstance();
        }
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, mHomeFragment);
        transaction.commit();
    }

    @Override
    protected boolean isNoActionBar() {
        return true;
    }
}