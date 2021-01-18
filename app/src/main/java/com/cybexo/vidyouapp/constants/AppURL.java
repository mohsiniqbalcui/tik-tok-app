package com.cybexo.vidyouapp.constants;

public class AppURL {

    private static final String BASEURL = "https://cybexo.net/ticktok/social_media_app_tiktok/api/";//  live
    public static final String STORAGE_BASEURL = "http://cybexo.net/ticktok/social_media_app_tiktok/storage/app/";//  live
//    public static final String STORAGE_BASEURL_S3 = "http://exovideosbucket.s3.eu-west-2.amazonaws.com/";//  s3
    public static final String STORAGE_BASEURL_S3 = "https://d2t36y5yvdwfpz.cloudfront.net/";//  cloudFrent

    public static final String USER_REGISTER = BASEURL + "user/register";
    public static final String CHECK_USERNAME = BASEURL + "user/check-username";
    public static final String CHECK_EAIL = BASEURL + "user/check-email";
    public static final String CHECK_PHONENUMBER = BASEURL + "user/check-phone";
    public static final String CHECK_OTP = BASEURL + "user/check-otp";
    public static final String CHECK_LOGIN = BASEURL + "user/login";
    public static final String CATEGORY_LIST = BASEURL + "user/category-list";
    public static final String CATEGORY_LIST_WITH_MUSIC = BASEURL + "user/category-list-with-songs";
    public static final String TREND_LIST_WITH_MUSIC = BASEURL + "user/trend-category-list-with-songs";
    public static final String TREND_LIST_WITH_AUTH = BASEURL + "user/trend-category-list-with-songs-auth";
    public static final String CATEGORY_LIST_AGAINST_CATEGORY = BASEURL + "user/music-list-against-category";
    public static final String MUSIC_FAVORITE_SONGS = BASEURL + "user/music-favorite";
    public static final String LIST_MUSIC_FAVORITE_SONGS = BASEURL + "user/music-favorite-list";
    public static final String UPDATE_USER = BASEURL + "user/update-profile";
    public static final String UPLOAD_VIDEO = BASEURL + "user/upload-video";
    public static final String RESET_PASSWORD = BASEURL + "user/reset-password";
    public static final String USER_PROFILE = BASEURL + "user/view-profile";
    public static final String BANNER_LIST = BASEURL + "user/banner-list";
    public static final String SEARCH_SONGS = BASEURL + "user/search-song";
    public static final String SEARCH_USERS_LIST = BASEURL + "user/search/users";
    public static final String SEARCH_TAG_LIST = BASEURL + "user/search/tag";
    public static final String SEARCH_VIDEOS_LIST = BASEURL + "user/search/videos";
    public static final String SEARCH_LIST = BASEURL + "user/search";
    public static final String SEARCH_TOP_TEN = BASEURL + "user/search/top-10-tags-with-video";
    public static final String VIDEOS_AGAINST_SOUNDS = BASEURL + "user/videos-against-song";
    public static final String VIDEOS_AGAINST_TAGS = BASEURL + "user/search/tag-video";

    public static final String NOTIFICATION_LIST = BASEURL + "user/notificationlist";
    public static final String NOTIFICATION_READ_ALL = BASEURL + "user/notification_read_all";
    public static final String NOTIFICATION_VIDEO_BY_ID = BASEURL + "user/notification_video_by_id";
    public static final String UNREAD_NOTIFICATION_COUNT = BASEURL + "user/unread_notification_count";
    public static final String UPDATE_FCM_TOKEN = BASEURL + "user/update-fcm-token";



    public static final String SEARCH_TAG_WITH_OBJECT_LIST = BASEURL + "user/search/tag-with-object";


    public static final String VIDEO_LIST_WITH_OUT_AUTH = BASEURL + "user/video-list";
    public static final String VIDEO_LIST_WITH_AUTH = BASEURL + "user/video-list-auth";
    public static final String LIKE_UNLIKE_VIDEO = BASEURL + "user/video-like-unlike";
    public static final String POST_COMMENT = BASEURL + "user/post-comment";
    public static final String POST_COMMENT_LIST = BASEURL + "user/list-comment";
    public static final String SOCIAL_LOGIN = BASEURL + "user/check-username-social-login";
    public static final String FORGET_PASSWORD_VIA_PHONE = BASEURL + "user/forget-password-phone";
    public static final String FORGET_PASSWORD_VIA_EMAIL = BASEURL + "user/forget-password";
    public static final String VERIFY_OTP_VIA_EMAIL = BASEURL + "user/verify-otp-forget-password-email";
    public static final String VERIFY_OTP_VIA_NUMBER = BASEURL + "user/verify-otp-forget-password-phone";
    public static final String RESET_PASSWORD_VIA_EAIL = BASEURL + "user/reset-password";
    public static final String RESET_PASSWORD_VIA_NUMBER = BASEURL + "user/reset-password-phone";
    public static final String FOLLOW_UNFOLLOW = BASEURL + "user/follow-unfollow";
    public static final String FOLLOW_UNFOLLOW_LIST = BASEURL + "user/list-follow-unfollow";
    public static final String LIKED_VIDEO_LIST_BY_ID = BASEURL + "user/listing-of-liked-videos";
    public static final String SEND_MESSAGE = BASEURL + "user/send/message";
    public static final String CHAT_LIST = BASEURL + "user/chat_list";
    public static final String CHAT_WITH_ID = BASEURL + "user/chat_with_id";
    public static final String ONLINE_STATUS_URL = BASEURL + "user/update_online_status";
    public static final String READ_CHAT = BASEURL + "user/update_chat_is_read";
    public static final String SHARE_VIDEO = BASEURL + "user/share-video";
    public static final String CHECK_CHAT_ID = BASEURL + "user/check_chat_id";
    public static final String UNREAD_MESSAGE_COUNT = BASEURL + "user/unread_chat_count";
    public static final String LIST_OF_LIKED_BY_USER_ID = BASEURL + "user/listing-of-liked-videos";
    public static final String LIST_OF_SAVED_VIDEO = BASEURL + "user/list-saved-videos";
    public static final String SUBMIT_FEEDBACK_COMPLAINTS = BASEURL + "user/app_feedback_complaints";
    public static final String SAVED_UNSAVED_VIDEO = BASEURL + "user/video-save-unsave";
    public static final String REPORT = BASEURL + "user/report";
    public static final String FRO_YOU = BASEURL + "user/for_you";
    public static final String LOG_OUT = BASEURL + "user/logout";

}