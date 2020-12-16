package com.cybexo.socialapp.model;

import com.cybexo.socialapp.model.tags.Tags;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TagsListResponse implements Serializable {

    private String status;
    private String message;
    private Integer currentPage;
    private Integer total_pages;
    private Integer responseCode;
    private ArrayList<Tags> data = null;


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getTotal_pages() {
        return total_pages;
    }

    public void setTotal_pages(Integer total_pages) {
        this.total_pages = total_pages;
    }

    public Integer getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(Integer responseCode) {
        this.responseCode = responseCode;
    }

    public ArrayList<Tags> getData() {
        return data;
    }

    public void setData(ArrayList<Tags> data) {
        this.data = data;
    }


}
