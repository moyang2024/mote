package com.moyang.modao.entity;

/**
 * @Description: 笔记主表信息
 * @author: moyang
 * @date: 2022/8/12 0:49
 */
public class EntityNote {

    private long id;

    private String title;

    private String htmlContent;

    private String foldId;

    private String foldName;

    private String noteType;

    private int sortIndex;

    private int hasCheckList;

    private int hasImage;

    private int hasTable;

    private int hasFavorite;

    private long createTime;

    private long updateTime;

    private int deleted;
}
