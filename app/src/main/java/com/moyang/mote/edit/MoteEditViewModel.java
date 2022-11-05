package com.moyang.mote.edit;

import android.text.TextUtils;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.moyang.commons.async.MoAsyncTask;
import com.moyang.commons.async.ThreadManager;
import com.moyang.mote.base.BaseViewModel;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.repository.NoteRepository;
import com.moyang.mote.utils.JsUtils;

import java.util.Optional;

/**
 * @author moyang
 */
public class MoteEditViewModel extends BaseViewModel {

    private static final String TAG = "MoteEditViewModel";
    private MutableLiveData<NoteBean> noteLiveData;

    private final NoteRepository mNoteRepository;

    public MoteEditViewModel() {
        noteLiveData = new MutableLiveData<>();
        mNoteRepository = new NoteRepository();
    }

    /**
     * 获取笔记列表数据
     * @return 笔记列表数据
     */
    public LiveData<NoteBean> getNoteLiveData() {
        return noteLiveData;
    }

    public void loadNoteById(long noteId) {
        Log.i(TAG, "loadNoteById");
        noteLiveData = (MutableLiveData<NoteBean>) mNoteRepository.getNoteById(noteId);
    }

    public void saveNoteWithExit(String json) {
        final NoteBean noteBean = JsUtils.buildNoteData(json);
        if (TextUtils.isEmpty(noteBean.htmlContent)) {
            return;
        }
        ThreadManager.getInstance().enqueue(new MoAsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackground(Void... voids) {
                noteBean.title = "笔记标题 --" + noteBean.htmlContent;
                noteBean.foldId = 0;
                noteBean.foldName = "全部笔记";
                noteBean.noteType = "";
                noteBean.createNewNote();
                mNoteRepository.insertOrReplaceNote(noteBean);
                return null;
            }

            @Override
            protected void onPostExecute(Void unused) {
                MoActivityManager.getInstance().getCurrentActivity().finish();
            }
        });
    }

    public String getNoteHtmlContent() {
        NoteBean value = noteLiveData.getValue();
        return Optional.ofNullable(value).isPresent() ? value.htmlContent : "";
    }
}