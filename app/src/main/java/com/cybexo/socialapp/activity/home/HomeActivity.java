package com.cybexo.socialapp.activity.home;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.home.HomeFragment;
import com.cybexo.socialapp.fragments.notifications.NotificationFragment;
import com.cybexo.socialapp.fragments.profile.MyProfileFragment;
import com.cybexo.socialapp.fragments.search.SearchFragment;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.handler.NotificationHandler;
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.model.notification.NotificationCountModel;
import com.cybexo.socialapp.utils.Utils;
import com.cybexo.socialapp.videoEditingModule.AddVideoRecordingCameraActivity;
import com.google.firebase.messaging.FirebaseMessaging;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Objects;

public class HomeActivity extends AppCompatActivity implements View.OnClickListener {
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 88888;
    ImageView imgBottomHome, imgBottomSearch, imgBottomVideo,
            imgBottomNotification, imgBottomProfile;
    private String TAG = " HomeActivity ";
    int currentTAb = 1;
    @SuppressLint("StaticFieldLeak")
    public static TextView textNotificationCount;
    int mNotificationCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        initUI();
    }

    private void initUI() {
        Utils.showLoger(TAG);
        initView();
        initListener();
        changeICons(1);
        loadData();
        getFirebaseMessagingToken();
        Utils.changeUserOnlineStatus(getApplicationContext(), 1);
    }

    private void initView() {
        imgBottomHome = findViewById(R.id.imgBottomHome);
        imgBottomVideo = findViewById(R.id.imgBottomVideo);
        imgBottomSearch = findViewById(R.id.imgBottomSearch);
        imgBottomProfile = findViewById(R.id.imgBottomProfile);
        textNotificationCount = findViewById(R.id.notification_badge);
        imgBottomNotification = findViewById(R.id.imgBottomNotification);
    }

    private void initListener() {
        imgBottomHome.setOnClickListener(this);
        imgBottomVideo.setOnClickListener(this);
        imgBottomSearch.setOnClickListener(this);
        imgBottomProfile.setOnClickListener(this);
        imgBottomNotification.setOnClickListener(this);

    }

    public void getFirebaseMessagingToken() {
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        Utils.showLoger("Fetching FCM registration token failed" + task.getException());
                        return;
                    }
                    if (null != task.getResult()) {
                        String newFcmTOKEN = Objects.requireNonNull(task.getResult());
                        String oldFcmTOKEN = Utils.retrieveValuesFromSharedPreferences(this, Constants.FCMTOKEN);
                        Utils.showLoger("FcmToken : " + newFcmTOKEN);
                        if (!newFcmTOKEN.equals(oldFcmTOKEN)) {
                            Utils.showLoger("Token Not Same");
                            Utils.storeValuesInSharedPreferences(this, Constants.FCMTOKEN, newFcmTOKEN);
                            updateNewFcmToken(newFcmTOKEN);
                        }

                    }
                });
    }

    private void updateNewFcmToken(String fcmToken) {
        CommonApiHandler.setCommonResponse(response -> {

            if (!response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getMessage() != null) {
                    Utils.showToast(this, "Error " + response.getMessage());
                } else {
                    Utils.showToast(this, "Error " + Constants.Connection_Error);
                }
            }
        });
        try {

            JSONObject object = new JSONObject();
            object.put("fcm_token", fcmToken);
            CommonApiHandler.commonResponse(this, object, AppURL.UPDATE_FCM_TOKEN, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    private void loadData() {

        NotificationHandler.setNotificationCountResponseData(response -> {
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getNotificationUnreadCount() != null) {
                    mNotificationCount = response.getNotificationUnreadCount();
                    Utils.showLoger("Notification Count " + mNotificationCount);
                    setupBadgeNotification();
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(this, "Error " + response.getMessage());
                } else {
                    Utils.showToast(this, "Error " + Constants.Connection_Error);
                }
            }
        });


        NotificationHandler.notificationCountResponseData(this, Request.Method.POST, AppURL.UNREAD_NOTIFICATION_COUNT, new JSONObject());

    }

    public void setupBadgeNotification() {

        if (textNotificationCount != null) {
            if (mNotificationCount == 0) {
                if (textNotificationCount.getVisibility() != View.GONE) {
                    textNotificationCount.setVisibility(View.GONE);
                }
            } else {
               // textNotificationCount.setText(String.valueOf(Math.min(mNotificationCount, 99)));
                textNotificationCount.setText(String.valueOf((mNotificationCount+1)));
                if (textNotificationCount.getVisibility() != View.VISIBLE) {
                    textNotificationCount.setVisibility(View.VISIBLE);
                }
            }
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBottomHome:
                if (currentTAb != 1) {
                    changeICons(1);
                }
                break;
            case R.id.imgBottomSearch:
                if (currentTAb != 2) {
                    changeICons(2);
                }
                break;
            case R.id.imgBottomVideo:
                if (currentTAb != 3) {
                    changeICons(3);
                }
                break;
            case R.id.imgBottomNotification:
                if (currentTAb != 4) {
                    if (Utils.isUserLogin(this)) {
                        changeICons(4);
                    } else {
                        Utils.showAuthDialog(this, false);
                    }

                }
                break;
            case R.id.imgBottomProfile:
                if (currentTAb != 5) {
                    if (Utils.isUserLogin(this)) {
                        changeICons(5);
                    } else {
                        Utils.showAuthDialog(this, false);
                    }
                }
                break;

        }
    }

    private void replaceFragment(Fragment fragment) {

        Utils.switchToFragment(HomeActivity.this, fragment);
    }

    private void changeICons(int currentTAb) {
        this.currentTAb = currentTAb;
        if (currentTAb == 1) {
            imgBottomHome.setImageResource(R.drawable.ic_home_active);
            imgBottomSearch.setImageResource(R.drawable.ic_search_inactive);
            imgBottomVideo.setImageResource(R.drawable.ic_center);
            imgBottomNotification.setImageResource(R.drawable.ic_notofication);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_inactive);
            replaceFragment(HomeFragment.newInstance());
        } else if (currentTAb == 2) {
            imgBottomHome.setImageResource(R.drawable.ic_home_inactive);
            imgBottomSearch.setImageResource(R.drawable.ic_search_active);
            imgBottomVideo.setImageResource(R.drawable.ic_center);
            imgBottomNotification.setImageResource(R.drawable.ic_notofication);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_inactive);
            replaceFragment(SearchFragment.newInstance());

        } else if (currentTAb == 3) {
            imgBottomHome.setImageResource(R.drawable.ic_home_inactive);
            imgBottomSearch.setImageResource(R.drawable.ic_search_inactive);
            imgBottomVideo.setImageResource(R.drawable.ic_center);
            imgBottomNotification.setImageResource(R.drawable.ic_notofication);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_inactive);
            FragmentManager fm = getSupportFragmentManager();
            for (int i = 0; i < fm.getBackStackEntryCount(); ++i) {
                fm.popBackStack();
            }
       checkPermission();
