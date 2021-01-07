package com.cybexo.vidyouapp.handler;

import android.content.Context;

import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.interfaces.VideoAgainstVideoIDListener;
import com.cybexo.vidyouapp.interfaces.VideoCommentsResponseListener;
import com.cybexo.vidyouapp.interfaces.VideoListResponseListener;
import com.cybexo.vidyouapp.interfaces.videoAgainstSoundResponseListener;
import com.cybexo.vidyouapp.model.VideoAgainstVideoIDResponse;
import com.cybexo.vidyouapp.model.common.VideoAgainstSoundResponse;
import com.cybexo.vidyouapp.model.common.VideoCommentResponse;
import com.cybexo.vidyouapp.model.response.VideoListResponse;
import com.cybexo.vidyouapp.volley.GetDataFromServerVolley;
import com.cybexo.vidyouapp.volley.VolleyUtils;

import org.json.JSONObject;


public class VideoApiHandler {
    private static VideoListResponseListener videoListResponseListener;
    private static videoAgainstSoundResponseListener videoAgainstSoundResponseListener;
    private static VideoCommentsResponseListener videoCommentsResponseListener;
    private static VideoAgainstVideoIDListener videoAgainstVideoIDListener;

    public static void videoListData(final Context context, int method, String Url, JSONObject jsonObject) {
        new GetDataFromServerVolley(context, Url,jsonObject, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            VideoListResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getVideoListResponse(thisResponse);
            }
            if (response == null) {
                response = new VideoListResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            videoListResponseListener.onVideoListResponseListener(response);
        });
    }

    public static void videoAgainstSoundListData(final Context context, int method, String Url, JSONObject jsonObject) {
        new GetDataFromServerVolley(context, Url,jsonObject, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            VideoAgainstSoundResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getVideoAgainstSoundResponse(thisResponse);
            }
            if (response == null) {
                response = new VideoAgainstSoundResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            videoAgainstSoundResponseListener.onVideoAgainstSoundResponseListener(response);
        });
    }

   public static void videoCommentListData(final Context context, int method, String Url, JSONObject jsonObject) {
        new GetDataFromServerVolley(context, Url, jsonObject, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            VideoCommentResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getVideoCommentResponse(thisResponse);
            }
            if (response == null) {
                response = new VideoCommentResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            videoCommentsResponseListener.onVideoCommentsResponseListener(response);
        });
    }


    public static void videoDataById(final Context context, int method, String Url, JSONObject jsonObject) {
        new GetDataFromServerVolley(context, Url,jsonObject, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            VideoAgainstVideoIDResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getVideoAgainstVideoResponses(thisResponse);
            }
            if (response == null) {
                response = new VideoAgainstVideoIDResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            videoAgainstVideoIDListener.onVideoAgainstVideoIdResponse(response);
        });
    }

    public static void setVideoListData(VideoListResponseListener responseListener) {
        VideoApiHandler.videoListResponseListener = responseListener;
    }

    public static void setVideoAgainstSoundListData(videoAgainstSoundResponseListener responseListener) {
        VideoApiHandler.videoAgainstSoundResponseListener = responseListener;
    }

    public static void setVideoAgainstVideoID(VideoAgainstVideoIDListener responseListener) {
        VideoApiHandler.videoAgainstVideoIDListener = responseListener;
    }

    public static void setVideoCommentsData(VideoCommentsResponseListener responseListener) {
        VideoApiHandler.videoCommentsResponseListener = responseListener;
    }
}

