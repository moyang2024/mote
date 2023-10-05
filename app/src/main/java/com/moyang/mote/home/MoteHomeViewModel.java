package com.moyang.mote.home;

import static com.moyang.mote.commons.FolderConstants.FOLDER_ALL_UUID;
import static com.moyang.mote.commons.FolderConstants.FOLDER_DELETED_UUID;

import android.annotation.SuppressLint;
import android.text.TextUtils;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

import com.moyang.commons.async.ThreadManager;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseViewModel;
import com.moyang.mote.commons.bean.ObservableData;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.db.repository.NoteRepository;
import com.moyang.mote.home.sort.MoSortComparator;
import com.moyang.mote.utils.MoUtils;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import io.reactivex.rxjava3.annotations.NonNull;

/**
 * @author moyang
 */
public class MoteHomeViewModel extends BaseViewModel {

    private MutableLiveData<String> mSearchText;

    private final MutableLiveData<FolderBean> mFolder;

    private final MutableLiveData<NoteBean> mSelectedItem;

    private MutableLiveData<List<NoteBean>> mHomeNoteList;

    private final MutableLiveData<String> mStoreUrl;

    private final NoteRepository mNoteRepository;

    private final MutableLiveData<Boolean> mMultiSelectedState;

    private final ObservableData<String> mListTitle;

    public MoteHomeViewModel() {
        mHomeNoteList = new MutableLiveData<>();
        mNoteRepository = new NoteRepository();
        mFolder = new MutableLiveData<>();
        mStoreUrl = new MutableLiveData<>();
        mSelectedItem = new MutableLiveData<>();
        mMultiSelectedState = new MutableLiveData<>(false);
        mListTitle = new ObservableData<>(getFolderName());
    }

    /**
     * 设置数据
     * @param list 列表
     */
    public void setDataList(List<NoteBean> list) {
        mHomeNoteList.setValue(list);
    }

    /**
     * 获取笔记列表数据
     * @return 笔记列表数据
     */
    public LiveData<List<NoteBean>> getNoteList() {
        return mHomeNoteList;
    }

    public MutableLiveData<NoteBean> getSelectedItem() {
        return mSelectedItem;
    }

    /**
     * 查询数据
     */
    public void loadData() {
        final String folderUuidValue = getFolderUuid();
        if (TextUtils.equals(folderUuidValue, FOLDER_ALL_UUID)) {
            mHomeNoteList = (MutableLiveData<List<NoteBean>>) mNoteRepository.getAllNote();
            return;
        }
        if (TextUtils.equals(folderUuidValue, FOLDER_DELETED_UUID)) {
            mHomeNoteList = (MutableLiveData<List<NoteBean>>) mNoteRepository.getRecentDeletedNote();
            return;
        }
        mHomeNoteList = (MutableLiveData<List<NoteBean>>) mNoteRepository.getNoteListByFolderUuid(folderUuidValue);
    }

    /**
     * 删除数据
     */
    public void deleteNoteByUuid(String noteUuid) {
        ThreadManager.getInstance().execute(new Runnable() {
            @Override
            public void run() {
                mNoteRepository.updateNoteDeletedByUuid(noteUuid);
            }
        });
    }

    public ObservableData<String> getListTitle() {
        return mListTitle;
    }

    public String getFolderName() {
        final FolderBean folderValue = mFolder.getValue();
        return folderValue == null ? MoUtils.getString(R.string.default_folder_all) : folderValue.name;
    }

    public String getFolderUuid() {
        final FolderBean folderValue = mFolder.getValue();
        return folderValue == null ? FOLDER_ALL_UUID : folderValue.uuid;
    }

    public FolderBean getCurrentFolder() {
        return mFolder.getValue();
    }

    public void setFolderInfo(FolderBean folderBean) {
        mFolder.setValue(folderBean);
        if (Boolean.FALSE.equals(mMultiSelectedState.getValue())) {
            mListTitle.setObj(getFolderName());
        }
    }

    public MutableLiveData<String> getStoreUrl() {
        return mStoreUrl;
    }

    public void initObserver(@NonNull LifecycleOwner viewLifecycleOwner) {
        mFolder.observe(viewLifecycleOwner, new Observer<>() {
            @Override
            public void onChanged(FolderBean folderBean) {
                // 我们认为一定不是多选状态
                if (Boolean.FALSE.equals(mMultiSelectedState.getValue())) {
                    mListTitle.setObj(getFolderName());
                }
            }
        });
    }

    public MutableLiveData<Boolean> getSelectedState() {
        return mMultiSelectedState;
    }

    public void setSelectedState(boolean selectedState) {
        this.mMultiSelectedState.setValue(selectedState);
    }

    public void setListTitleBySelectInfo(boolean isCheckState, int size) {
        if (!isCheckState) {
            mListTitle.setObj(getFolderName());
            return;
        }
        if (size == 0) {
            String listTitle = MoActivityManager.getInstance().getCurrentActivity().getString(R.string.uncheck_anyone);
            mListTitle.setObj(listTitle);
        } else {
            String listTitle = MoActivityManager.getInstance().getCurrentActivity().getString(R.string.check_some);
            @SuppressLint({"StringFormatInvalid", "LocalSuppress"})
            final String format = String.format(Locale.ROOT, listTitle, size);
            mListTitle.setObj(format);
        }
    }

    public List<NoteListItem> sortNoteList(List<NoteListItem> noteListItemList) {
        return noteListItemList.stream().sorted(new MoSortComparator(null)).collect(Collectors.toList());
    }
}