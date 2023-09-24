package com.moyang.mote.home.folder;

import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.moyang.mote.BR;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.databinding.FragmentMoteFolderBinding;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.FolderItem;
import com.moyang.mote.home.MoteHomeActivity;
import com.moyang.mote.ui.DialogClickListener;
import com.moyang.mote.ui.MoDialogUseCase;
import com.moyang.mote.utils.MoUtils;
import com.moyang.mote.utils.ScreenUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/23 21:59
 */
public class MoteFolderFragment extends BaseFragment<FragmentMoteFolderBinding, FolderViewModel> {

    private static final String TAG = "MoteFolderFragment";

    /**
     * 初始化实例
     *
     * @return 新实例
     */
    public static MoteFolderFragment newInstance() {
        return new MoteFolderFragment();
    }

    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_mote_folder;
    }

    @Override
    protected void initViewModel() {
        mViewModel = new ViewModelProvider(this).get(FolderViewModel.class);

    }

    @Override
    protected void bindViewModel() {
        mDataBinding.setViewModel(mViewModel);
    }

    @Override
    protected void init() {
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
        mViewModel.loadData();
        initRecyclerView();
        initClickEvent();
    }

    private void initClickEvent() {
        mDataBinding.newFolder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String defaultNewFolderName = getNextDefaultFolder();
                MoDialogUseCase.showCreateFolderDialog(getContext(), new DialogClickListener() {
                    @Override
                    public void onOk() {
                        DialogClickListener.super.onOk();
                    }

                    @Override
                    public void onCancel() {
                        DialogClickListener.super.onCancel();
                    }
                }, defaultNewFolderName);
            }
        });
    }

    private String getNextDefaultFolder() {
        return MoUtils.getString(R.string.add_new_folder);
    }

    private void initRecyclerView() {
        FolderListAdapter<FolderItem> folderListAdapter = new FolderListAdapter<>(R.layout.folder_list_item, BR.folderItem) {

            @Override
            public void addListener(View root, FolderItem itemData, int position) {
                final LinearLayout linearLayout = root.findViewById(R.id.folder_item);
                linearLayout.setOnClickListener(v -> onFolderItemClick(this, itemData, position));
                linearLayout.setOnLongClickListener(v -> true);
            }
        };
        mDataBinding.recyclerNoteList.setAdapter(folderListAdapter);
        mDataBinding.recyclerNoteList.setLayoutManager(new LinearLayoutManager(getContext()));
        mDataBinding.recyclerNoteList.addItemDecoration(new
                FolderListAdapter.FolderItemDecoration(requireActivity(), DividerItemDecoration.VERTICAL));
        // 1. 监听文件夹列表数据库变化
        addFolderListObserver(folderListAdapter);

    }

    private void onFolderItemClick(FolderListAdapter<FolderItem> folderListAdapter, FolderItem itemData, int position) {
        if (!ScreenUtils.isPad(requireActivity())) {
            MoteHomeActivity.start(requireActivity(), itemData.uuid, itemData.name);
        }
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
            // 添加全部笔记
            final FolderBean folderAll = FolderBean.buildDefaultFolderAll();
            FolderItem folderItem = new FolderItem();
            folderItem.syncFolder(folderAll);
            folderItemList.add(0, folderItem);
            folderListAdapter.onItemDataChanged(folderItemList);
        });
    }
}
