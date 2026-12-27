package com.moyang.mote.commons.bean;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.moyang.mote.BR;


/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/6 23:53
 */
public class ObservableData<T> extends BaseObservable {
    private T obj;

    public ObservableData(T o) {
        this.obj = o;
    }

    @Bindable
    public T getObj() {
        return obj;
    }

    public void setObj(T obj) {
        this.obj = obj;
        notifyPropertyChanged(BR.obj);
    }
}
