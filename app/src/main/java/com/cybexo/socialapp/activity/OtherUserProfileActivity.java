package com.cybexo.socialapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.bumptech.glide.Glide;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.common.BaseActivity;
import com.cybexo.socialapp.activity.PrivacySettings.FollowersAndFollowingListActivity;
import com.cybexo.socialapp.adapter.profile.VideosAdapter;
import com.cybexo.socialapp.chatkotline.AppConstants;
import com.cybexo.socialapp.chatkotline.ChatActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.handler.UserApiHandler;
import com.cybexo.socialapp.interfaces.CommonResponseListener;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.common.CommonResponse;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import hb.xvideoplayer.MxVideoPlayer;
import hb.xvideoplayer.MxVideoPlayerWidget;

public class OtherUserProfileActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " OtherUserProfileActivity ";

    TextView txtPageTitle, txtUserName, txtFollowingCount,
             txtFollowerCount, txtLikesCount, txtBio;

    MxVideoPlayerWidget videoPlayerWidget;
    ArrayList<VideoModel> videosDataList;
    ImageView imgFollowStatus, imgBack;
    RelativeLayout layoutFollowStatus;
    CircleImageView imgUserProfile;
    RecyclerView recyclerView;
    private int userID;
    Button btnMessage;
    LinearLayout layoutFollowers, layoutFollowing, layoutTotalLikes;
    User user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_other_user_profile);
        userID = getIntent().getIntExtra(Constants.ARG_PARAM1, 0);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG + " user id " + userID);
        initView();
        loadData();
    }


    private void initView() {
        txtBio = findViewById(R.id.txtBio);
        imgBack = findViewById(R.id.imgBack);
        btnMessage = findViewById(R.id.btnMessage);
        txtUserName = findViewById(R.id.txtUserName);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        recyclerView = findViewById(R.id.recyclerView);
        txtLikesCount = findViewById(R.id.txtLikesCount);
        imgUserProfile = findViewById(R.id.imgUserProfile);
        imgFollowStatus = findViewById(R.id.imgFollowStatus);
        layoutFollowers = findViewById(R.id.layoutFollowers);
        layoutFollowing = findViewById(R.id.layoutFollowing);
        layoutTotalLikes = findViewById(R.id.layoutTotalLikes);
        txtFollowerCount = findViewById(R.id.txtFollowerCount);
        videoPlayerWidget = findViewById(R.id.mpw_video_player);
        txtFollowingCount = findViewById(R.id.txtFollowingCount);
        layoutFollowStatus = findViewById(R.id.layoutFollowStatus);
        intiClickListener();

    }

    private void intiClickListener() {
        imgBack.setOnClickListener(this);
        btnMessage.setOnClickListener(this);
        layoutFollowing.setOnClickListener(this);
        layoutFollowers.setOnClickListener(this);
        layoutFollowStatus.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                finish();
                overridePendingTransition(R.anim.dialog_slide_bottom, R.anim.dialog_slide_bottom);
                break;
            case R.id.btnMessage:
                if (Utils.isUserLogin(this)) {
                    openChatActivity();
                } else {

                }
                break;
            case R.id.layoutFollowStatus:
                if (Utils.isUserLogin(this)) {
                    follow_unFollowUser();
                } else {
                    Utils.showAuthDialog(this, false);
                }
                break;
            case R.id.layoutFollowing:

                startActivity(new Intent(OtherUserProfileActivity.this, FollowersAndFollowingListActivity.class).putExtra(Constants.ARG_PARAM1, String.valueOf(userID)).putExtra(Constants.ARG_PARAM2, true));
                break;
            case R.id.layoutFollowers:
                startActivity(new Intent(OtherUserProfileActivity.this, FollowersAndFollowingListActivity.class).putExtra(Constants.ARG_PARAM1, String.valueOf(userID)).putExtra(Constants.ARG_PARAM2, false));

                break;
        }
    }


    private void follow_unFollowUser() {
        try {
            CommonApiHandler.setCommonResponse(new CommonResponseListener() {
                @Override
                public void onCommonResponseListener(CommonResponse response) {
                    if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        if (user.getIs_follow() == 1) {
                            imgFollowStatus.setImageResource(R.drawable.ic_add_user);
                            user.setIs_follow(0);
                        } else {
                            imgFollowStatus.setImageResource(R.drawable.ic_following_user);
                            user.setIs_follow(1);
                        }
                    } else {
                        if (response.getMessage() != null) {
                            Utils.showToast(OtherUserProfileActivity.this, "Error " + response.getMessage());
                        } else {
                            Utils.showToast(OtherUserProfileActivity.this, "Error " + Constants.Connection_Error);
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("user_id", user.getId());
            if (user.getIs_follow() == 1) {
                object.put("status", 0);
            } else {
                object.put("status", 1);
            }
            CommonApiHandler.commonResponse(OtherUserProfileActivity.this, object, AppURL.FOLLOW_UNFOLLOW_USER, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(R.anim.dialog_slide_bottom, R.anim.dialog_slide_bottom);
    }


    protected void loadData() {
        showProgressDialog(true);
        try {
            UserApiHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse userResponse) {
                    showProgressDialog(false);
                    if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        if (userResponse.getData() != null) {
                            user = userResponse.getData();
                            setUserData(user);
                        } else {
                            if (userResponse.getMessage() != null) {
                                Utils.showToast(OtherUserProfileActivity.this, userResponse.getMessage());
                            } else {
                                Utils.showToast(OtherUserProfileActivity.this, getString(R.string.error_msg_unknown));
                            }
                        }
                    } else {
                        if (userResponse.getMessage() != null) {
                            Utils.showToast(OtherUserProfileActivity.this, userResponse.getMessage());
                        } else {
                            Utils.showToast(OtherUserProfileActivity.this, getString(R.string.error_msg_unknown));
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", userID);
            UserApiHandler.UserProfile(OtherUserProfileActivity.this, Request.Method.POST, AppURL.USER_PROFILE, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void setUserData(User user) {

        if (user.getCover_video() != null)
            playProfileVideo(AppURL.STORAGE_BASEURL + user.getCover_video());

        if (user.getUsername() != null)
            txtUserName.setText(user.getUsername());

        if (user.getDescription() != null)
            txtBio.setText(user.getDescription());

        if (user.getFollowers_count() != null)
            txtFollowerCount.setText(user.getFollowers_count());

        if (user.getFollowing_count() != null)
            txtFollowingCount.setText(user.getFollowing_count());

        if (user.getLikes_count() != null)
            txtLikesCount.setText(user.getLikes_count());

        if (user.getIs_follow() == 1) {
            imgFollowStatus.setImageResource(R.drawable.ic_following_user);
        } else {
            imgFollowStatus.setImageResource(R.drawable.ic_add_user);
        }

        Glide
                .with(this)
                .load(AppURL.STORAGE_BASEURL + user.getProfile_image())
                .centerCrop()
                .placeholder(R.drawable.ic_user_profile_orange)
                .into(imgUserProfile);

        if (user.getVideos() != null) {
            videosDataList = user.getVideos();
            populateData();
        }


    }

    protected void populateData() {
        Utils.showLoger("videosDataList "+videosDataList.size());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(videosDataList, this);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(false);
        recyclerView.setAdapter(adapter);
    }


    private void playProfileVideo(String url) {
        Utils.showLoger("url  .. " + url);
        videoPlayerWidget.autoStartPlay(url, MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
        videoPlayerWidget.mBackButton.setVisibility(View.INVISIBLE);
    }


    private void openChatActivity() {
        Intent intent = new Intent(OtherUserProfileActivity.this, ChatActivity.class);
        intent.putExtra(AppConstants.USER_NAME, user.getName());
        intent.putExtra(AppConstants.USER_ID, user.getUser_firebase_id());// other user firebase
        intent.putExtra(Constants.USERNAME, Utils.retrieveValuesFromSharedPreferences(this, Constants.USERNAME));
        intent.putExtra(Constants.USERID, Utils.retrieveValuesFromSharedPreferences(this, Constants.USERID));
        startActivity(intent);
    }

}