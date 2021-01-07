package com.cybexo.vidyouapp.handler;

import android.content.Context;

import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.interfaces.BannerResponseListener;
import com.cybexo.vidyouapp.model.common.BannerResponse;
import com.cybexo.vidyouapp.volley.GetDataFromServerVolley;
import com.cybexo.vidyouapp.volley.VolleyUtils;

import org.json.JSONObject;


public class BannerHandler {
    private static BannerResponseListener bannerResponseListener;

    public static void bannerResponseData(final Context context, int method, String Url) {
        new GetDataFromServerVolley(context, Url, new JSONObject(), method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            BannerResponse response = null;
            if (!isError && !isTimeOutError ) {
                response = VolleyUtils.getBannerResponse(thisResponse);
            }
            if (response == null) {
                response = new BannerResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            bannerResponseListener.onBannerResponseListener(response);
        });
    }

    public static void setBannerResponseData(BannerResponseListener bannerResponseListener) {

        BannerHandler.bannerResponseListener = bannerResponseListener;
    }
}

