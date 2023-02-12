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
import com.moyang.mote.db.modao.entity.EntityNote;
import com.moyang.mote.db.repository.NoteRepository;
import com.moyang.mote.edit.text.TextEditorViewModel;
import com.moyang.mote.utils.JsUtils;
import com.moyang.mote.utils.MoUtils;

import java.util.Optional;

/**
 * @author moyang
 */
public class MoteEditViewModel extends BaseViewModel {

    private static final String TAG = "MoteEditViewModel";

    private MutableLiveData<NoteBean> noteLiveData;

    private final NoteRepository mNoteRepository;

    private IEditCallBack mEditCallBack;

    private String mNoteUuid = "";

    private boolean mIsAddNote = false;

    private final TextEditorViewModel mTextEditorViewModel;

    public MoteEditViewModel() {
        noteLiveData = new MutableLiveData<>();
        mNoteRepository = new NoteRepository();
        mTextEditorViewModel = new TextEditorViewModel();
    }

    /**
     * 获取笔记列表数据
     * @return 笔记列表数据
     */
    public LiveData<NoteBean> getNoteLiveData() {
        return noteLiveData;
    }

    public String getNoteUuid() {
        return mNoteUuid;
    }

    public void setNoteUuid(String noteUuid) {
        this.mNoteUuid = noteUuid;
    }

    public void createNote() {
        mIsAddNote = true;
        this.mNoteUuid = MoUtils.getMoteUuid();
    }

    public void loadNoteByUuid(String noteUuid) {
        Log.i(TAG, "loadNoteById noteUuid === " + noteUuid);
        this.mNoteUuid = noteUuid;
        noteLiveData = (MutableLiveData<NoteBean>) mNoteRepository.getNoteLiveDataByUuid(noteUuid);
    }

    public void saveNoteWithExit(String json) {
        final NoteBean noteBean = JsUtils.buildNoteData(json);
        if (TextUtils.isEmpty(noteBean.htmlContent)) {
            MoActivityManager.getInstance().getCurrentActivity().finish();
            return;
        }
        ThreadManager.getInstance().enqueue(new MoAsyncTask<NoteBean, Long>(noteBean) {
            @Override
            protected Long doInBackground(NoteBean noteBean) {
                return saveNoteMainData(noteBean);
            }

            @Override
            protected void onPostExecute(Long noteId) {
                Log.i(TAG, "saveNoteWithExit finished noteId === "  + noteId);
                MoActivityManager.getInstance().getCurrentActivity().finish();
            }
        });
    }

    private Long saveNoteMainData(NoteBean noteBean) {
        NoteBean note = new NoteBean();
        if (!mIsAddNote) {
            // 更新笔记
            note = mNoteRepository.getNoteByUuid(mNoteUuid);
            note.updateNote();
        } else {
            // 新建笔记
            note.createNewNote();
        }
        note.uuid = mNoteUuid;
        note.foldId = 0;
        note.foldName = "全部笔记";
        note.noteType = "";
        note.htmlContent = noteBean.htmlContent;
        note.title = noteBean.title;
        return mNoteRepository.insertOrReplaceNote(note);
    }

    public void saveNoteWithDone(String json) {
        final NoteBean noteBean = JsUtils.buildNoteData(json);
        if (TextUtils.isEmpty(noteBean.htmlContent)) {
            return;
        }
        ThreadManager.getInstance().enqueue(new MoAsyncTask<NoteBean, Long>(noteBean) {
            @Override
            protected Long doInBackground(NoteBean noteBean) {
                return saveNoteMainData(noteBean);
            }

            @Override
            protected void onPostExecute(Long noteId) {
                Log.i(TAG, "saveNoteWithDone finished noteId === "  + noteId);
                if (mIsAddNote) {
                    mIsAddNote = false;
                    loadNoteByUuid(mNoteUuid);
                    // 新建笔记保存后第一次会刷新livedata监听
                    if (mEditCallBack != null) {
                        mEditCallBack.addNoteObserve();
                    }
                }
            }
        });
    }

    public String getNoteHtmlContent() {
        EntityNote value = noteLiveData.getValue();
        return Optional.ofNullable(value).isPresent() ? value.htmlContent : "";
    }

    public void setEditCallBack(IEditCallBack editCallBack) {
        this.mEditCallBack = editCallBack;
    }

    public TextEditorViewModel getTextEditorViewModel() {
        return mTextEditorViewModel;
    }
}