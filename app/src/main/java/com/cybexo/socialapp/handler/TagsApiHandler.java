package com.cybexo.socialapp.handler;

import android.content.Context;

import com.android.volley.VolleyError;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.BannerResponseListener;
import com.cybexo.socialapp.interfaces.ServerResponseListener;
import com.cybexo.socialapp.interfaces.TagsListResponseListener;
import com.cybexo.socialapp.model.common.BannerResponse;
import com.cybexo.socialapp.model.common.TagListResponse;
import com.cybexo.socialapp.volley.GetDataFromServerVolley;
import com.cybexo.socialapp.volley.VolleyUtils;

import org.json.JSONObject;


public class TagsApiHandler {
    private static TagsListResponseListener tagsListResponseListener;

    public static void tagsListResponseData(final Context context, int method, String Url) {
        new GetDataFromServerVolley(context, Url, new JSONObject(), method,
                new ServerResponseListener() {
                    @Override
                    public void onResponse(boolean isTimeOutError, boolean isError, String msg, String thisResponse, VolleyError volleyError) {
                        TagListResponse response = null;
                        if (!isError && !isTimeOutError) {
                            response = VolleyUtils.getTagListResponse(thisResponse);
                        }
                        if (response == null) {
                            response = new TagListResponse();
                            if (isTimeOutError) {
                                response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                            } else {
                                response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                            }
                        }
                        tagsListResponseListener.onTagsListResponseListener(response);
                    }
                });
    }

    public static void setTagsListResponseData(TagsListResponseListener responseData) {

        TagsApiHandler.tagsListResponseListener = responseData;
    }
}

