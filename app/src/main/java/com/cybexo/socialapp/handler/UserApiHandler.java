package com.cybexo.socialapp.handler;

import android.content.Context;

import com.android.volley.VolleyError;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.FollowerAndFollowingListResponseListener;
import com.cybexo.socialapp.interfaces.ServerResponseListener;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.response.FollowerAndFollowingResponse;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.volley.GetDataFromServerVolley;
import com.cybexo.socialapp.volley.VolleyUtils;

import org.json.JSONObject;


public class UserApiHandler {
    private static UserResponseListener userResponseListener;
    private static FollowerAndFollowingListResponseListener followerAndFollowingListResponseListener;

    public static void UserProfile(final Context context, int method, String Url, JSONObject jsonObject) {
        new GetDataFromServerVolley(context, Url, jsonObject, method, new ServerResponseListener() {
            @Override
            public void onResponse(boolean isTimeOutError, boolean isError, String msg, String thisResponse, VolleyError volleyError) {
                User.UserResponse userResponse = null;
                if (!isError && !isTimeOutError) {
                    userResponse = VolleyUtils.getSingleUserResponseData(thisResponse);
                }
                if (userResponse == null) {
                    userResponse = new User.UserResponse();
                    if (isTimeOutError) {
                        userResponse.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                    } else {
                        userResponse.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                    }
                }
                userResponseListener.onUserResponseListener(userResponse);
            }
        });
    }

    public static void FollowerAndFollowingList(final Context context, int method, String Url, JSONObject jsonObject) {
        new GetDataFromServerVolley(context, Url, jsonObject, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            FollowerAndFollowingResponse userResponse = null;
            if (!isError && !isTimeOutError) {
                userResponse = VolleyUtils.getFollowerAndFollowingResponse(thisResponse);
            }
            if (userResponse == null) {
                userResponse = new FollowerAndFollowingResponse();
                if (isTimeOutError) {
                    userResponse.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    userResponse.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            followerAndFollowingListResponseListener.onFollowerAndFollowingListResponseListener(userResponse);
        });
    }

    public static void setUserProfile(UserResponseListener userResponseListener) {
        UserApiHandler.userResponseListener = userResponseListener;
    }

    public static void setFollowerAndFollowingList(FollowerAndFollowingListResponseListener followerAndFollowingListResponseListener) {
        UserApiHandler.followerAndFollowingListResponseListener = followerAndFollowingListResponseListener;
    }
}

