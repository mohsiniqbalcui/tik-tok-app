package com.cybexo.socialapp.model;

import com.cybexo.socialapp.model.common.AudioModel;

import java.util.ArrayList;

public class MusicCategory {
    private String id;
    private String name;
    private int status;

    private ArrayList<AudioModel> songs_list = null;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public ArrayList<AudioModel> getSongs_list() {
        return songs_list;
    }

    public void setSongs_list(ArrayList<AudioModel> songs_list) {
        this.songs_list = songs_list;
    }
}
