package com.moyang.mote.home;

import static com.moyang.commons.constant.Constants.IntentKey.FOLDER_NAME;
import static com.moyang.commons.constant.Constants.IntentKey.FOLDER_UUID;
import static com.moyang.mote.commons.FolderConstants.FOLDER_ALL_UUID;
import static com.moyang.mote.commons.ItemConstants.ITEM_TYPE_STORE;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.appbar.AppBarLayout;
import com.moyang.commons.rxjava.MoObserver;
import com.moyang.mote.BR;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.business.collect.CollectManager;
import com.moyang.mote.databinding.FragmentMoteHomeBinding;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.edit.MoteEditActivity;
import com.moyang.mote.home.folder.MoteFolderActivity;
import com.moyang.mote.home.notelist.MoteListAdapter;
import com.moyang.mote.home.notelist.MoteListRxManager;
import com.moyang.mote.home.notelist.select.MoBottomMenuBar;
import com.moyang.mote.ui.DialogDataListener;
import com.moyang.mote.ui.MoDialogUseCase;
import com.moyang.mote.ui.main.MoCoordinatorToolBar;
import com.moyang.mote.utils.ClipBoardUtils;
import com.moyang.mote.utils.MoUtils;
import com.moyang.mote.utils.ScreenUtils;
import com.moyang.moui.widgets.SwipeItemLayout;

import org.apache.commons.collections4.CollectionUtils;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;

/**
 * @author moyang
 */
public class MoteHomeFragment extends BaseFragment<FragmentMoteHomeBinding, MoteHomeViewModel> {

    private static final String TAG = "MoteHomeFragment";
    private ProxyClick mProxyClick;
    private DataChangeCallBack mDataChangeCallBack;
    MoteListAdapter<NoteListItem> mMoteListAdapter;

