package com.cybexo.socialapp.model.response;

import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.user.FollowerAndFollowing;

import java.util.ArrayList;

public class FollowerAndFollowingResponse {
    private String status;
    private String message;
    private Integer response_code;
    private ArrayList<FollowerAndFollowing> data = null;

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

    public ArrayList<FollowerAndFollowing> getData() {
        return data;
    }

    public void setData(ArrayList<FollowerAndFollowing> data) {
        this.data = data;
    }
}
