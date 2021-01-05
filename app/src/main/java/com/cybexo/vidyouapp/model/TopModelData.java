package com.cybexo.vidyouapp.model;

import com.cybexo.vidyouapp.model.common.VideoModel;
import com.cybexo.vidyouapp.model.user.User;

import java.util.ArrayList;

public class TopModelData {

    private ArrayList<VideoModel> videos = null;
    private ArrayList<MusicCategory> songs = null;
    private ArrayList<User> users = null;

    public ArrayList<VideoModel> getVideos() {
        return videos;
    }

    public void setVideos(ArrayList<VideoModel> videos) {
        this.videos = videos;
    }

    public ArrayList<MusicCategory> getSongs() {
        return songs;
    }

    public void setSongs(ArrayList<MusicCategory> songs) {
        this.songs = songs;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }


}
