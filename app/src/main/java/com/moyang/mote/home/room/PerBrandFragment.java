package com.moyang.mote.home.room;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.databinding.FragmentPerBrandBinding;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/6/28 21:15
 */
public class PerBrandFragment extends BaseFragment<FragmentPerBrandBinding, PerBrandViewModel> {

    /**
     * 初始化实例
     *
     * @return 新实例
     */
    public static PerBrandFragment newInstance() {
        return new PerBrandFragment();
    }

    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_per_brand;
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
