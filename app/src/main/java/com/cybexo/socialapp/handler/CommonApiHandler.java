package com.cybexo.socialapp.handler;

import android.content.Context;

import com.android.volley.VolleyError;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.CommonResponseListener;
import com.cybexo.socialapp.interfaces.ServerResponseListener;
import com.cybexo.socialapp.model.common.CommonResponse;
import com.cybexo.socialapp.volley.GetDataFromServerVolley;
import com.cybexo.socialapp.volley.VolleyUtils;

import org.json.JSONObject;

public class CommonApiHandler {
    private static CommonResponseListener commonResponseListener;

    public static void commonResponse(final Context context, JSONObject jsonObject, String Url, int method) {

        new GetDataFromServerVolley(context, Url, jsonObject, method, new ServerResponseListener() {
            @Override
            public void onResponse(boolean isTimeOutError, boolean isError, String msg, String thisResponse, VolleyError volleyError) {
                CommonResponse response = null;
                if (!isError && !isTimeOutError) {
                    response = VolleyUtils.getCommenResponse(thisResponse);
                }
                if (response == null) {
                    response = new CommonResponse();
                    if (isTimeOutError) {
                        response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                        response.setMessage(context.getString(R.string.msg_time_out));
                    } else {
                        response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                        response.setMessage(context.getString(R.string.msg_server_error));
                    }
                }
                commonResponseListener.onCommonResponseListener(response);
            }
        });

    }

    public static void setCommonResponse(CommonResponseListener responseListener) {
        CommonApiHandler.commonResponseListener = responseListener;
    }


}
