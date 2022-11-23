package com.moyang.mote.edit.text;

import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.moyang.mote.base.BaseViewModel;

/**
 * @Description: 文本样式编辑数据管理
 * @author: moyang
 * @date: 2022/11/16 22:13
 */
public class TextEditorViewModel extends BaseViewModel {

    private final MutableLiveData<TextStyle> textStyleLiveData;

    public TextEditorViewModel() {
        this.textStyleLiveData = new MutableLiveData<>(new TextStyle());
    }


    public MutableLiveData<TextStyle> getTextStyleLiveData() {
        return textStyleLiveData;
    }

    public void clickBold() {
        TextStyle textStyle = textStyleLiveData.getValue();
        if (textStyle != null) {
            Log.i("moyang999", "clickBold");
            textStyle.setBold(!textStyle.isBold());
            textStyleLiveData.setValue(textStyle);
        }
    }
}
