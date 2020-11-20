package com.cybexo.socialapp.model.common;

import com.cybexo.socialapp.model.VideoAgainstSoundModel;

import java.util.ArrayList;
import java.util.List;

public class VideoAgainstSoundResponse {

    private String status;
    private String message;
    private Integer currentPage;
    private Integer totalPages;
    private Integer responseCode;
    private ArrayList<VideoAgainstSoundModel> data = null;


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

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    public Integer getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(Integer responseCode) {
        this.responseCode = responseCode;
    }

    public ArrayList<VideoAgainstSoundModel> getData() {
        return data;
    }

    public void setData(ArrayList<VideoAgainstSoundModel> data) {
        this.data = data;
    }


}

