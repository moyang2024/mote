package com.moyang.mote.edit.text;

import static com.moyang.commons.constant.TextStyleConstants.LIST_DISORDER;
import static com.moyang.commons.constant.TextStyleConstants.LIST_ORDER;

import android.text.TextUtils;

import androidx.lifecycle.MutableLiveData;

import com.moyang.mote.base.BaseViewModel;

/**
 * @Description: 文本样式编辑数据管理
 * @author: moyang
 * @date: 2022/11/16 22:13
 */
public class TextEditorViewModel extends BaseViewModel {
    //        LiveData的粘性事件 todo
    private final MutableLiveData<TextStyle> textStyleLiveData;

    public TextEditorViewModel() {
        this.textStyleLiveData = new MutableLiveData<>(new TextStyle());
    }


    public MutableLiveData<TextStyle> getTextStyleLiveData() {
        return textStyleLiveData;
    }

    public boolean isList() {
        TextStyle textStyle = textStyleLiveData.getValue();
        if (textStyle == null) {
            return false;
        }
        String blockName = textStyle.getBlockType();
        return TextUtils.equals(blockName, LIST_DISORDER) || TextUtils.equals(blockName, LIST_ORDER);
    }
}
