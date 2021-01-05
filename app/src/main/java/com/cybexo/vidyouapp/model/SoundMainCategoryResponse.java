package com.cybexo.vidyouapp.model;

import java.util.ArrayList;

public class SoundMainCategoryResponse {

    private String status;
    private String message;
    private Integer response_code;
    private Integer total_pages;
    private ArrayList<MusicCategory> data = null;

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

    public Integer getResponse_code() {
        return response_code;
    }

    public void setResponse_code(Integer response_code) {
        this.response_code = response_code;
    }

    public ArrayList<MusicCategory> getData() {
        return data;
    }

    public void setData(ArrayList<MusicCategory> data) {
        this.data = data;
    }

    public Integer getTotal_pages() {
        return total_pages;
    }

    public void setTotal_pages(Integer total_pages) {
        this.total_pages = total_pages;
    }
}
