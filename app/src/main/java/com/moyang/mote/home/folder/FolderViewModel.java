package com.moyang.mote.home.folder;

import static com.moyang.mote.commons.FolderConstants.FOLDER_MINE_UUID;

import android.text.TextUtils;

import androidx.lifecycle.LiveData;

import com.moyang.commons.async.MoAsyncTask;
import com.moyang.commons.async.ThreadManager;
import com.moyang.mote.base.BaseViewModel;
import com.moyang.mote.db.modao.CombineMediatorLiveData;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.repository.FolderRepository;

import java.util.List;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/21 22:39
 */
public class FolderViewModel extends BaseViewModel {

    private static final String TAG = "FolderViewModel";
    private CombineMediatorLiveData<List<FolderBean>> mFolderList;

    private final FolderRepository mFolderRepository;

    public FolderViewModel() {
        mFolderList = new CombineMediatorLiveData<>();
        mFolderRepository = new FolderRepository();
    }

    /**
     * 获取文件夹列表数据
     * @return 文件夹列表数据
     */
    public LiveData<List<FolderBean>> getFolderList() {
        return mFolderList;
    }

    public void loadData() {
        mFolderList = (CombineMediatorLiveData<List<FolderBean>>) mFolderRepository.getAllFolder();
    }

    public void renameFolder(FolderBean folderBean) {
        ThreadManager.getInstance().enqueue(new MoAsyncTask<FolderBean, Void>(folderBean) {
            @Override
            protected Void doInBackground(FolderBean folderBean) {
                mFolderRepository.renameFolder(folderBean);
                return null;
            }
        });
    }

    public void createNewFolder(FolderBean folderBean) {
        ThreadManager.getInstance().enqueue(new MoAsyncTask<FolderBean, Long>(folderBean) {
            @Override
            protected Long doInBackground(FolderBean folderBean) {
               return mFolderRepository.insertOrReplaceFolder(folderBean);
            }
        });
    }

    public void deleteFolderByUuid(String uuid) {
        ThreadManager.getInstance().enqueue(new MoAsyncTask<String, Void>(uuid) {
            @Override
            protected Void doInBackground(String folderUuid) {
                 mFolderRepository.deleteFolderByUuid(folderUuid);
                 return null;
            }
        });
    }

    public FolderBean getDefaultFolderMine() {
        final List<FolderBean> value = mFolderList.getValue();
        if (value == null) {
            return FolderBean.buildDefaultFolderMine();
        }
        return value.stream().filter(item -> item != null && TextUtils.equals(item.uuid, FOLDER_MINE_UUID))
                .findFirst().orElse(FolderBean.buildDefaultFolderMine());
    }
}
