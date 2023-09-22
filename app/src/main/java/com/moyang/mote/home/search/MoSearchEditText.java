package com.moyang.mote.home.search;

import static android.view.KeyEvent.KEYCODE_ENTER;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;

import com.moyang.mote.home.notelist.select.SelectViewHelper;

/**
 * @Description: 搜索输入框
 * @author: moyang
 * @date: 2022/7/21 23:51
 */
public class MoSearchEditText extends androidx.appcompat.widget.AppCompatEditText {
    private static final String TAG = "MoSearchEditText";

    private boolean mEnable = true;

    public MoSearchEditText(Context context) {
        super(context);
        init();
    }

    public MoSearchEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public MoSearchEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setOnFocusChangeListener(new OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    clearFocus();
                    startSearch();
                }
            }
        });
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Log.i(TAG, "onKeyDown keyCode == " + keyCode);
        if (!mEnable) {
            return super.onKeyDown(keyCode, event);
        }
        if (keyCode == KEYCODE_ENTER) {
            startSearch();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    private void startSearch() {
        Log.i(TAG, "startSearchOfKey");
        MoteSearchActivity.start(getContext());
    }

    public void setEnableState(boolean enable) {
        Log.i(TAG, "setEnableState " + enable);
        this.mEnable = enable;
        SelectViewHelper.setEnableOnClickView(this, enable);
    }


}
