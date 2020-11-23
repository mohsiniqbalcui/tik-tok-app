package com.cybexo.socialapp.activity.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.fragments.home.HomeFragment;
import com.cybexo.socialapp.fragments.notifications.NotificationFragment;
import com.cybexo.socialapp.fragments.profile.MyProfileFragment;
import com.cybexo.socialapp.fragments.search.SearchFragment;
import com.cybexo.socialapp.utils.Utils;
import com.cybexo.socialapp.videoEditingModule.AddVideoRecordingCameraActivity;

public class HomeActivity extends AppCompatActivity implements View.OnClickListener {
    ImageView imgBottomHome, imgBottomSearch, imgBottomVideo,
            imgBottomNotification, imgBottomProfile;
    private String TAG = " HomeActivity ";
    int currentTAb = 1;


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




        
    }

    private void initView() {
        imgBottomHome = findViewById(R.id.imgBottomHome);
        imgBottomVideo = findViewById(R.id.imgBottomVideo);
        imgBottomSearch = findViewById(R.id.imgBottomSearch);
        imgBottomProfile = findViewById(R.id.imgBottomProfile);
        imgBottomNotification = findViewById(R.id.imgBottomNotification);
    }

    private void initListener() {
        imgBottomHome.setOnClickListener(this);
        imgBottomVideo.setOnClickListener(this);
        imgBottomSearch.setOnClickListener(this);
        imgBottomProfile.setOnClickListener(this);
        imgBottomNotification.setOnClickListener(this);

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
            imgBottomVideo.setImageResource(R.drawable.ic_logo_);
            imgBottomNotification.setImageResource(R.drawable.ic_notification_inactive);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_inactive);
            replaceFragment(HomeFragment.newInstance());
        } else if (currentTAb == 2) {
            imgBottomHome.setImageResource(R.drawable.ic_home_inactive);
            imgBottomSearch.setImageResource(R.drawable.ic_search_active);
            imgBottomVideo.setImageResource(R.drawable.ic_logo_);
            imgBottomNotification.setImageResource(R.drawable.ic_notification_inactive);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_inactive);
            replaceFragment(SearchFragment.newInstance());

        } else if (currentTAb == 3) {
            imgBottomHome.setImageResource(R.drawable.ic_home_inactive);
            imgBottomSearch.setImageResource(R.drawable.ic_search_inactive);
            imgBottomVideo.setImageResource(R.drawable.ic_logo_);
            imgBottomNotification.setImageResource(R.drawable.ic_notification_inactive);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_inactive);
            FragmentManager fm = getSupportFragmentManager();
            for(int i = 0; i < fm.getBackStackEntryCount(); ++i) {
                fm.popBackStack();
            }
            Intent intent = new Intent(HomeActivity.this, AddVideoRecordingCameraActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
//            replaceFragment(HomeFragment.newInstance());
        } else if (currentTAb == 4) {
            imgBottomHome.setImageResource(R.drawable.ic_home_inactive);
            imgBottomSearch.setImageResource(R.drawable.ic_search_inactive);
            imgBottomVideo.setImageResource(R.drawable.ic_logo_);
            imgBottomNotification.setImageResource(R.drawable.ic_notification_active);
            imgBottomProfile.setImageResource(R.drawable.ic_profile_inactive);
            replaceFragment(NotificationFragment.newInstance());
//            replaceFragment(HomeFragment.newInstance());
        } else if (currentTAb == 5) {
            imgBottomHome.setImageResource(R.drawable.ic_home_inactive);
            imgBottomSearch.setImageResource(R.drawable.ic_search_inactive);
            imgBottomVideo.setImageResource(R.drawable.ic_logo_);
            imgBottomNotification.setImageResource(R.drawable.ic_notification_inactive);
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
    }
}