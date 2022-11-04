package com.moyang.mote.home;

import android.content.Context;
import android.util.Log;
import android.view.View;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.moyang.mote.BR;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.commons.CommonAdapter;
import com.moyang.mote.databinding.FragmentMoteHomeBinding;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.edit.MoteEditActivity;

import java.util.List;

/**
 * @author moyang
 */
public class MoteHomeFragment extends BaseFragment<FragmentMoteHomeBinding, MoteHomeViewModel> {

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
                root.findViewById(R.id.note_item).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mProxyClick.showNote(itemData);
                    }
                });
            }
        };
        mDataBinding.recyclerNoteList.setAdapter(commonAdapter);
        mDataBinding.recyclerNoteList.setLayoutManager(new LinearLayoutManager(getContext()));

        mViewModel.getNoteList().observe(this, new Observer<List<NoteBean>>() {
            @Override
            public void onChanged(List<NoteBean> list) {
                Log.i("moyang99", "getNoteList observe onChanged");
                commonAdapter.onItemDataChanged(list);
            }
        });
    }

    public class ProxyClick {

        private final Context mContext;

        public ProxyClick(Context context) {
            mContext = context;
        }

        public void addNewNote() {
            MoteEditActivity.start(mContext);
            Log.i("moyang99", "addNewNote");
        }

        public void showNote(NoteBean itemData) {
            Log.i("moyang99", "showNote");
            MoteEditActivity.start(mContext, itemData.id);
        }

    }
}