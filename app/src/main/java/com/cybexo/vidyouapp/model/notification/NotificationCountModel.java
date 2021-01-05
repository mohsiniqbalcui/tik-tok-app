package com.cybexo.vidyouapp.model.notification;

public class NotificationCountModel {

    private String status;
    private String message;
    private Integer responseCode;
    private Integer notificationUnreadCount;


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

    public Integer getNotificationUnreadCount() {
        return notificationUnreadCount;
    }

    public void setNotificationUnreadCount(Integer notificationUnreadCount) {
        this.notificationUnreadCount = notificationUnreadCount;
    }
}
