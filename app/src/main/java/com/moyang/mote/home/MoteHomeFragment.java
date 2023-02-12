package com.moyang.mote.home;

import android.content.Context;
import android.util.Log;
import android.view.View;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.moyang.mote.BR;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.commons.CommonAdapter;
import com.moyang.mote.databinding.FragmentMoteHomeBinding;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.edit.MoteEditActivity;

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
        CommonAdapter<NoteBean> commonAdapter = new CommonAdapter<NoteBean>(R.layout.mo_note_list_item, BR.NoteItem) {
            @Override
            public void addListener(View root, NoteBean itemData, int position) {
                super.addListener(root, itemData, position);
                ConstraintLayout listItem = root.findViewById(R.id.note_item);
                listItem.setOnClickListener(listener -> {
                    mProxyClick.showNote(itemData);
                });
                listItem.setOnLongClickListener(v -> {
                    mViewModel.deleteNoteById(itemData.id);
                    return true;
                });
            }
        };
        mDataBinding.recyclerNoteList.setAdapter(commonAdapter);
        mDataBinding.recyclerNoteList.setLayoutManager(new LinearLayoutManager(getContext()));
        // 监听数据库变化,更新笔记列表
        mViewModel.getNoteList().observe(getViewLifecycleOwner(), list -> {
            Log.i(TAG, "getNoteList observe onChanged");
            commonAdapter.onItemDataChanged(list);
        });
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