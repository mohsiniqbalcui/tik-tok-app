package com.cybexo.vidyouapp.model;

public class TopListResponse {

    private String status;
    private String message;
    private Integer responseCode;
    private TopModelData data;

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

    public TopModelData getData() {
        return data;
    }

    public void setData(TopModelData data) {
        this.data = data;
    }



}
