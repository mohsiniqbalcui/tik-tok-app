package com.cybexo.socialapp.handler;

import android.content.Context;

import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.UserListResponseListener;
import com.cybexo.socialapp.model.UserListResponse;
import com.cybexo.socialapp.volley.GetDataFromServerVolley;
import com.cybexo.socialapp.volley.VolleyUtils;

import org.json.JSONObject;

public class UserListHandler {

    private static UserListResponseListener userListResponseListener;

    public static void userResponseData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            UserListResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getUserListResponse(thisResponse);
            }
            if (response == null) {
                response = new UserListResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            userListResponseListener.onUserResponseListener(response);
        });
    }

    public static void setUserResponseData(UserListResponseListener userResponseListener) {

        UserListHandler.userListResponseListener = userResponseListener;
    }
}
