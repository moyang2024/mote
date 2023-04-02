package com.moyang.mote.edit.undo;

import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.Stack;

/**
 * @Description: 撤销恢复管理
 * @author: moyang
 * @date: 2022/12/4 17:35
 */
public class UndoRedoViewModel {

    private final Stack<UndoRedoItem> mUndoList = new Stack<>();

    private final Stack<UndoRedoItem> mRedoList = new Stack<>();

    private MutableLiveData<Boolean> mIsCanUndo;

    private MutableLiveData<Boolean> mIsCanRedo;

    public List<UndoRedoItem> undo(UndoRedoItem undoItem) {
        mUndoList.push(undoItem);
        return mUndoList;
    }

    public List<UndoRedoItem> redo(UndoRedoItem undoItem) {
        mRedoList.push(undoItem);
        return mRedoList;
    }

    private void setIsCanUndo(boolean enable) {
        this.mIsCanUndo.postValue(enable);
    }

    private void setIsCanRedo(boolean enable) {
        this.mIsCanRedo.postValue(enable);
    }

}
