package com.cybexo.socialapp.model.tags;

import java.io.Serializable;

public class Tags implements Serializable {
    private Integer id;
    private String name;
    private Integer status;
    private Integer tags_videos_count;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getTags_videos_count() {
        return tags_videos_count;
    }

    public void setTags_videos_count(Integer tags_videos_count) {
        this.tags_videos_count = tags_videos_count;
    }
}