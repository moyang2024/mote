package com.moyang.mote.edit;

import static com.moyang.commons.constant.Constants.DefaultValue.DEFAULT_NOTE_ID;

import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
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
import com.moyang.mote.utils.MsonUtils;

import java.util.Optional;

/**
 * @author moyang
 */
public class MoteEditViewModel extends BaseViewModel {

    private static final String TAG = "MoteEditViewModel";

    private MutableLiveData<NoteBean> noteLiveData;

    private final NoteRepository mNoteRepository;

    private IEditCallBack mEditCallBack;

    private long mNoteId = DEFAULT_NOTE_ID;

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



    public void loadNoteById(long noteId) {
        Log.i(TAG, "loadNoteById noteId === " + noteId);
        this.mNoteId = noteId;
        noteLiveData = (MutableLiveData<NoteBean>) mNoteRepository.getNoteLiveDataById(mNoteId);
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
                NoteBean note = new NoteBean();
                if (mNoteId != DEFAULT_NOTE_ID) {
                    // 更新笔记
                    note = mNoteRepository.getNoteById(mNoteId);
                    note.updateNote();
                } else {
                    // 新建笔记
                    note.createNewNote();
                }
                note.foldId = 0;
                note.foldName = "全部笔记";
                note.noteType = "";
                note.htmlContent = noteBean.htmlContent;
                note.title = noteBean.title;
                return mNoteRepository.insertOrReplaceNote(note);
            }

            @Override
            protected void onPostExecute(Long noteId) {
                Log.i(TAG, "saveNoteWithExit finished noteId === "  + noteId);
                MoActivityManager.getInstance().getCurrentActivity().finish();
            }
        });
    }

    public void saveNoteWithDone(String json) {
        final NoteBean noteBean = JsUtils.buildNoteData(json);
        if (TextUtils.isEmpty(noteBean.htmlContent)) {
            return;
        }
        ThreadManager.getInstance().enqueue(new MoAsyncTask<NoteBean, Long>(noteBean) {
            @Override
            protected Long doInBackground(NoteBean noteBean) {
                NoteBean note = new NoteBean();
                if (mNoteId != DEFAULT_NOTE_ID) {
                    // 更新笔记
                    note = mNoteRepository.getNoteById(mNoteId);
                    note.updateNote();
                } else {
                    // 新建笔记
                    note.createNewNote();
                }
                note.foldId = 0;
                note.foldName = "全部笔记";
                note.noteType = "";
                note.htmlContent = noteBean.htmlContent;
                note.title = noteBean.title;
                return mNoteRepository.insertOrReplaceNote(note);
            }

            @Override
            protected void onPostExecute(Long noteId) {
                Log.i(TAG, "saveNoteWithDone finished noteId === "  + noteId);
                if (mNoteId != noteId) {
                    loadNoteById(noteId);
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