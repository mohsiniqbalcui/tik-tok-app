package com.cybexo.socialapp.volley;

import com.cybexo.socialapp.model.SoundMainCategoryResponse;
import com.cybexo.socialapp.model.common.BannerResponse;
import com.cybexo.socialapp.model.common.CommonResponse;
import com.cybexo.socialapp.model.common.SpecificCategoryResponse;
import com.cybexo.socialapp.model.common.TagListResponse;
import com.cybexo.socialapp.model.common.VideoCommentResponse;
import com.cybexo.socialapp.model.response.FollowerAndFollowingResponse;
import com.cybexo.socialapp.model.response.MusicCategoryResponse;
import com.cybexo.socialapp.model.response.VideoListResponse;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.google.gson.Gson;


public class
VolleyUtils {

    public static User.UserResponse getSingleUserResponseData(String thisResponse) {
        User.UserResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, User.UserResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static FollowerAndFollowingResponse getFollowerAndFollowingResponse(String thisResponse) {
        FollowerAndFollowingResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, FollowerAndFollowingResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static MusicCategoryResponse getMusicCategoryResponse(String thisResponse) {
        MusicCategoryResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse,MusicCategoryResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static VideoListResponse getVideoListResponse(String thisResponse) {
        VideoListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse,VideoListResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }
    public static VideoCommentResponse getVideoCommentResponse(String thisResponse) {
        VideoCommentResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse,VideoCommentResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }
    public static SpecificCategoryResponse getSpecificCategoryResponse(String thisResponse) {
        SpecificCategoryResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse,SpecificCategoryResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static SoundMainCategoryResponse getSoundMainCategoryResponse(String thisResponse) {
        SoundMainCategoryResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse,SoundMainCategoryResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }
    public static CommonResponse getCommenResponse(String thisResponse) {
        CommonResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, CommonResponse.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }

    public static BannerResponse getBannerResponse(String thisResponse) {
        BannerResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, BannerResponse.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }

    public static TagListResponse getTagListResponse(String thisResponse) {
        TagListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, TagListResponse.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }
}
