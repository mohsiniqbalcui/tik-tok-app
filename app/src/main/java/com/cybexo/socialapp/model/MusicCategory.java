package com.cybexo.socialapp.model;

import com.cybexo.socialapp.model.common.AudioModel;

import java.util.ArrayList;

public class MusicCategory {
    boolean isCategory;
    private String id;
    private String name;
    private int status;
    //private String name;

    // for inner datat
    private String category_id;
    private String album_name;
    private String artist;
    private String song_url;
    private String path;
    private String thumbnail_url;
    private boolean isPlaySound = false;
    private int is_favourite = 0;
    private int song_is_favorite = 0;

    public boolean isCategory() {
        return isCategory;
    }

    public void setCategory(boolean category) {
        isCategory = category;
    }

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

    public String getCategory_id() {
        return category_id;
    }

    public void setCategory_id(String category_id) {
        this.category_id = category_id;
    }

    public String getAlbum_name() {
        return album_name;
    }

    public void setAlbum_name(String album_name) {
        this.album_name = album_name;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getSong_url() {
        return song_url;
    }

    public void setSong_url(String song_url) {
        this.song_url = song_url;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getThumbnail_url() {
        return thumbnail_url;
    }

    public void setThumbnail_url(String thumbnail_url) {
        this.thumbnail_url = thumbnail_url;
    }

    public boolean isPlaySound() {
        return isPlaySound;
    }

    public void setPlaySound(boolean playSound) {
        isPlaySound = playSound;
    }

    public int getIs_favourite() {
        return is_favourite;
    }

    public void setIs_favourite(int is_favourite) {
        this.is_favourite = is_favourite;
    }

    public int getSong_is_favorite() {
        return song_is_favorite;
    }

    public void setSong_is_favorite(int song_is_favorite) {
        this.song_is_favorite = song_is_favorite;
    }
}
