package com.moyang.mote.home;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.moyang.mote.BR;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.commons.CommonViewHolder;
import com.moyang.mote.databinding.FragmentMoteHomeBinding;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.edit.MoteEditActivity;
import com.moyang.mote.home.notelist.MoteListAdapter;
import com.moyang.mote.ui.SwipeItemLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * @author moyang
 */
public class MoteHomeFragment extends BaseFragment<FragmentMoteHomeBinding, MoteHomeViewModel> {

    private static final String TAG = "MoteHomeFragment";
    private ProxyClick mProxyClick;

    /**
     * 初始化实例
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
        mProxyClick = new ProxyClick(getContext());
    }

    @Override
    protected void bindViewModel() {
        mDataBinding.setViewModel(mViewModel);
        mDataBinding.setClick(mProxyClick);
    }

    @Override
    protected void init() {
        mViewModel.loadData();
        initRecyclerView();
    }

    private void initRecyclerView() {

        MoteListAdapter<NoteListItem> moteListAdapter = new MoteListAdapter<>(R.layout.mo_note_list_item, BR.NoteItem){
            @Override
            public void addListener(@NonNull View root, @NonNull NoteListItem itemData, int position) {
                SwipeItemLayout listItemContainer = root.findViewById(R.id.note_item_container);
                // listItemContainer 不能设置事件监听
                LinearLayout linearLayout = listItemContainer.findViewById(R.id.note_item);
                linearLayout.setOnClickListener(listener -> {
                    // 如果有侧滑的item,则关闭侧滑的item
                    if (this.hasSwipedItem()) {
                        this.closeSwipedItem();
                    } else {
                        mProxyClick.showNote(itemData);
                    }
                });
                ImageView delete = listItemContainer.findViewById(R.id.delete_note_item);
                delete.setOnClickListener(listener -> {
                    mViewModel.deleteNoteById(itemData.id);
                });
                ImageView share = listItemContainer.findViewById(R.id.share_note_item);
                share.setOnClickListener(listener -> {
                    Toast.makeText(getContext(), R.string.not_support_the_function, Toast.LENGTH_LONG).show();
                });
                ImageView fold = listItemContainer.findViewById(R.id.fold_note_item);
                fold.setOnClickListener(listener -> {
                    Toast.makeText(getContext(), R.string.not_support_the_function, Toast.LENGTH_LONG).show();
                });
                ImageView top = listItemContainer.findViewById(R.id.top_note_item);
                top.setOnClickListener(listener -> {
                    Toast.makeText(getContext(), R.string.not_support_the_function, Toast.LENGTH_LONG).show();
                });
            }
        };
        mDataBinding.recyclerNoteList.setAdapter(moteListAdapter);
        mDataBinding.recyclerNoteList.setLayoutManager(new LinearLayoutManager(getContext()));
        // 监听数据库变化,更新笔记列表
        mViewModel.getNoteList().observe(getViewLifecycleOwner(), list -> {
            Log.i(TAG, "getNoteList observe onChanged");
            List<NoteListItem> noteListItemList = new ArrayList<>();
            for (NoteBean listItem : list) {
                NoteListItem noteListItem = new NoteListItem();
                noteListItem.buildFromNote(listItem);
                noteListItemList.add(noteListItem);
            }
            moteListAdapter.onItemDataChanged(noteListItemList);
            // addSwipeListener(commonAdapter, list);
        });
    }

    private void addSwipeListener(RecyclerView.Adapter<CommonViewHolder> commonAdapter, List<?> mDataList) {

    }

    public class ProxyClick {

        private final Context mContext;

        public ProxyClick(Context context) {
            mContext = context;
        }

        public void addNewNote() {
            Log.i(TAG, "addNewNote");
            MoteEditActivity.start(mContext);
        }

        public void showNote(NoteBean itemData) {
            Log.i(TAG, "showNote");
            MoteEditActivity.start(mContext, itemData.uuid);
        }

    }
}