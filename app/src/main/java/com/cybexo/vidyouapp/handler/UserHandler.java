package com.cybexo.vidyouapp.handler;

import android.content.Context;

import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.interfaces.UserResponseListener;
import com.cybexo.vidyouapp.model.user.User;
import com.cybexo.vidyouapp.volley.GetDataFromServerVolley;
import com.cybexo.vidyouapp.volley.VolleyUtils;

import org.json.JSONObject;


public class UserHandler {
    private static UserResponseListener userResponseListener;
// api call
    public static void UserProfile(final Context context, int method, String Url, JSONObject jsonObject) {

        new GetDataFromServerVolley(context, Url, jsonObject, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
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
        });
    }

    public static void setUserProfile(UserResponseListener userResponseListener) {

        UserHandler.userResponseListener = userResponseListener;
    }
}

