package com.cybexo.socialapp.model.common;


public class CommonResponse {
    private String status;
    private String message;
    private String response_code;
    private int chatsUnreadCount;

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

    public int getChatsUnreadCount() {
        return chatsUnreadCount;
    }

    public void setChatsUnreadCount(int chatsUnreadCount) {
        this.chatsUnreadCount = chatsUnreadCount;
    }
}
