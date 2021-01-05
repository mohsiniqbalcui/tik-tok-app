package com.cybexo.vidyouapp.model.response;

import com.cybexo.vidyouapp.model.common.LastMessage;
import com.cybexo.vidyouapp.model.user.User;

public class ChatListResponseData {
    private Integer id;
    private Integer is_read;
    private int MessageUnreadCount;
    private Integer user1; // sender
    private Integer user2; // reciver
    private String created_at;
    private String updated_at;
    private User sender;
    private User reciver;
    private LastMessage last_message;

    public LastMessage getLast_message() {
        return last_message;
    }

    public void setLast_message(LastMessage last_message) {
        this.last_message = last_message;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUser1() {
        return user1;
    }

    public void setUser1(Integer user1) {
        this.user1 = user1;
    }

    public Integer getUser2() {
        return user2;
    }

    public void setUser2(Integer user2) {
        this.user2 = user2;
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

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public User getReciver() {
        return reciver;
    }

    public void setReciver(User reciver) {
        this.reciver = reciver;
    }

    public Integer getIs_read() {
        return is_read;
    }

    public void setIs_read(Integer is_read) {
        this.is_read = is_read;
    }

    public Integer getMessageUnreadCount() {
        return MessageUnreadCount;
    }

    public void setMessageUnreadCount(Integer messageUnreadCount) {
        MessageUnreadCount = messageUnreadCount;
    }
}
