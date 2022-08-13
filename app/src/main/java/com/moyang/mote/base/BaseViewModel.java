package com.moyang.mote.base;

import android.content.res.Resources;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.moyang.commons.constant.LoadState;
import com.moyang.mote.MoteApplication;
import com.moyang.mote.R;

/**
 * @Description: ViewModel的基类
 * @author: moyang
 * @date: 2022/8/13 21:58
 */
public abstract class BaseViewModel extends ViewModel implements DefaultLifecycleObserver {

    private Resources resources;

    /**
     * 加载状态
     */
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    /**
     * 加载错误消息
     */
    public MutableLiveData<String> errorMsg = new MutableLiveData<>(getResources().getString(R.string.load_error));

    /**
     * 获取资源
     * @return Resources对象
     */
    public Resources getResources() {
        if (resources == null) {
            resources = MoteApplication.getContext().getResources();
        }
        return resources;
    }
}
