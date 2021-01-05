package com.cybexo.vidyouapp.model.common;

import com.cybexo.vidyouapp.model.user.User;

public class VideoComment {
    private Integer id;
    private String message;
    private User comment_by;
    private Integer video_id;
    private String created_at;
    private String updatedAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public User getComment_by() {
        return comment_by;
    }

    public void setComment_by(User comment_by) {
        this.comment_by = comment_by;
    }

    public Integer getVideo_id() {
        return video_id;
    }

    public void setVideo_id(Integer video_id) {
        this.video_id = video_id;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}
