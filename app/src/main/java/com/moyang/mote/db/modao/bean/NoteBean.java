package com.moyang.mote.db.modao.bean;

import static com.moyang.commons.constant.DbConstant.NO;

import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.format.DateUtils;

import com.moyang.mote.MoteApplication;
import com.moyang.mote.R;
import com.moyang.mote.db.modao.entity.EntityNote;

/**
 * @Description: 笔记信息
 * @author: moyang
 * @date: 2022/8/13 20:46
 */
public class NoteBean extends EntityNote {

    /**
     * bean 转化
     * @param entityNote 数据库表信息
     */
    public void syncNote(EntityNote entityNote) {
        if (entityNote != null) {
            this.id = entityNote.id;
            this.uuid = entityNote.uuid;
            this.title = entityNote.title;
            this.htmlContent = entityNote.htmlContent;
            this.plainText = entityNote.plainText;
            this.jsonContent = entityNote.jsonContent;
            this.foldUuid = entityNote.foldUuid;
            this.foldName = entityNote.foldName;
            this.noteType = entityNote.noteType;
            this.sortIndex = entityNote.sortIndex;
            this.checkListCount = entityNote.checkListCount;
            this.textCount = entityNote.textCount;
            this.imageCount = entityNote.imageCount;
            this.tableCount = entityNote.tableCount;
            this.hasFavorite = entityNote.hasFavorite;
            this.createTime = entityNote.createTime;
            this.updateTime = entityNote.updateTime;
            this.deleted = entityNote.deleted;
        }
    }

    public void updateNote() {
        this.updateTime = System.currentTimeMillis();
        this.deleted = NO;
    }

    public void createNewNote() {
        long now = System.currentTimeMillis();
        this.createTime = now;
        this.updateTime = now;
        this.deleted = NO;
    }

    /**
     * 1. 如果在今天，则格式化展示时间 2. 如果在昨天则展示“昨天”字样
     * 3.如果在一周内（例如今天周一，则展示到上周一），则展示星期几 4. 其余都展示具体日期即可
     * @return 格式化后的时间
     */
    public String formatUpdateDate() {
        long currentTime = System.currentTimeMillis();
        long timeDifference = currentTime - this.updateTime;
        // 计算时间差对应的单位
        long seconds = timeDifference / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        if (DateUtils.isToday(this.updateTime)) {
            boolean is24HourFormat = DateFormat.is24HourFormat(MoteApplication.getContext());
            return DateFormat.format(is24HourFormat ? "H:mm" : "h:mm", this.updateTime).toString();
        }
        if (days == 1) {
            return MoteApplication.getContext().getString(R.string.yesterday);
        }
        if (days <= 7) {
            return DateFormat.format("EEEE", this.updateTime).toString();
        }
        return DateFormat.format("yyyy/MM/dd", this.updateTime).toString();
    }

    public String getDescription() {
        if (TextUtils.isEmpty(this.plainText)) {
            return "";
        }
        int len = plainText.length();
        return this.plainText.substring(0, Math.min(len-1, 100));
    }

    /**
     * 笔记内容是否空
     * @return true 笔记内容为空
     */
    public boolean isEmptyContent() {
        return this.textCount == 0 && this.imageCount == 0 && this.checkListCount == 0;
    }

    /**
     * 笔记是否置顶
     * @return true 笔记置顶
     */
    public boolean isTop() {
        return this.sortIndex < 0;
    }


}
