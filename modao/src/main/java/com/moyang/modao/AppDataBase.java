package com.moyang.modao;

import com.moyang.modao.dao.NoteDao;

/**
 * @Description: room数据库
 * @author: moyang
 * @date: 2022/8/13 2:07
 */
public abstract class AppDataBase {

    /**
     * 获取笔记表dao
     * @return 笔记表dao
     */
    abstract NoteDao noteDao();
}
