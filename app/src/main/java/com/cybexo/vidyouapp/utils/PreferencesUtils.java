package com.cybexo.vidyouapp.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

public class PreferencesUtils {
    private static PreferencesUtils mInstance;
    private static SharedPreferences preferences;
    private static SharedPreferences.Editor editor;

    private static final String PREF_NAME = "socialapp";

    private PreferencesUtils(Context mContext) {
        preferences = mContext.getSharedPreferences(PREF_NAME, Activity.MODE_PRIVATE);
        editor = preferences.edit();
    }

    public static synchronized PreferencesUtils getInstance(Context mContext) {
        if (mInstance == null) {
            mInstance = new PreferencesUtils(mContext);
        }
        return mInstance;
    }

    public void putString(String key, String value) {
        editor.putString(key, value).commit();
    }

    public String getString(String key, String defValue) {
        return preferences.getString(key, defValue);
    }

    public void putInt(String key, int value) {
        editor.putInt(key, value).commit();
    }

    public int getInt(String key, int defValue) {
        return preferences.getInt(key, defValue);
    }

    public void clearPreferences() {
        if (editor != null) {
            editor.clear().commit();
        }
    }
     public void getFCMToken(){

     }

}
