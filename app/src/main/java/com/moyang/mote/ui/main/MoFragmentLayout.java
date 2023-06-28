package com.moyang.mote.ui.main;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.moyang.mote.R;
import com.moyang.mote.utils.DensityUtils;
import com.moyang.mote.utils.ScreenUtils;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/6/28 22:40
 */
public class MoFragmentLayout extends LinearLayout {
    private static final String TAG = "MoFragmentLayout";

    private RelativeLayout mLeft;

    private RelativeLayout mRight;

    public MoFragmentLayout(Context context) {
        super(context);
    }

    public MoFragmentLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public MoFragmentLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        Log.i(TAG,"onFinishInflate ... ");
        mLeft = findViewById(R.id.pad_list_layout);
        mRight = findViewById(R.id.pad_editor_layout);
        boolean isPad = ScreenUtils.isPad(getContext());
        resetLayout(isPad);
    }

    private void resetLayout(boolean isPad) {
        if (mRight != null) {
            mRight.setVisibility(isPad ? VISIBLE : GONE);
        }
        if (mLeft != null) {
            ViewGroup.LayoutParams layoutParams = mLeft.getLayoutParams();
            layoutParams.width = isPad ? DensityUtils.dip2px(getContext(), 360f) : ViewGroup.LayoutParams.MATCH_PARENT;
            mLeft.setLayoutParams(layoutParams);
        }
    }

    @Override
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        Log.i(TAG,"onConfigurationChanged" + newConfig.screenLayout);
        boolean isPad = ScreenUtils.isPadByConfig(newConfig);
        resetLayout(isPad);
    }
}
