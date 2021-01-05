package com.cybexo.vidyouapp.handler;

import android.content.Context;

import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.interfaces.NotificationCountListener;
import com.cybexo.vidyouapp.interfaces.NotificationListListener;
import com.cybexo.vidyouapp.model.notification.NotificationCountModel;
import com.cybexo.vidyouapp.model.notification.NotificationListResponse;
import com.cybexo.vidyouapp.volley.GetDataFromServerVolley;
import com.cybexo.vidyouapp.volley.VolleyUtils;

import org.json.JSONObject;

public class NotificationHandler {

    private static NotificationListListener notificationListListener;
    private static NotificationCountListener notificationCountListener;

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

    public static void notificationCountResponseData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            NotificationCountModel response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getNotificationCountModel(thisResponse);
            }
            if (response == null) {
                response = new NotificationCountModel();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            notificationCountListener.onNotificationCountResponseListener(response);
        });
    }

    public static void setNotificationResponseData(NotificationListListener notificationResponseData) {

        NotificationHandler.notificationListListener = notificationResponseData;
    }

    public static void setNotificationCountResponseData(NotificationCountListener notificationCountResponseData) {

        NotificationHandler.notificationCountListener = notificationCountResponseData;
    }
}
