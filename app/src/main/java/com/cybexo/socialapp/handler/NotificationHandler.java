package com.cybexo.socialapp.handler;

import android.content.Context;

import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.NotificationListListener;
import com.cybexo.socialapp.model.notification.NotificationListResponse;
import com.cybexo.socialapp.volley.GetDataFromServerVolley;
import com.cybexo.socialapp.volley.VolleyUtils;

import org.json.JSONObject;

public class NotificationHandler {

    private static NotificationListListener notificationListListener;

    public static void notificationResponseData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            NotificationListResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getNotificationListResponse(thisResponse);
            }
            if (response == null) {
                response = new NotificationListResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            notificationListListener.onNotificationResponseListener(response);
        });
    }

    public static void setNotificationResponseData(NotificationListListener notificationResponseData) {

        NotificationHandler.notificationListListener = notificationResponseData;
    }
}
