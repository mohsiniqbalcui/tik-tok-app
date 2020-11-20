package com.cybexo.socialapp.model.response;

import java.util.ArrayList;

public class FollowerUserListResponse {
    private String status;
    private String message;
    private Integer responseCode;
    private ArrayList<FollowerUserList> data = null;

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

    public Integer getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(Integer responseCode) {
        this.responseCode = responseCode;
    }

    public ArrayList<FollowerUserList> getData() {
        return data;
    }

    public void setData(ArrayList<FollowerUserList> data) {
        this.data = data;
    }
}
