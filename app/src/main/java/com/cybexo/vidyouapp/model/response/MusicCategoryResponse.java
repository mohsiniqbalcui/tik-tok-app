package com.cybexo.vidyouapp.model.response;

import com.cybexo.vidyouapp.model.MusicCategory;

import java.util.ArrayList;

public class MusicCategoryResponse {
    private String status;
    private String message;
    private String response_code;
    private ArrayList<MusicCategory> data;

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

    public String getResponse_code() {
        return response_code;
    }

    public void setResponse_code(String response_code) {
        this.response_code = response_code;
    }

    public ArrayList<MusicCategory> getData() {
        return data;
    }

    public void setData(ArrayList<MusicCategory> data) {
        this.data = data;
    }
}
