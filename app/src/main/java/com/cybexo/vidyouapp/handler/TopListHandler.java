package com.cybexo.vidyouapp.handler;

import android.content.Context;

import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.interfaces.TopListResponseListener;
import com.cybexo.vidyouapp.model.TopListResponse;
import com.cybexo.vidyouapp.volley.GetDataFromServerVolley;
import com.cybexo.vidyouapp.volley.VolleyUtils;

import org.json.JSONObject;

public class TopListHandler {

    private static TopListResponseListener topListResponseListener;

    public static void topResponseData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            TopListResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getTopListResponse(thisResponse);
            }
            if (response == null) {
                response = new TopListResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            topListResponseListener.onTopListResponseListener(response);
        });
    }

    public static void setTopResponseData(TopListResponseListener topResponseListener) {

        TopListHandler.topListResponseListener = topResponseListener;
    }
}
