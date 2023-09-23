package com.moyang.mote.send;

import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_COPY;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_PRINT;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_SAVE_FILE;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moyang.mote.R;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.send.app.MoAppInfo;
import com.moyang.mote.send.app.MoGridListView;
import com.moyang.mote.send.app.ShareAppAdapter;
import com.moyang.mote.send.option.MoGroupItem;
import com.moyang.mote.send.option.MoGroupListView;
import com.moyang.mote.send.option.MoShareOption;
import com.moyang.mote.send.option.MoShareOptionAdapter;
import com.moyang.mote.send.type.MoSpinner;
import com.moyang.mote.ui.DialogClickListener;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 底部滑动面板
 * @author: moyang
 * @date: 2023/9/12 0:29
 */
public class MoBottomSheetDialog extends BottomSheetDialog {

    private static final int SHARE_PEEK_HEIGHT = 800;

    private ImageView mIcon;

    private MoSpinner mSpinner;

    private TextView mNoteTitleView;

    private MoGridListView mAppListView;

    private MoGroupListView mOptionListView;

    @NonNull
    private NoteBean mNoteData;

    private DialogClickListener mClickListener;

    public MoBottomSheetDialog(@NonNull Context context,  int theme) {
        super(context, theme);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       setContentView(R.layout.dialog_bottom_sheet_share);
        Window window = this.getWindow();
        if (window != null) {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            //设置dialog在界面中的属性
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
            //背景全透明
            window.setDimAmount(0f);
        }
        mIcon = findViewById(R.id.share_icon);
        mSpinner = findViewById(R.id.share_type_spinner);
        mNoteTitleView = findViewById(R.id.share_mote_title);
        mAppListView = findViewById(R.id.app_grid_list);
        mOptionListView = findViewById(R.id.share_option_list);
        mNoteTitleView.setText(mNoteData.title);
        mSpinner.setOnDataSelectChange(shareType -> {
            initShareAppList();
        });
        initShareAppList();
        initShareOptionList();
        final BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        initByBehavior(behavior);
    }

    private void initShareOptionList() {
        if (mOptionListView == null) {
            return;
        }
        List<MoGroupItem<MoShareOption>> groupList = new ArrayList<>();
        String optionCopy = getContext().getString(R.string.copy);
        Drawable drawableCopy = AppCompatResources.getDrawable(getContext(), R.drawable.ic_moui_copy);
        String optionLink = getContext().getString(R.string.copy_link);
        Drawable drawableLink = AppCompatResources.getDrawable(getContext(), R.drawable.ic_moui_link);
        MoShareOption copyOption = new MoShareOption(OPTION_COPY, optionCopy);
        copyOption.setOptIcon(drawableCopy);
        // MoShareOption linkOption = new MoShareOption(OPTION_LINK, optionLink);
        // linkOption.setOptIcon(drawableLink);
        MoGroupItem<MoShareOption> commonGroup = new MoGroupItem<>(0);
        commonGroup.addGroupItem(copyOption);
        // commonGroup.addGroupItem(linkOption);
        groupList.add(commonGroup);

        String optionPrint = getContext().getString(R.string.print);
        Drawable drawablePrint = AppCompatResources.getDrawable(getContext(), R.drawable.ic_moui_print);
        String optionSave = getContext().getString(R.string.save_file);
        Drawable drawableSave = AppCompatResources.getDrawable(getContext(), R.drawable.ic_moui_save);
        MoShareOption printOption = new MoShareOption(OPTION_PRINT, optionPrint);
        printOption.setOptIcon(drawablePrint);
        MoShareOption saveOption = new MoShareOption(OPTION_SAVE_FILE, optionSave);
        saveOption.setOptIcon(drawableSave);
        MoGroupItem<MoShareOption> extendGroup = new MoGroupItem<>(1);
        extendGroup.addGroupItem(printOption);
        extendGroup.addGroupItem(saveOption);
        groupList.add(extendGroup);

        MoShareOptionAdapter optionAdapter = new MoShareOptionAdapter(groupList);
        optionAdapter.setMoActionListener(item -> {
            final int shareType = mSpinner.getShareType();
            MoShareManager.shareOnOption(shareType, item.getOptId(), mNoteData);
            if (this.mClickListener != null) {
                this.mClickListener.onOk();
            }
            this.dismiss();
        });
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        mOptionListView.setLayoutManager(linearLayoutManager);
        final Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        mOptionListView.addItemDecoration(new MoShareOptionAdapter.GroupItemDecoration(currentActivity, MoShareOptionAdapter.GroupItemDecoration.VERTICAL));
        mOptionListView.setAdapter(optionAdapter);

    }

    private void initShareAppList() {
        if (mAppListView == null) {
            return;
        }
        final int shareType = mSpinner.getShareType();
        String sendIntentType = MoShareManager.getMimeType(shareType);
        // 优化数据加载速度
        List<MoAppInfo> moAppInfoList = MoShareManager.getShareApps(getContext(), sendIntentType);
        ShareAppAdapter appAdapter = new ShareAppAdapter(moAppInfoList, appInfo -> {
            MoShareManager.shareByApp(shareType, appInfo, mNoteData);
        });
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        mAppListView.setLayoutManager(linearLayoutManager);
        mAppListView.setAdapter(appAdapter);
    }

    private void initByBehavior(@NonNull BottomSheetBehavior<FrameLayout> behavior) {
        behavior.setDraggable(true);
        behavior.setPeekHeight(SHARE_PEEK_HEIGHT);
        behavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
            @Override
            public void onStateChanged(@NonNull View bottomSheet, int newState) {
                if (newState == BottomSheetBehavior.STATE_COLLAPSED) {
                    mIcon.setRotation(0);
                } else if (newState == BottomSheetBehavior.STATE_EXPANDED){
                    mIcon.setRotation(180);
                }
            }

            @Override
            public void onSlide(@NonNull View bottomSheet, float slideOffset) {
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
    }

    public void setClickListener(DialogClickListener dialogClickListener,@NonNull NoteListItem noteData) {
        this.mNoteData = noteData;
        this.mClickListener = dialogClickListener;
        this.setOnCancelListener(dialog -> {
            if (this.mClickListener != null) {
                this.mClickListener.onCancel();
            }
        });
    }
}
