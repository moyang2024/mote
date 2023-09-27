package com.moyang.mote.edit;

import static com.moyang.mote.commons.FolderConstants.FOLDER_ALL_UUID;
import static com.moyang.mote.commons.FolderConstants.FOLDER_MINE_UUID;

import android.text.TextUtils;
import android.util.Log;

import com.moyang.commons.async.MoAsyncTask;
import com.moyang.commons.async.ThreadManager;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseViewModel;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.db.modao.bean.FolderBean;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.repository.NoteRepository;
import com.moyang.mote.edit.text.TextEditorViewModel;
import com.moyang.mote.edit.undo.UndoRedoViewModel;
import com.moyang.mote.utils.JsUtils;
import com.moyang.mote.utils.MoUtils;

/**
 * @author moyang
 */
public class MoteEditViewModel extends BaseViewModel {

    private static final String TAG = "MoteEditViewModel";

    private NoteBean mNoteData;

    private final NoteRepository mNoteRepository;

    private IEditCallBack mEditCallBack;

    private String mNoteUuid = "";

    private FolderBean mFolder;

    private boolean mIsAddNote = false;

    private final TextEditorViewModel mTextEditorViewModel;

    private UndoRedoViewModel mUndoRedoViewModel;

    public MoteEditViewModel() {
        mNoteData = new NoteBean();
        mNoteRepository = new NoteRepository();
        mTextEditorViewModel = new TextEditorViewModel();
        mUndoRedoViewModel = new UndoRedoViewModel();
    }

    /**
     * 获取笔记列表数据
     * @return 笔记列表数据
     */
    public NoteBean getNoteData() {
        return mNoteData;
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

    public void setFolderInfo(FolderBean folderBean) {
        mFolder = folderBean;
    }

    public void loadNoteByUuid(String noteUuid) {
        Log.i(TAG, "loadNoteById noteUuid === " + noteUuid);
        this.mNoteUuid = noteUuid;
        ThreadManager.getInstance().enqueue(new MoAsyncTask<String, NoteBean>(noteUuid) {
            @Override
            protected NoteBean doInBackground(String noteUuid) {
                return mNoteRepository.getNoteByUuid(noteUuid);
            }

            @Override
            protected void onPostExecute(NoteBean bean) {
                super.onPostExecute(bean);
                mNoteData = bean;
                if (mEditCallBack != null) {
                    String jsonContent = getJsonContent(bean);
                    if (TextUtils.isEmpty(jsonContent)) {
                        mEditCallBack.renderMoEditor(getHtmlContent(bean), true);
                    } else {
                        mEditCallBack.renderMoEditor(getJsonContent(bean), false);
                    }
                }
            }
        });

    }

    public void saveNoteWithExit(String jsDataJson) {
        final NoteBean noteBean = JsUtils.buildNoteData(jsDataJson);
        if (noteBean.isEmptyContent()) {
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
        note.foldUuid = getFolderUuid();
        note.foldName = getFolderName();
        note.noteType = "";
        note.title = noteBean.title;
        note.plainText = noteBean.plainText;
        note.jsonContent = noteBean.jsonContent;
        note.htmlContent = noteBean.htmlContent;
        note.textCount = noteBean.textCount;
        note.imageCount = noteBean.imageCount;
        note.checkListCount = noteBean.checkListCount;
        return mNoteRepository.insertOrReplaceNote(note);
    }

    public void saveNoteWithDone(String jsDataJson) {
        final NoteBean noteBean = JsUtils.buildNoteData(jsDataJson);
        if (noteBean.isEmptyContent()) {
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
                }
            }
        });
    }

    private String getJsonContent(NoteBean noteBean) {
        return noteBean == null ? "" : noteBean.jsonContent;
    }

    private String getHtmlContent(NoteBean noteBean) {
        return noteBean == null ? "" : noteBean.htmlContent;
    }

    public void setEditCallBack(IEditCallBack editCallBack) {
        this.mEditCallBack = editCallBack;
    }

    public TextEditorViewModel getTextEditorViewModel() {
        return mTextEditorViewModel;
    }

    public UndoRedoViewModel getUndoRedoViewModel() {
        return mUndoRedoViewModel;
    }

    public String getFolderUuid() {
        if (mFolder == null || TextUtils.isEmpty(mFolder.uuid) || TextUtils.equals(mFolder.uuid, FOLDER_ALL_UUID)) {
            return FOLDER_MINE_UUID;
        }
        return mFolder.uuid;
    }

    public String getFolderName() {
        if (mFolder == null || TextUtils.isEmpty(mFolder.uuid) || TextUtils.equals(mFolder.uuid, FOLDER_ALL_UUID)) {
            return MoUtils.getString(R.string.default_folder_mine);
        }
        return mFolder.name;
    }
}