package com.moyang.mote.edit.text;

import androidx.lifecycle.MutableLiveData;

import com.moyang.mote.base.BaseViewModel;

/**
 * @Description: 文本样式编辑数据管理
 * @author: moyang
 * @date: 2022/11/16 22:13
 */
public class TextEditorViewModel extends BaseViewModel {

    private MutableLiveData<TextStyle> textStyleLiveData;

    public MutableLiveData<TextStyle> getTextStyleLiveData() {
        return textStyleLiveData;
    }
}
