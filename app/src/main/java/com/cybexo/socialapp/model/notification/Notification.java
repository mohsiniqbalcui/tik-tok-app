
package com.cybexo.socialapp.model.notification;

import java.util.HashMap;
import java.util.Map;

public class Notification {

    private Integer id;
    private Integer typeId;
    private Integer senderId;
    private Integer reciverId;
    private Integer videoId;
    private Integer isView;
    private String createdAt;
    private String updatedAt;
    private NotificationTypeData notificationTypeData;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getTypeId() {
        return typeId;
    }

    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    public Integer getSenderId() {
        return senderId;
    }

    public void setSenderId(Integer senderId) {
        this.senderId = senderId;
    }

    public Integer getReciverId() {
        return reciverId;
    }

    public void setReciverId(Integer reciverId) {
        this.reciverId = reciverId;
    }

    public Integer getVideoId() {
        return videoId;
    }

    public void setVideoId(Integer videoId) {
        this.videoId = videoId;
    }

    public Integer getIsView() {
        return isView;
    }

    public void setIsView(Integer isView) {
        this.isView = isView;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public NotificationTypeData getNotificationTypeData() {
        return notificationTypeData;
    }

    public void setNotificationTypeData(NotificationTypeData notificationTypeData) {
        this.notificationTypeData = notificationTypeData;
    }

}
