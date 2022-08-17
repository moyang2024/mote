package com.moyang.mote.edit;

import androidx.lifecycle.ViewModelProvider;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.databinding.FragmentMoteEditBinding;

/**
 * @author moyang
 */
public class MoteEditFragment extends BaseFragment<FragmentMoteEditBinding,MoteEditViewModel> {

    public static MoteEditFragment newInstance() {
        return new MoteEditFragment();
    }

    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_mote_edit;
    }

    @Override
    protected void initViewModel() {
        mViewModel = new ViewModelProvider(this).get(MoteEditViewModel.class);
    }

    @Override
    protected void bindViewModel() {
        mDataBinding.setViewModel(mViewModel);
    }

    @Override
    protected void init() {
        initToolBar();
    }

    private void initToolBar() {
        mDataBinding.moToolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        mDataBinding.moToolbar.inflateMenu(R.menu.toolbar_menu);
    }

}