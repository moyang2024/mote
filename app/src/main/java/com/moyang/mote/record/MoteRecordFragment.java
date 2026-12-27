package com.moyang.mote.record;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.databinding.FragmentMoteRecordBinding;
import com.moyang.mote.edit.MoteEditFragment;

public class MoteRecordFragment extends BaseFragment<FragmentMoteRecordBinding, MoteRecordViewModel> {
    public static MoteRecordFragment newInstance() {
       return new MoteRecordFragment();
    }

    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_mote_record;
    }

    @Override
    protected void initViewModel() {

    }

    @Override
    protected void bindViewModel() {

    }

    @Override
    protected void init() {

    }
}
