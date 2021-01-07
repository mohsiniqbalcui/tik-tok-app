package com.cybexo.vidyouapp.model.user;

import com.cybexo.vidyouapp.model.common.VideoModel;

import java.io.Serializable;
import java.util.ArrayList;

public class User implements Serializable {
    private Integer id;
    private Integer online;
    private Integer is_friend;
    private Integer is_following;
    private Integer user_id;
    private Integer follower_id;
    private String name;
    private String email;
    private String username;
    private String user_firebase_id;
    private String phone;
    private String profile_image;
    private String cover_video;
    private String date_of_birth;
    private String OTP;
    private Integer is_verified;
    private Integer is_follow;
    private Integer status;
    private Integer is_registered;
    private String device_id;
    private Integer device_type;
    private String description;
    private String website;
    private String facebook;
    private String youtube;
    private String twitter;
    private String instagram;
    private Integer total_following=0;
    private Integer total_followers=0;
    private Integer total_likes=0;

    private Integer follower_count;
    private Integer video_count;

    private Integer followersCount;
    private Integer videosCount;

    private ArrayList<VideoModel> videos;

    public Integer getIs_friend() {
        return is_friend;
    }

    public void setIs_friend(Integer is_friend) {
        this.is_friend = is_friend;
    }

    public Integer getIs_following() {
        return is_following;
    }

    public void setIs_following(Integer is_following) {
        this.is_following = is_following;
    }

    public ArrayList<VideoModel> getVideos() {
        return videos;
    }

    public void setVideos(ArrayList<VideoModel> videos) {
        this.videos = videos;
    }

    public Integer getTotal_likes() {
        return total_likes;
    }

    public void setTotal_likes(Integer total_likes) {
        this.total_likes = total_likes;
    }

    public Integer getFollower_count() {
        return follower_count;
    }

    public void setFollower_count(Integer follower_count) {
        this.follower_count = follower_count;
    }

    public Integer getVideo_count() {
        return video_count;
    }

    public void setVideo_count(Integer video_count) {
        this.video_count = video_count;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUser_firebase_id() {
        return user_firebase_id;
    }

    public void setUser_firebase_id(String user_firebase_id) {
        this.user_firebase_id = user_firebase_id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getProfile_image() {
        return profile_image;
    }

    public void setProfile_image(String profile_image) {
        this.profile_image = profile_image;
    }

    public String getCover_video() {
        return cover_video;
    }

    public void setCover_video(String cover_video) {
        this.cover_video = cover_video;
    }

    public String getDate_of_birth() {
        return date_of_birth;
    }

    public void setDate_of_birth(String date_of_birth) {
        this.date_of_birth = date_of_birth;
    }

    public String getOTP() {
        return OTP;
    }

    public void setOTP(String OTP) {
        this.OTP = OTP;
    }

    public Integer getIs_verified() {
        return is_verified;
    }

    public void setIs_verified(Integer is_verified) {
        this.is_verified = is_verified;
    }

    public Integer getIs_registered() {
        return is_registered;
    }

    public void setIs_registered(Integer is_registered) {
        this.is_registered = is_registered;
    }

    public String getDevice_id() {
        return device_id;
    }

    public void setDevice_id(String device_id) {
        this.device_id = device_id;
    }

    public Integer getDevice_type() {
        return device_type;
    }

    public void setDevice_type(Integer device_type) {
        this.device_type = device_type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getFacebook() {
        return facebook;
    }

    public void setFacebook(String facebook) {
        this.facebook = facebook;
    }

    public String getYoutube() {
        return youtube;
    }

    public void setYoutube(String youtube) {
        this.youtube = youtube;
    }

    public String getTwitter() {
        return twitter;
    }

    public void setTwitter(String twitter) {
        this.twitter = twitter;
    }

    public String getInstagram() {
        return instagram;
    }

    public void setInstagram(String instagram) {
        this.instagram = instagram;
    }

    public Integer getOnline() {
        return online;
    }

    public void setOnline(Integer online) {
        this.online = online;
    }

    public Integer getTotal_following() {
        return total_following;
    }

    public void setTotal_following(Integer total_following) {
        this.total_following = total_following;
    }

    public Integer getTotal_followers() {
        return total_followers;
    }

    public void setTotal_followers(Integer total_followers) {
        this.total_followers = total_followers;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public Integer getFollower_id() {
        return follower_id;
    }

    public void setFollower_id(Integer follower_id) {
        this.follower_id = follower_id;
    }

    public Integer getIs_follow() {
        return is_follow;
    }

    public void setIs_follow(Integer is_follow) {
        this.is_follow = is_follow;
    }

    public Integer getFollowersCount() {
        return followersCount;
    }

    public void setFollowersCount(Integer followersCount) {
        this.followersCount = followersCount;
    }

    public Integer getVideosCount() {
        return videosCount;
    }

    public void setVideosCount(Integer videosCount) {
        this.videosCount = videosCount;
    }

    public static class UserResponse {

        private String status;
        private String message;
        private String token;
        private Integer response_code;
        private User data;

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

        public Integer getResponse_code() {
            return response_code;
        }

        public void setResponse_code(Integer response_code) {
            this.response_code = response_code;
        }

        public User getData() {
            return data;
        }

        public void setData(User data) {
            this.data = data;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }





    }
}
