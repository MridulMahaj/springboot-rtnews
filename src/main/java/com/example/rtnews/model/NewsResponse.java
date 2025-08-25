
package com.example.rtnews.model;

public class NewsResponse {
    private String status;
    private String request_id;
    private NewsData data;

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRequest_id() { return request_id; }
    public void setRequest_id(String request_id) { this.request_id = request_id; }
    public NewsData getData() { return data; }
    public void setData(NewsData data) { this.data = data; }
}