    /**
     * 初始化实例
     *
     * @return 新实例
     */
    public static MoteHomeFragment newInstance() {
        return new MoteHomeFragment();
    }

    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_mote_home;
    }

    @Override
    protected void initViewModel() {
        mViewModel = new ViewModelProvider(this).get(MoteHomeViewModel.class);
        mProxyClick = new ProxyClick(requireActivity());
    }

    @Override
    protected void bindViewModel() {
        mDataBinding.setViewModel(mViewModel);
        mDataBinding.setClick(mProxyClick);
    }

    @Override
    protected void handleIntent(Intent activityIntent) {
        super.handleIntent(activityIntent);
    }

    @Override
    protected void handleArguments(Bundle args) {
        super.handleArguments(args);
        // 获取文件夹Uuid和文件夹名
        String folderUuid = args.getString(FOLDER_UUID, FOLDER_ALL_UUID);
        String folderName = args.getString(FOLDER_NAME, MoUtils.getString(R.string.default_folder_all));
        mViewModel.setFolderInfo(folderUuid, folderName);
    }

    @Override
    protected void init() {
        mViewModel.loadData();
        initAppBarLayout();
        initFolder();
        initRecyclerView();
        mViewModel.initObserver(getViewLifecycleOwner());
    }

    @Override
    public void onStop() {
        super.onStop();
        if (mMoteListAdapter != null) {
            mMoteListAdapter.closeSwipedItem();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        // 读取剪切板数据
        // mDataBinding.recyclerNoteList.post(this::getStoreUrl);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        CollectManager.doDestroy();
    }

    private void getStoreUrl() {
        String plainText = ClipBoardUtils.getClipboardPlainText();
        if (plainText != null) {
            Matcher matcher = Patterns.WEB_URL.matcher(plainText);
            String value = mViewModel.getStoreUrl().getValue();
            if (matcher.find() && !TextUtils.equals(value, matcher.group())) {
                mViewModel.getStoreUrl().setValue(matcher.group());
            }
        }
    }

    private void initAppBarLayout() {
        mDataBinding.appbarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                if (Math.abs(verticalOffset) >= appBarLayout.getTotalScrollRange()) {
                    mDataBinding.toolbarLayout.coordinatorToolbar.setFolderTitle(View.VISIBLE);
                    mDataBinding.listTitle.setVisibility(View.INVISIBLE);
                }
                if (verticalOffset == 0) {
                    mDataBinding.listTitle.setVisibility(View.VISIBLE);
                    mDataBinding.toolbarLayout.coordinatorToolbar.setFolderTitle(View.INVISIBLE);
                }
            }
        });
        MoCoordinatorToolBar toolbar = mDataBinding.toolbarLayout.coordinatorToolbar;
        toolbar.setToolBarListener(new MoCoordinatorToolBar.ToolBarListener() {
            @Override
            public void back() {
                if (mProxyClick != null) {
                    mProxyClick.backToFolderListActivity();
                }
            }

            @Override
            public void quit() {
                mViewModel.setSelectedState(false);
            }
        });
    }


    private void initFolder() {
        TextView folderTitle = mDataBinding.listTitle;
    }

    private void initRecyclerView() {
        mMoteListAdapter = new MoteListAdapter<>(R.layout.mo_note_list_item, BR.NoteItem) {
            @Override
            public void addListener(@NonNull View root, @NonNull NoteListItem itemData, int position) {
                if (itemData.isNormalType()) {
                    SwipeItemLayout listItemContainer = root.findViewById(R.id.note_item_container);
                    // listItemContainer 不能设置事件监听
                    LinearLayout linearLayout = listItemContainer.findViewById(R.id.note_item);
                    onNoteItemLongClick(this, linearLayout, itemData);
                    onNoteItemClick(this, linearLayout, itemData, position);
                    onNoteItemSwipeMenuClick(listItemContainer, itemData);
                } else if (itemData.isStoreType()) {
                    onStoreItemClick(this, root, itemData);
                }
            }
        };
        mDataBinding.recyclerNoteList.setAdapter(mMoteListAdapter);
        mDataBinding.recyclerNoteList.setLayoutManager(new LinearLayoutManager(getContext()));
        // 设置长按拖拽
//        MoItemTouchCallBack touchCallBack = new MoItemTouchCallBack();
//        touchCallBack.setOnItemTouchListener(moteListAdapter);
//        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(touchCallBack);
//        itemTouchHelper.attachToRecyclerView(mDataBinding.recyclerNoteList);
        // 1. 监听笔记列表数据库变化
        addNoteListObserver(mMoteListAdapter);
        // 2. 监听收藏的连接变化(剪切板)
        addStoreUrlObserver(mMoteListAdapter);
        if (ScreenUtils.isPad(requireContext())) {
            initPadList();
        }
        addSelectedStateObserver(mMoteListAdapter);
    }

    private void addSelectedStateObserver(MoteListAdapter<NoteListItem> moteListAdapter) {
        mViewModel.getSelectedState().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean checkState) {
                if (!checkState) {
                    moteListAdapter.quitCheckState();
                }
                // 工具条进入多选状态
                mDataBinding.toolbarLayout.coordinatorToolbar.onMultiSelectStateChange(checkState);
                // 侧滑禁止 @link {setEnableSwipe}
                // 搜索框透明度降低，并且不可点击
                mDataBinding.moSearchEdittext.setEnableState(!checkState);
                // 新建按钮隐藏
                mDataBinding.fabAddNote.setVisibility(checkState ? View.GONE : View.VISIBLE);
                // 底部菜单展示
                if (mDataChangeCallBack != null) {
                    mDataChangeCallBack.onSelectSetChange(checkState);
                }
                mDataBinding.moListBottomMenu.setVisibility(checkState ? View.VISIBLE : View.GONE);
                mDataBinding.moListBottomMenu.initByCheckState(checkState, new MoBottomMenuBar.ListBottomMenuListener() {
                    @Override
                    public void onClickSelectAll(boolean selectAll) {
                        moteListAdapter.selectAllOrNone(selectAll);
                    }

                    @Override
                    public void quitSelect() {
                        mViewModel.setSelectedState(false);
                    }
                });
            }
        });
    }

    private void onNoteItemSwipeMenuClick(SwipeItemLayout listItemContainer,@NonNull NoteListItem itemData) {
        ImageView delete = listItemContainer.findViewById(R.id.delete_note_item);
        delete.setOnClickListener(listener -> {
            MoDialogUseCase.showConfirmDialog(getContext(), new DialogDataListener() {
                @Override
                public void onOk() {
                    listItemContainer.smoothCloseMenu();
                    // ok
                    mViewModel.deleteNoteByUuid(itemData.uuid);
                }

                @Override
                public void onCancel() {
                    listItemContainer.smoothCloseMenu();
                }

                @Override
                public String getDialogTitle() {
                    return MoUtils.getString(R.string.delete_note_tip);
                }
            });
        });
        ImageView share = listItemContainer.findViewById(R.id.share_note_item);
        share.setOnClickListener(listener -> {
            MoDialogUseCase.showShareDialog(getContext(), itemData, new DialogDataListener() {
                @Override
                public void onOk() {
                    listItemContainer.smoothCloseMenu();
                }

                @Override
                public void onCancel() {
                    listItemContainer.smoothCloseMenu();
                }
            });
        });
        ImageView fold = listItemContainer.findViewById(R.id.fold_note_item);
        fold.setOnClickListener(listener -> {
            Toast.makeText(getContext(), R.string.not_support_the_function, Toast.LENGTH_LONG).show();
        });
        ImageView top = listItemContainer.findViewById(R.id.top_note_item);
        top.setOnClickListener(listener -> {
            MoteListRxManager.markTop(new HashSet<>(Collections.singleton(itemData.uuid)), !itemData.isTop(), new MoObserver<>() {
                @Override
                public void onNext(Object o) {
                    listItemContainer.smoothCloseMenu();
                }
            });
        });
    }

    private void initPadList() {
        mViewModel.getSelectedItem().observe(getViewLifecycleOwner(), new Observer<NoteBean>() {
            @Override
            public void onChanged(@NonNull NoteBean item) {
                Log.i(TAG, "getSelectedItem onChanged item.uuid == " + item.uuid);
                if (mDataChangeCallBack != null) {
                    mDataChangeCallBack.onSelectedNoteChange(item.uuid);
                }
            }
        });
    }

    private void onStoreItemClick(MoteListAdapter<NoteListItem> noteListAdapter, @NonNull View root, @NonNull NoteListItem itemData) {
        Button btnStore = root.findViewById(R.id.go_store);
        Button btnCancel = root.findViewById(R.id.cancel_store);
        btnCancel.setOnClickListener(v -> {
            Log.i(TAG, "cancel store.");
            mViewModel.getStoreUrl().setValue("");
        });
        btnStore.setOnClickListener(v -> {
            Log.i(TAG, "start store...");
            CollectManager.startCollect(itemData.getStoreUrl());
        });
    }


    private void onNoteItemLongClick(MoteListAdapter<NoteListItem> moteListAdapter, LinearLayout noteItemView , @NonNull NoteListItem itemData) {
        noteItemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                mViewModel.setSelectedState(true);
                addSelectChangeObserver(moteListAdapter);
                return moteListAdapter.toCheckState(itemData);
            }
        });
    }

    private void addSelectChangeObserver(MoteListAdapter<NoteListItem> moteListAdapter) {
        moteListAdapter.setSelectListener(new MoteListAdapter.SelectListener() {
            @Override
            public void onSelectedChange(HashSet<NoteListItem> selectedSet, boolean isSelectAll) {
                int size = selectedSet == null ? 0 : selectedSet.size();
                Log.i(TAG, "getSelectedSetLiveData " + size);
                // 更新list title
                mViewModel.setListTitleBySelectInfo(moteListAdapter.isCheckState(), size);
                mDataBinding.moListBottomMenu.onSelectDataSetChange(selectedSet, isSelectAll);
            }
        });
    }

    private void onNoteItemClick(MoteListAdapter<NoteListItem> moteListAdapter, LinearLayout noteItemView , @NonNull NoteListItem itemData, int position) {
        if (noteItemView == null) {
            Log.w(TAG, "noteItemView is null");
            return;
        }
        noteItemView.setOnClickListener(listener -> {
            // 如果有侧滑的item,则关闭侧滑的item
            if (moteListAdapter.hasSwipedItem()) {
                moteListAdapter.closeSwipedItem();
            } else {
                if (moteListAdapter.isCheckState()) {
                    moteListAdapter.toggleSelect(itemData, position);
                    return;
                }
                if (ScreenUtils.isPad(requireContext())) {
                    // 选中新的
                    moteListAdapter.onSelectedPosChange(position);
                    mViewModel.getSelectedItem().setValue(itemData);
                    return;
                }
                mProxyClick.showNote(itemData, mViewModel.getFolderUuid(), mViewModel.getFolderName());
            }
        });
    }

    private void addStoreUrlObserver(MoteListAdapter<NoteListItem> moteListAdapter) {
        mViewModel.getStoreUrl().observe(getViewLifecycleOwner(), url -> {
            Log.i(TAG, "getStoreUrl observe onChanged " + url + " is " + MoUtils.isAvailableUrl(url));
            List<NoteListItem> list = moteListAdapter.getDataList();
            if (MoUtils.isAvailableUrl(url)) {
                if (CollectionUtils.isEmpty(list)) {
                    list = new ArrayList<>();
                } else {
                    NoteListItem firstItem = list.get(0);
                    if (firstItem.isStoreType()) {
                        list.remove(0);
                    }
                }
                NoteListItem storeItem = new NoteListItem();
                storeItem.setStoreUrl(url);
                storeItem.setItemType(ITEM_TYPE_STORE);
                list.add(0, storeItem);
            } else {
                if (CollectionUtils.isNotEmpty(list)) {
                    int index = getStoreTypeIndex(list);
                    if (index >= 0) {
                        list.remove(index);
                    }
                }
            }
            moteListAdapter.onItemDataChanged(list);
        });
    }

    private int getStoreTypeIndex(List<NoteListItem> list) {
        int index = -1;
        if (CollectionUtils.isEmpty(list)) {
            return index;
        }
        for (int i = 0; i < list.size(); i++) {
            NoteListItem item = list.get(i);
            if (item != null && item.isStoreType()) {
                return i;
            }
        }
        return index;
    }

    private void addNoteListObserver(MoteListAdapter<NoteListItem> moteListAdapter) {
        // 监听数据库变化,更新笔记列表
        mViewModel.getNoteList().observe(getViewLifecycleOwner(), list -> {
            Log.i(TAG, "getNoteList observe onChanged");
            showEmptyView(CollectionUtils.isEmpty(list));
            List<NoteListItem> noteListItemList = new ArrayList<>();
            for (NoteBean listItem : list) {
                NoteListItem noteListItem = new NoteListItem();
                noteListItem.buildFromNote(listItem);
                noteListItemList.add(noteListItem);
            }
            noteListItemList = mViewModel.sortNoteList(noteListItemList);
            moteListAdapter.onItemDataChanged(noteListItemList);
            MutableLiveData<NoteBean> selectedItem = mViewModel.getSelectedItem();
            if (selectedItem.getValue() == null && CollectionUtils.isNotEmpty(list)) {
                selectedItem.setValue(CollectionUtils.isEmpty(list) ? null : list.get(0));
            }
            // addSwipeListener(commonAdapter, list);
        });
    }

    private void showEmptyView(boolean empty) {
        mDataBinding.recyclerNoteList.setVisibility(!empty ? View.VISIBLE : View.GONE);
        mDataBinding.emptyView.setVisibility(empty ? View.VISIBLE : View.GONE);
    }

    /**
     * 设置change back回调
     * @param callBack 回调函数
     */
    public void setDataChangeCallBack(DataChangeCallBack callBack) {
        mDataChangeCallBack = callBack;
    }

    public static class ProxyClick {

        @NonNull
        private final WeakReference<Activity> mActivityRef;

        public ProxyClick(Activity activity) {
            mActivityRef = new WeakReference<>(activity);
        }

        public void addNewNote(String folderUuid, String folderName) {
            Log.i(TAG, "addNewNote");
            MoteEditActivity.start(mActivityRef.get(), folderUuid, folderName);
        }

        public void showNote(NoteBean itemData, String folderUuid, String folderName) {
            Log.i(TAG, "showNote");
            MoteEditActivity.start(mActivityRef.get(), itemData.uuid, folderUuid, folderName);
        }

        public void backToFolderListActivity() {
            Log.i(TAG, "backToFolderActivity");
            final Activity activity = mActivityRef.get();
            MoteFolderActivity.start(activity);
            if (activity != null) {
                activity.finish();
            }
        }

    }
}