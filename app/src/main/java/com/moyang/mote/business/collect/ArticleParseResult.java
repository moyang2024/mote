package com.moyang.mote.business.collect;

import java.util.List;

/**
 * @Description: 收藏文章解析结果
 * @author: moyang
 * @date: 2023/4/5 23:06
 */
public class ArticleParseResult {
    private String title;
    private String html;
    private String url;
    private String author;
    private String publishTime;
    private List<CollectElementInfo> elements;

    public String getTitle() {
        return title;
    }

    public String getHtml() {
        return html;
    }

    public String getUrl() {
        return url;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublishTime() {
        return publishTime;
    }

    public List<CollectElementInfo> getElements() {
        return elements;
    }
}
