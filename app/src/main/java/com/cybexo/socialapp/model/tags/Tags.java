package com.cybexo.socialapp.model.tags;

import android.widget.ArrayAdapter;

import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.user.User;

import java.io.Serializable;
import java.util.ArrayList;

public class Tags implements Serializable {
    private Integer id;
    private String name;
    private Integer status;
    private Integer tags_videos_count;
    private ArrayList<VideoModel> videos;

    private Integer user_id;
    private String video_url;
    private String video_thumbnail;
    private String description;
    private ArrayList<Tags> tagsOnVideo;
    private Integer privacy;
    private Integer allow_comments;
    private Integer allow_duet_and_read;
    private Integer is_like=0;
    private Integer total_likes;
    private Integer total_comments;
    private User user;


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

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public String getVideo_url() {
        return video_url;
    }

    public void setVideo_url(String video_url) {
        this.video_url = video_url;
    }

    public String getVideo_thumbnail() {
        return video_thumbnail;
    }

    public void setVideo_thumbnail(String video_thumbnail) {
        this.video_thumbnail = video_thumbnail;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ArrayList<Tags> getTagsOnVideo() {
        return tagsOnVideo;
    }

    public void setTagsOnVideo(ArrayList<Tags> tagsOnVideo) {
        this.tagsOnVideo = tagsOnVideo;
    }

    public Integer getPrivacy() {
        return privacy;
    }

    public void setPrivacy(Integer privacy) {
        this.privacy = privacy;
    }

    public Integer getAllow_comments() {
        return allow_comments;
    }

    public void setAllow_comments(Integer allow_comments) {
        this.allow_comments = allow_comments;
    }

    public Integer getAllow_duet_and_read() {
        return allow_duet_and_read;
    }

    public void setAllow_duet_and_read(Integer allow_duet_and_read) {
        this.allow_duet_and_read = allow_duet_and_read;
    }

    public Integer getIs_like() {
        return is_like;
    }

    public void setIs_like(Integer is_like) {
        this.is_like = is_like;
    }

    public Integer getTotal_likes() {
        return total_likes;
    }

    public void setTotal_likes(Integer total_likes) {
        this.total_likes = total_likes;
    }

    public Integer getTotal_comments() {
        return total_comments;
    }

    public void setTotal_comments(Integer total_comments) {
        this.total_comments = total_comments;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}