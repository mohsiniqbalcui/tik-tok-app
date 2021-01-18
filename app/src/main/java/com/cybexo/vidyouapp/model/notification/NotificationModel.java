package com.cybexo.vidyouapp.model.notification;

import com.cybexo.vidyouapp.model.user.User;

public class NotificationModel {

    private Integer id;
    private Integer type_id;
    private Integer sender_id;
    private Integer reciver_id;
    private Integer video_id;
    private Integer is_view;
    private NotificationTypeData Notification_Type_Data;
    private User sender;
    private String thumbnail;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getType_id() {
        return type_id;
    }

    public void setType_id(Integer type_id) {
        this.type_id = type_id;
    }

    public Integer getSender_id() {
        return sender_id;
    }

    public void setSender_id(Integer sender_id) {
        this.sender_id = sender_id;
    }

    public Integer getReciver_id() {
        return reciver_id;
    }

    public void setReciver_id(Integer reciver_id) {
        this.reciver_id = reciver_id;
    }

    public Integer getVideo_id() {
        return video_id;
    }

    public void setVideo_id(Integer video_id) {
        this.video_id = video_id;
    }

    public Integer getIs_view() {
        return is_view;
    }

    public void setIs_view(Integer is_view) {
        this.is_view = is_view;
    }


    public NotificationTypeData getNotification_Type_Data() {
        return Notification_Type_Data;
    }

    public void setNotification_Type_Data(NotificationTypeData notification_Type_Data) {
        Notification_Type_Data = notification_Type_Data;
    }

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }
}