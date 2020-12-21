package com.cybexo.socialapp.volley;

import com.cybexo.socialapp.model.ChatIdModel;
import com.cybexo.socialapp.model.SoundMainCategoryResponse;
import com.cybexo.socialapp.model.TagsListResponse;
import com.cybexo.socialapp.model.TopListResponse;
import com.cybexo.socialapp.model.UserListResponse;
import com.cybexo.socialapp.model.VideoAgainstVideoIDResponse;
import com.cybexo.socialapp.model.common.BannerResponse;
import com.cybexo.socialapp.model.common.CommonResponse;
import com.cybexo.socialapp.model.common.SpecificCategoryResponse;
import com.cybexo.socialapp.model.common.VideoAgainstSoundResponse;
import com.cybexo.socialapp.model.common.VideoCommentResponse;
import com.cybexo.socialapp.model.notification.NotificationCountModel;
import com.cybexo.socialapp.model.response.ChatListResponse;
import com.cybexo.socialapp.model.notification.NotificationListResponse;

import com.cybexo.socialapp.model.response.FollowerUserListResponse;
import com.cybexo.socialapp.model.response.MessageListResponse;
import com.cybexo.socialapp.model.response.MusicCategoryResponse;
import com.cybexo.socialapp.model.response.VideoListResponse;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.google.gson.Gson;


public class VolleyUtils {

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


    public static MusicCategoryResponse getMusicCategoryResponse(String thisResponse) {
        MusicCategoryResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, MusicCategoryResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static VideoListResponse getVideoListResponse(String thisResponse) {
        VideoListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, VideoListResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static VideoAgainstSoundResponse getVideoAgainstSoundResponse(String thisResponse) {
        VideoAgainstSoundResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, VideoAgainstSoundResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static VideoAgainstVideoIDResponse getVideoAgainstVideoResponses(String thisResponse) {
        VideoAgainstVideoIDResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, VideoAgainstVideoIDResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static VideoCommentResponse getVideoCommentResponse(String thisResponse) {
        VideoCommentResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, VideoCommentResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static SpecificCategoryResponse getSpecificCategoryResponse(String thisResponse) {
        SpecificCategoryResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, SpecificCategoryResponse.class);
        } catch (Exception e) {
            Utils.showLoger(" Exception " + e.getMessage());
        }
        return response;
    }

    public static SoundMainCategoryResponse getSoundMainCategoryResponse(String thisResponse) {
        SoundMainCategoryResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, SoundMainCategoryResponse.class);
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

    public static UserListResponse getUserListResponse(String thisResponse) {
        UserListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, UserListResponse.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }

    public static FollowerUserListResponse getFollowerUserListResponse(String thisResponse) {
        FollowerUserListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, FollowerUserListResponse.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }

    public static TagsListResponse getTagsListResponse(String thisResponse) {
        TagsListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, TagsListResponse.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }


    public static TopListResponse getTopListResponse(String thisResponse) {
        TopListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, TopListResponse.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }
    public static ChatListResponse getChatListResponse(String thisResponse) {
        ChatListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, ChatListResponse.class);
        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }
    public static NotificationListResponse getNotificationListResponse(String thisResponse) {
        NotificationListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, NotificationListResponse.class);

        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }

    public static NotificationCountModel getNotificationCountModel(String thisResponse) {
        NotificationCountModel response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, NotificationCountModel.class);

        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }


    public static MessageListResponse getMessageListResponse(String thisResponse) {
        MessageListResponse response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, MessageListResponse.class);

        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }

    public static ChatIdModel getChatIdModelResponse(String thisResponse) {
        ChatIdModel response = null;
        try {
            Gson gson = new Gson();
            response = gson.fromJson(thisResponse, ChatIdModel.class);

        } catch (Exception ex) {
            ex.printStackTrace();
            Utils.showLoger(" Exception  " + ex.getMessage());
        }
        return response;
    }


}
