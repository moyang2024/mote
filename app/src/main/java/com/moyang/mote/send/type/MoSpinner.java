package com.moyang.mote.send.type;

import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_TXT;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.moyang.mote.R;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.moui.list.MoDividerItemDecoration;

/**
 * @Description: 自定义下拉框
 * @author: moyang
 * @date: 2023/9/18 22:46
 */
public class MoSpinner extends LinearLayout {

    private PopupWindow popupWindow;

    private View selectedView;

    private MoTextImageData mTextImageData;

    private ImageView mSpinnerIcon;

    private ImageView mTypeIcon;

    private TextView mTypeTextView;

    private ShareTypeAdapter mAdapter;

    private MoSpinnerSelectedInterface mSelectedInterface;

    public MoSpinner(Context context) {
        this(context, null);
    }

    public MoSpinner(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MoSpinner(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        init(getContext());
    }

    private void init(Context context) {
        mAdapter = new ShareTypeAdapter(getContext(), itemInfo -> {
            this.mTextImageData = itemInfo;
            updateSelectedView();
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            // 更新分享的app列表
            if (mSelectedInterface != null) {
                mSelectedInterface.onChange(getShareType());
            }
        });

        final Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        final View contentView = LayoutInflater.from(currentActivity).inflate(R.layout.moui_spinner_popup, null, false);
        final Window window = currentActivity.getWindow();
        final View decorView = window.getDecorView();
        final int measuredWidth = decorView.getMeasuredWidth();
        popupWindow = new PopupWindow(contentView, measuredWidth / 2, LayoutParams.WRAP_CONTENT);
        popupWindow.setOutsideTouchable(false);
        popupWindow.setFocusable(true);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public void onDismiss() {

            }
        });
        initSelectedView(context);
        final RecyclerView listView = contentView.findViewById(R.id.popup_list);
        listView.setLayoutManager(new LinearLayoutManager(context));
        listView.setAdapter(mAdapter);
        listView.addItemDecoration(new MoDividerItemDecoration(currentActivity, VERTICAL));
    }

    private void initSelectedView(Context context) {
        selectedView = LayoutInflater.from(context).inflate(R.layout.spinner_selected_view, this, true);
        mSpinnerIcon = selectedView.findViewById(R.id.spinner_icon);
        mTypeIcon = selectedView.findViewById(R.id.share_type_icon);
        mTypeTextView = selectedView.findViewById(R.id.share_type_des);
        mSpinnerIcon.setBackgroundResource(R.drawable.ic_spinner_up_down);
        selectedView.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                popupWindow.showAsDropDown(selectedView);
            }
        });
        mTextImageData = mAdapter.getSelectedItemData();
        updateSelectedView();
    }

    private void updateSelectedView() {
        if (mAdapter == null || mTextImageData == null) {
            return;
        }
        mTypeIcon.setBackgroundResource(mTextImageData.getImgResId());
        mTypeTextView.setText(mTextImageData.getTitle());
    }

    public int getShareType() {
        if (mTextImageData == null) {
            return TYPE_TXT;
        }
        return mTextImageData.getShareType();
    }

    public void setOnDataSelectChange(MoSpinnerSelectedInterface selectedInterface) {
        this.mSelectedInterface = selectedInterface;
    }

    public static interface MoSpinnerSelectedInterface {
        /**
         * 分享类型change
         * @param shareType 分享类型
         */
        void onChange(int shareType);
    }
}
