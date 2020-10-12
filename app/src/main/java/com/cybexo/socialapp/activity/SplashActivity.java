package com.cybexo.socialapp.activity;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.auth.AuthActivity;
import com.cybexo.socialapp.activity.auth.SocialLoginActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.CommonResponseListener;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.common.CommonResponse;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

import org.json.JSONException;
import org.json.JSONObject;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SplashActivity extends AppCompatActivity {
    String android_id = "", myId = "";
    ImageView logo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        android_id = Utils.getDiviceId(this);
        logo = findViewById(R.id.logo);
        YoYo.with(Techniques.ZoomIn)
                .duration(500)
                .repeat(0)
                .playOn(logo);
        printHashKey(this);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!Utils.retrieveValuesFromSharedPreferences(SplashActivity.this, Constants.USERTOKEN).isEmpty()
                        && !Utils.retrieveValuesFromSharedPreferences(SplashActivity.this, Constants.USERID).isEmpty()) {
                    myId = Utils.retrieveValuesFromSharedPreferences(SplashActivity.this, Constants.USERID);
                    fetchUserdata(myId);
                } else {
                    startAuthActivity();
                    finish();
                }
            }
        }, 1000);


    }

    private void startAuthActivity() {
        startActivity(new Intent(SplashActivity.this, SocialLoginActivity.class));
    }
    public static void printHashKey(Context pContext) {
        try {
            PackageInfo info = pContext.getPackageManager().getPackageInfo(pContext.getPackageName(), PackageManager.GET_SIGNATURES);
            for (Signature signature : info.signatures) {
                MessageDigest md = MessageDigest.getInstance("SHA");
                md.update(signature.toByteArray());
                String hashKey = new String(Base64.encode(md.digest(), 0));
                Log.i("printHashKey()",  hashKey);
            }
        } catch (NoSuchAlgorithmException e) {
            Log.e( "printHashKey()", e.getMessage());
        } catch (Exception e) {
            Log.e( "printHashKey()", e.getMessage());
        }
    }
    private void fetchUserdata(String myId) {
        Utils.hideKeyboardFrom(SplashActivity.this);
        try {
            UsersHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse userResponse) {
                    if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        if (userResponse.getData() != null) {
                            startActivity(new Intent(SplashActivity.this, HomeActivity.class));
                            finish();
                        } else {
                            startAuthActivity();
                        }
                    } else {
                        startAuthActivity();
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", myId);
            UsersHandler.UserProfile(SplashActivity.this, Request.Method.POST, AppURL.USER_PROFILE, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }


    private void registerApp() {
        try {
            CommonApiHandler.setCommonResponse(new CommonResponseListener() {
                @Override
                public void onCommonResponseListener(CommonResponse response) {
                    if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    } else {
                        if (response.getMessage() != null) {
                            Utils.showToast(SplashActivity.this, "Error " + response.getMessage());
                        } else {
                            Utils.showToast(SplashActivity.this, "Error " + Constants.Connection_Error);
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("device_id", android_id);
            CommonApiHandler.commonResponse(SplashActivity.this, object, AppURL.CHECK_LOGIN, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}


