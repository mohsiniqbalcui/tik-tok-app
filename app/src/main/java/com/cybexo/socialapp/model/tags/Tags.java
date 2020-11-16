package com.cybexo.socialapp.model.tags;

import android.widget.ArrayAdapter;

import com.cybexo.socialapp.model.common.VideoModel;

import java.io.Serializable;
import java.util.ArrayList;

public class Tags implements Serializable {
    private Integer id;
    private String name;
    private Integer status;
    private Integer tags_videos_count;
    private ArrayList<VideoModel> videos;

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

    public ArrayList<VideoModel> getVideos() {
        return videos;
    }

    public void setVideos(ArrayList<VideoModel> videos) {
        this.videos = videos;
    }
}