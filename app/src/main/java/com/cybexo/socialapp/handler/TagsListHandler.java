package com.cybexo.socialapp.handler;

import android.content.Context;

import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.TagsListResponseListener;
import com.cybexo.socialapp.model.TagsListResponse;
import com.cybexo.socialapp.volley.GetDataFromServerVolley;
import com.cybexo.socialapp.volley.VolleyUtils;

import org.json.JSONObject;

public class TagsListHandler {

    private static TagsListResponseListener tagsListResponseListener;

    public static void tagsResponseData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            TagsListResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getTagsListResponse(thisResponse);
            }
            if (response == null) {
                response = new TagsListResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            tagsListResponseListener.onTagsListResponseListener(response);
        });
    }

    public static void setTagsResponseData(TagsListResponseListener tagsResponseListener) {

        TagsListHandler.tagsListResponseListener = tagsResponseListener;
    }
}
