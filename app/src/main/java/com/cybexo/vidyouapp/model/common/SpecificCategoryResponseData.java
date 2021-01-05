package com.cybexo.vidyouapp.model.common;

import com.cybexo.vidyouapp.model.MusicCategory;

import java.util.ArrayList;

public class SpecificCategoryResponseData {

    private ArrayList<BannerModel> banners = null;
    private ArrayList<MusicCategory> categories = null;
    private ArrayList<AudioModel> songs = null;

    public ArrayList<BannerModel> getBanners() {
        return banners;
    }

    public void setBanners(ArrayList<BannerModel> banners) {
        this.banners = banners;
    }

    public ArrayList<MusicCategory> getCategories() {
        return categories;
    }

    public void setCategories(ArrayList<MusicCategory> categories) {
        this.categories = categories;
    }

    public ArrayList<AudioModel> getSongs() {
        return songs;
    }

    public void setSongs(ArrayList<AudioModel> songs) {
        this.songs = songs;
    }
}
