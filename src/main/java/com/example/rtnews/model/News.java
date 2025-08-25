
package com.example.rtnews.model;

import java.util.List;

public class News {
    private String article_id;
    private String title;
    private String link;
    private String snippet;
    private String photo_url;
    private String thumbnail_url;
    private String published_datetime_utc;
    private List<String> authors;
    private String source_url;
    private String source_name;
    private String source_logo_url;

    public String getArticle_id() { return article_id; }
    public void setArticle_id(String article_id) { this.article_id = article_id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
    public String getSnippet() { return snippet; }
    public void setSnippet(String snippet) { this.snippet = snippet; }
    public String getPhoto_url() { return photo_url; }
    public void setPhoto_url(String photo_url) { this.photo_url = photo_url; }
    public String getThumbnail_url() { return thumbnail_url; }
    public void setThumbnail_url(String thumbnail_url) { this.thumbnail_url = thumbnail_url; }
    public String getPublished_datetime_utc() { return published_datetime_utc; }
    public void setPublished_datetime_utc(String published_datetime_utc) { this.published_datetime_utc = published_datetime_utc; }
    public List<String> getAuthors() { return authors; }
    public void setAuthors(List<String> authors) { this.authors = authors; }
    public String getSource_url() { return source_url; }
    public void setSource_url(String source_url) { this.source_url = source_url; }
    public String getSource_name() { return source_name; }
    public void setSource_name(String source_name) { this.source_name = source_name; }
    public String getSource_logo_url() { return source_logo_url; }
    public void setSource_logo_url(String source_logo_url) { this.source_logo_url = source_logo_url; }
}