//            replaceFragment(HomeFragment.newInstance());
        } else if (currentTAb == 4) {
            imgBottomHome.setImageResource(R.drawable.ic_home_inactive);
            imgBottomSearch.setImageResource(R.drawable.ic_search_inactive);
            imgBottomVideo.setImageResource(R.drawable.ic_center);
            imgBottomNotification.setImageResource(R.drawable.ic_notofication_active);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_inactive);
            replaceFragment(NotificationFragment.newInstance());
//            replaceFragment(HomeFragment.newInstance());
        } else if (currentTAb == 5) {
            imgBottomHome.setImageResource(R.drawable.ic_home_inactive);
            imgBottomSearch.setImageResource(R.drawable.ic_search_inactive);
            imgBottomVideo.setImageResource(R.drawable.ic_center);
            imgBottomNotification.setImageResource(R.drawable.ic_notofication);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_active);
            replaceFragment(MyProfileFragment.newInstance());
        }
    }


    

    @Override
    protected void onPostResume() {
        super.onPostResume();
        if (currentTAb == 3) {
            changeICons(1);
        }
        Utils.changeUserOnlineStatus(getApplicationContext(), 1);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Utils.showLoger("onDestroy home");
        try {
            CommonApiHandler.setCommonResponse(response -> {
            });
            JSONObject object = new JSONObject();
            object.put("online", 0);
            CommonApiHandler.commonResponse(this, object, AppURL.ONLINE_STATUS_URL, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        Utils.showLoger("onDestroy home");
        Utils.showLoger("app is in forground  " + Utils.isAppIsInBackground(this));
        Utils.changeUserOnlineStatus(getApplicationContext(), 0);
    }


    private void checkPermission() {
        // request camera permission if it has not been grunted.
        if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED ||
                checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED ||
                checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
        ) {

            requestPermissions(new String[]{Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO, Manifest.permission.WRITE_EXTERNAL_STORAGE}, CAMERA_PERMISSION_REQUEST_CODE);

            onCreateActivity();
        } else {
            onCreateActivity();
        }

    }

    private void onCreateActivity() {
        Intent intent = new Intent(HomeActivity.this, AddVideoRecordingCameraActivity.class);
        startActivity(intent);
        overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == CAMERA_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(HomeActivity.this, "permission has been grunted.", Toast.LENGTH_SHORT).show();
                onCreateActivity();
            } else {
                Toast.makeText(HomeActivity.this, "[WARN] permission is not grunted.", Toast.LENGTH_SHORT).show();
                changeICons(1);
            }
        }
    }
}