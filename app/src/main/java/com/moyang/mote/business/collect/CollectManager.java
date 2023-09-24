package com.moyang.mote.business.collect;

import static com.moyang.mote.commons.FolderConstants.FOLDER_MINE_UUID;

import android.util.Log;

import com.moyang.mote.MoteApplication;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.db.repository.NoteRepository;
import com.moyang.mote.utils.MoUtils;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/2/17 0:30
 */
public class CollectManager {

    private static CollectWebView mCollectWebView;

    private static final String COLLECT_SCRIPT = "";

    private static NoteRepository mNoteRepository;

    public static void startCollect(String url) {
        if (mCollectWebView == null) {
            mCollectWebView = new CollectWebView(MoteApplication.getContext());
        }
        if (MoUtils.isAvailableUrl(url)) {
            Log.i("moyang","startCollect url == " + url);
            mCollectWebView.loadUrl(url);
        }
    }

    /**
     * 保存收藏的文章解析出的结果信息
     * @param parseResult 解析出的结果信息
     */
    public static void saveNoteContent(ArticleParseResult parseResult) {
        if (mNoteRepository == null) {
            mNoteRepository = new NoteRepository();
        }
        NoteBean noteBean = buildNoteMainData(parseResult);
        mNoteRepository.insertOrReplaceNote(noteBean);
    }

    private static NoteBean buildNoteMainData(ArticleParseResult parseResult) {
        NoteBean note = new NoteBean();
        // 新建笔记
        note.createNewNote();
        note.uuid = MoUtils.getMoteUuid();
        note.foldUuid = FOLDER_MINE_UUID;
        note.foldName = "全部笔记";
        note.noteType = "";
        note.title = parseResult.getTitle();
        note.plainText = "";
        note.jsonContent = "";
        note.htmlContent = parseResult.getHtml();
//        note.textCount = ;
//        note.imageCount = ;
        return note;
    }

    public static void doDestroy() {
        if (mCollectWebView != null) {
            mCollectWebView.destroy();
            mCollectWebView = null;
        }
    }
}
