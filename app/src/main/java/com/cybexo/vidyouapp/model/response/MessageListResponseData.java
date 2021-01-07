package com.cybexo.vidyouapp.model.response;

import com.cybexo.vidyouapp.model.user.User;

public class MessageListResponseData {
    private Integer id;
    private Integer chat_id;
    private Integer user_id;
    private String created_at;
    private String updated_at;
    private String message;
    private User user;
    MessageListResponseData last_message;

    public MessageListResponseData getLast_message() {
        return last_message;
    }

    public void setLast_message(MessageListResponseData last_message) {
        this.last_message = last_message;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getChat_id() {
        return chat_id;
    }

    public void setChat_id(Integer chat_id) {
        this.chat_id = chat_id;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
