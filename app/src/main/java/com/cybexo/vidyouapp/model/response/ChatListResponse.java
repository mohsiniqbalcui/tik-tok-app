package com.cybexo.vidyouapp.model.response;

import java.util.ArrayList;

public class ChatListResponse {
    private String status;
    private String message;
    private Integer response_code;
    private ArrayList<ChatListResponseData> data = null;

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

    public ArrayList<ChatListResponseData> getData() {
        return data;
    }

    public void setData(ArrayList<ChatListResponseData> data) {
        this.data = data;
    }
}
