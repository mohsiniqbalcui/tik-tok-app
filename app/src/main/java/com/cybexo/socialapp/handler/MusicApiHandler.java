package com.cybexo.socialapp.handler;

import android.content.Context;

import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.MusicCategoryListResponseListener;
import com.cybexo.socialapp.interfaces.SoundMainCategoryResponseListener;
import com.cybexo.socialapp.interfaces.SpecificCategoryMusicListResponseListener;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.SoundMainCategoryResponse;
import com.cybexo.socialapp.model.common.SpecificCategoryResponse;
import com.cybexo.socialapp.model.response.MusicCategoryResponse;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.volley.GetDataFromServerVolley;
import com.cybexo.socialapp.volley.VolleyUtils;

import org.json.JSONObject;


public class MusicApiHandler {
    private static MusicCategoryListResponseListener musicCategoryListResponseListener;
    private static SpecificCategoryMusicListResponseListener specificCategoryMusicListResponseListener;
    private static SoundMainCategoryResponseListener soundMainCategoryResponseListener;
// api cal
    public static void MusicCategoryListData(final Context context, int method, String Url) {
        new GetDataFromServerVolley(context, Url, new JSONObject(), method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            MusicCategoryResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getMusicCategoryResponse(thisResponse);
            }
            if (response == null) {
                response = new MusicCategoryResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            musicCategoryListResponseListener.onMusicCategoryListResponseListener(response);
        });
    }

    public static void SpecificCategoryMusicListData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            SpecificCategoryResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getSpecificCategoryResponse(thisResponse);
            }
            if (response == null) {
                response = new SpecificCategoryResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            specificCategoryMusicListResponseListener.onMusicCategoryListResponseListener(response);
        });
    }

    public static void soundMainCategoryData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            SoundMainCategoryResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getSoundMainCategoryResponse(thisResponse);
            }
            if (response == null) {
                response = new SoundMainCategoryResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            soundMainCategoryResponseListener.onSoundMainCategoryResponseListener(response);
        });
    }



    // response interface
    public static void setSoundMainCategoryData(SoundMainCategoryResponseListener soundMainCategoryResponseListener) {
        MusicApiHandler.soundMainCategoryResponseListener = soundMainCategoryResponseListener;
    }

    public static void setMusicCategoryListData(MusicCategoryListResponseListener musicCategoryListResponseListener) {
        MusicApiHandler.musicCategoryListResponseListener = musicCategoryListResponseListener;
    }

    public static void setSpecificCategoryMusicListData(SpecificCategoryMusicListResponseListener specificCategoryMusicListResponseListener) {
        MusicApiHandler.specificCategoryMusicListResponseListener = specificCategoryMusicListResponseListener;
    }
}

