package com.moyang.mote.home.folder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.moyang.mote.BR;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;
import com.moyang.mote.databinding.ActivityMoteFolderListBinding;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.FolderItem;
import com.moyang.mote.home.notelist.MoItemTouchCallBack;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 文件夹活动
 * @author: moyang
 * @date: 2023/9/6 19:54
 */
public class MoteFolderListActivity extends BaseActivity {
    private static final String TAG = "MoteFolderListActivity";

    public static void start(Context context) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteFolderListActivity.class);
        context.startActivity(intent);
    }

    private ActivityMoteFolderListBinding mDataBinding;

    private FolderViewModel mViewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        mDataBinding = DataBindingUtil.setContentView(this, R.layout.activity_mote_folder_list);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        mViewModel = new FolderViewModel();
        mDataBinding.appbarLayout.addOnOffsetChangedListener((appBarLayout, verticalOffset) -> {
            if (Math.abs(verticalOffset) >= appBarLayout.getTotalScrollRange()) {
                mDataBinding.folderToolbarLayout.folderToolbarTitle.setVisibility(View.VISIBLE);
                mDataBinding.listTitle.setVisibility(View.INVISIBLE);
            }
            if (verticalOffset == 0) {
                mDataBinding.listTitle.setVisibility(View.VISIBLE);
                mDataBinding.folderToolbarLayout.folderToolbarTitle.setVisibility(View.INVISIBLE);
            }
        });
        super.onCreate(savedInstanceState);
    }

    @Override
    protected void handleIntent(Intent intent) {
        super.handleIntent(intent);
        mViewModel.loadData();
        initRecyclerView();
    }



    @Override
    protected boolean isNoActionBar() {
        return super.isNoActionBar();
    }

    private void initRecyclerView() {
        FolderListAdapter<FolderItem> folderListAdapter = new FolderListAdapter<>(R.layout.folder_list_item, BR.folderItem) {
        };
        mDataBinding.recyclerNoteList.setAdapter(folderListAdapter);
        mDataBinding.recyclerNoteList.setLayoutManager(new LinearLayoutManager(this));
        // 设置长按拖拽
        MoItemTouchCallBack touchCallBack = new MoItemTouchCallBack();
        touchCallBack.setOnItemTouchListener(folderListAdapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(touchCallBack);
        itemTouchHelper.attachToRecyclerView(mDataBinding.recyclerNoteList);
        // 1. 监听文件夹列表数据库变化
        addFolderListObserver(folderListAdapter);

    }

    private void addFolderListObserver(@NonNull FolderListAdapter<FolderItem> folderListAdapter) {
        // 监听数据库变化,更新笔记列表
        mViewModel.getFolderList().observe(this, list -> {
            Log.i(TAG, "getFolderList observe onChanged");
            List<FolderItem> folderItemList = new ArrayList<>();
            for (FolderBean listItem : list) {
                FolderItem folderItem = new FolderItem();
                folderItem.buildFromFolder(listItem);
                folderItemList.add(folderItem);
            }
            folderItemList = mViewModel.sortFolderList(folderItemList);
            folderListAdapter.onItemDataChanged(folderItemList);
        });
    }
}
