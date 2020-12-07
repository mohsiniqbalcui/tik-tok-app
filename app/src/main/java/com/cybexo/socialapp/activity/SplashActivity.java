package com.cybexo.socialapp.activity;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.auth.SocialLoginActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.activity.videos.VideoPlayFromNotificationActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.handler.UserHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

import org.json.JSONException;
import org.json.JSONObject;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import static com.cybexo.socialapp.constants.Constants.TYPE_COMMENT_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_FOLLOW_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_LIKE_NOTIFICATION;
import static com.cybexo.socialapp.services.App.FCM_CHANNEL_ID;

public class SplashActivity extends AppCompatActivity {
    String android_id = "", myId = "";
    ImageView logo;
    String TAG = " SplashActivity ";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        intiUi();


    }

    private void intiUi() {
        android_id = Utils.getDiviceId(this);
        logo = findViewById(R.id.logo);
        animateLogo();
//        printHashKey(this);
        checkNavigationFlow();
    }

    private void animateLogo() {
        YoYo.with(Techniques.ZoomIn)
                .duration(500)
                .repeat(0)
                .playOn(logo);
    }

    private void fetchUserdata(String myId) {
        Utils.hideKeyboardFrom(SplashActivity.this);
        try {
            UserHandler.setUserProfile(new UserResponseListener() {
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
            UserHandler.UserProfile(SplashActivity.this, Request.Method.POST, AppURL.USER_PROFILE, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    private void startAuthActivity() {
        startActivity(new Intent(SplashActivity.this, SocialLoginActivity.class));
        //startActivity(new Intent(SplashActivity.this, HomeActivity.class));
    }

    private void checkNavigationFlow() {
        if (getIntent().getExtras() != null) {
            for (String key : getIntent().getExtras().keySet()) {
                Object value = getIntent().getExtras().get(key);
                Utils.showLoger(TAG + "SplashActivity onCreate : " + key + " Value: " + value);
            }
            try {
                JSONObject objSender = null;
                objSender = new JSONObject(getIntent().getExtras().get("sender").toString());
                String username = objSender.getString("username");
                String title = objSender.getString("name");

                // if notification related to user
                String sender_id = getIntent().getExtras().getString("sender_id");


                // if notification related to video
                String video_id = getIntent().getExtras().getString("video_id");


                String typeID = getIntent().getExtras().getString("type_id");

                Utils.showLoger(TAG + " username JSONObject " + username);
                Utils.showLoger(TAG + " name JSONObject " + title);
                Utils.showLoger(TAG + "sender_id " + sender_id);
                Utils.showLoger(TAG + " id typeID " + typeID);

                switch (typeID) {
                    case TYPE_FOLLOW_NOTIFICATION:
                        Intent userIntent = new Intent(this, OtherUserProfileActivity.class);
                        userIntent.putExtra(Constants.ARG_PARAM1, sender_id);
                        startActivity(userIntent);

                        userIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        PendingIntent pendingIntent = PendingIntent.getActivity(this, 1, userIntent, PendingIntent.FLAG_ONE_SHOT);
                        break;
                    case TYPE_COMMENT_NOTIFICATION:
                    case TYPE_LIKE_NOTIFICATION: {
                        Intent videoIntent = new Intent(this, VideoPlayFromNotificationActivity.class);
                        videoIntent.putExtra(Constants.ARG_PARAM1, video_id);
                       // startActivity(videoIntent);
                        videoIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        PendingIntent videoPendingIntent = PendingIntent.getActivity(this, 1, videoIntent, PendingIntent.FLAG_ONE_SHOT);
                        break;
                    }

                }


            } catch (JSONException e) {
                e.printStackTrace();
            }

        } else {

        }

        new Handler().postDelayed(() -> {
            if (!Utils.retrieveValuesFromSharedPreferences(SplashActivity.this, Constants.USERTOKEN).isEmpty()
                    && !Utils.retrieveValuesFromSharedPreferences(SplashActivity.this, Constants.USERID).isEmpty()) {
                myId = Utils.retrieveValuesFromSharedPreferences(SplashActivity.this, Constants.USERID);
                fetchUserdata(myId);
            } else {
                startAuthActivity();
                finish();
            }
        }, 1000);

    }

    private void registerApp() {
        try {
            CommonApiHandler.setCommonResponse(response -> {

                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(SplashActivity.this, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(SplashActivity.this, "Error " + Constants.Connection_Error);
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

    public static void printHashKey(Context pContext) {
        try {
            PackageInfo info = pContext.getPackageManager().getPackageInfo(pContext.getPackageName(), PackageManager.GET_SIGNATURES);
            for (Signature signature : info.signatures) {
                MessageDigest md = MessageDigest.getInstance("SHA");
                md.update(signature.toByteArray());
                String hashKey = new String(Base64.encode(md.digest(), 0));
                Utils.showLoger(" printHashKey() " + hashKey);
            }
        } catch (NoSuchAlgorithmException e) {
            Utils.showLoger(" printHashKey() " + e.getMessage());
        } catch (Exception e) {
            Utils.showLoger(" printHashKey() " + e.getMessage());
        }
    }
}


