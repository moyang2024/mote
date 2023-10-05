package com.moyang.mote.home.folder;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.moyang.mote.BR;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.databinding.FragmentMoteFolderBinding;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.FolderItem;
import com.moyang.mote.edit.MoteEditActivity;
import com.moyang.mote.home.MoteHomeActivity;
import com.moyang.mote.ui.DialogDataListener;
import com.moyang.mote.ui.MoDialogUseCase;
import com.moyang.mote.utils.MoUtils;
import com.moyang.mote.utils.ScreenUtils;
import com.moyang.moui.widgets.SwipeItemLayout;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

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
        mDataBinding.newFolder.setOnClickListener(v -> {
            String defaultNewFolderName = getNextDefaultFolder();
            MoDialogUseCase.showCreateFolderDialog(getContext(), new DialogDataListener() {
                @Override
                public void onOk(String result) {
                    FolderBean folderBean = FolderBean.getNewFolder(result);
                    mViewModel.createNewFolder(folderBean);
                }

                @Override
                public boolean checkDuplicate(String newName) {
                    final LiveData<List<FolderBean>> listLiveData = mViewModel.getFolderList();
                    if (listLiveData == null || listLiveData.getValue() == null) {
                        return false;
                    }
                    final List<FolderBean> list = listLiveData.getValue();
                    return list.stream().filter(item -> TextUtils.equals(item.name, newName)).findAny().orElse(null) != null;
                }
            }, defaultNewFolderName);
        });
        mDataBinding.newMote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MoteEditActivity.start(requireActivity(), mViewModel.getDefaultFolderMine());
            }
        });
    }

    private String getNextDefaultFolder() {
        final String defaultFolder = MoUtils.getString(R.string.add_new_folder);
        final LiveData<List<FolderBean>> listLiveData = mViewModel.getFolderList();
        if (listLiveData == null || listLiveData.getValue() == null) {
            return defaultFolder;
        }
        final List<FolderBean> list = listLiveData.getValue();
        String regex = "(?<="+ defaultFolder +")\\d+";
        Pattern pat = Pattern.compile(regex);
        final Set<Integer> integerSet = list.stream().map(item -> {
            final Matcher matcher = pat.matcher(item.name);
            if (matcher.find()) {
                final String group = matcher.group();
                final int anInt = Integer.parseInt(group);
                return anInt == 0 ? -1 : anInt;
            } else if (TextUtils.equals(defaultFolder, item.name)) {
                return 0;
            } else {
                return -1;
            }
        }).collect(Collectors.toSet());
        String folderName = defaultFolder;
        int index = 0;
        do {
            if (index != 0) {
                folderName = defaultFolder + index;
            }
        } while (integerSet.contains(index++));
        return folderName;
    }

    private void initRecyclerView() {
        FolderListAdapter<FolderItem> folderListAdapter = new FolderListAdapter<>(R.layout.folder_list_item, BR.folderItem) {

            @Override
            public void addListener(View root, FolderItem itemData, int position) {
                SwipeItemLayout listItemContainer = root.findViewById(R.id.folder_item_container);
                final LinearLayout linearLayout = root.findViewById(R.id.folder_item);
                linearLayout.setOnClickListener(v -> onFolderItemClick(this, itemData, position));
                linearLayout.setOnLongClickListener(v -> true);
                onFolderItemSwipeMenuClick(listItemContainer, itemData);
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
        // 如果有侧滑的item,则关闭侧滑的item
        if (folderListAdapter.hasSwipedItem()) {
            folderListAdapter.closeSwipedItem();
        } else if (!ScreenUtils.isPad(requireActivity())) {
            MoteHomeActivity.start(requireActivity(), itemData);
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
            folderListAdapter.onItemDataChanged(folderItemList);
        });
    }

    private void onFolderItemSwipeMenuClick(SwipeItemLayout listItemContainer, @NonNull FolderItem itemData) {
        ImageView delete = listItemContainer.findViewById(R.id.delete_folder_item);
        delete.setOnClickListener(listener -> {
            if (itemData.noteCount == 0) {
                listItemContainer.smoothCloseMenu();
                mViewModel.deleteFolderByUuid(itemData.uuid);
            } else {
                MoDialogUseCase.showConfirmDialog(getContext(), new DialogDataListener() {
                    @Override
                    public void onOk() {
                        // ok
                        listItemContainer.smoothCloseMenu();
                        mViewModel.deleteFolderByUuid(itemData.uuid);
                    }

                    @Override
                    public void onCancel() {
                        listItemContainer.smoothCloseMenu();
                    }

                    @Override
                    public String getDialogTitle() {
                        return MoUtils.getString(R.string.delete_folder_tips);
                    }
                });
            }
        });

        ImageView rename = listItemContainer.findViewById(R.id.rename_item);
        rename.setOnClickListener(listener -> {
            MoDialogUseCase.showRenameFolderDialog(getContext(), new DialogDataListener() {
                @Override
                public String getDialogTitle() {
                    return MoUtils.getString(R.string.rename_folder_title);
                }

                @Override
                public void onCancel() {
                    listItemContainer.smoothCloseMenu();
                }

                @Override
                public void onOk(String result) {
                    listItemContainer.smoothCloseMenu();
                    itemData.name = result;
                    mViewModel.renameFolder(itemData);
                }

                @Override
                public boolean checkDuplicate(String newName) {
                    final LiveData<List<FolderBean>> listLiveData = mViewModel.getFolderList();
                    if (listLiveData == null || listLiveData.getValue() == null) {
                        return false;
                    }
                    final List<FolderBean> list = listLiveData.getValue();
                    return list.stream().filter(item -> TextUtils.equals(item.name, newName)).findAny().orElse(null) != null;
                }
            }, itemData.name);
        });
    }
}
