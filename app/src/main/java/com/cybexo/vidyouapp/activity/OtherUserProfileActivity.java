package com.cybexo.vidyouapp.activity;

import android.annotation.SuppressLint;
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
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.chat.ChatActivity;
import com.cybexo.vidyouapp.adapter.profile.VideosAdapter;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.handler.CommonApiHandler;
import com.cybexo.vidyouapp.handler.UserHandler;
import com.cybexo.vidyouapp.handler.VideoApiHandler;
import com.cybexo.vidyouapp.model.common.VideoModel;
import com.cybexo.vidyouapp.model.user.User;
import com.cybexo.vidyouapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import hb.xvideoplayer.MxVideoPlayer;
import hb.xvideoplayer.MxVideoPlayerWidget;

public class OtherUserProfileActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " OtherUserProfileActivity ";

    TextView txtPageTitle, txtUserName, txtFollowingCount,
            txtFollowerCount, txtLikesCount, txtBio, txtLikedVideo, txtMyVideo;

    LinearLayout layoutFollower, layoutFollowing;

    MxVideoPlayerWidget videoPlayerWidget;
    ArrayList<VideoModel> videosDataList;
    RelativeLayout layoutFollowStatus;
    CircleImageView imgUserProfile;
    RecyclerView recyclerView;
    private String userID;
    Button btnMessage;
    ImageView imgBack, imgFollowStatus;
    User user;
    ArrayList<VideoModel> likedVideoDataList;
    public String myId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_other_user_profile);


        userID = getIntent().getStringExtra(Constants.ARG_PARAM1);
        Utils.showLoger("OtherUserProfileActivity receiver_id "+ userID);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG);
        initView();
        loadData();
        setMyVideoButtonProperty();
    }


    private void initView() {
        txtBio = findViewById(R.id.txtBio);
        imgBack = findViewById(R.id.imgBack);
        txtMyVideo = findViewById(R.id.txtMyVideo);
        btnMessage = findViewById(R.id.btnMessage);
        txtUserName = findViewById(R.id.txtUserName);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        recyclerView = findViewById(R.id.recyclerView);
        txtLikesCount = findViewById(R.id.txtLikesCount);
        txtLikedVideo = findViewById(R.id.txtLikedVideo);
        layoutFollower = findViewById(R.id.layoutFollower);
        layoutFollowing = findViewById(R.id.layoutFollowing);
        imgUserProfile = findViewById(R.id.imgUserProfile);
        imgFollowStatus = findViewById(R.id.imgFollowStatus);
        txtFollowerCount = findViewById(R.id.txtFollowerCount);
        txtFollowingCount = findViewById(R.id.txtFollowingCount);
        layoutFollowStatus = findViewById(R.id.layoutFollowStatus);
        videoPlayerWidget = findViewById(R.id.mpw_video_player);
        txtPageTitle.setText("");
        if (Utils.retrieveValuesFromSharedPreferences(OtherUserProfileActivity.this, Constants.USERID) != null) {
            myId = Utils.retrieveValuesFromSharedPreferences(OtherUserProfileActivity.this, Constants.USERID);
        }
        intiClickListener();

    }

    private void intiClickListener() {
        btnMessage.setEnabled(false);
        imgBack.setOnClickListener(this);
        txtMyVideo.setOnClickListener(this);
        btnMessage.setOnClickListener(this);
        layoutFollowStatus.setEnabled(false);
        layoutFollowStatus.setEnabled(false);
        txtLikedVideo.setOnClickListener(this);
        layoutFollower.setOnClickListener(this);
        layoutFollowing.setOnClickListener(this);
        layoutFollowStatus.setOnClickListener(this);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                finish();
                overridePendingTransition(R.anim.dialog_slide_bottom, R.anim.dialog_slide_bottom);
                break;
            case R.id.btnMessage:

                startActivity(new Intent(OtherUserProfileActivity.this, ChatActivity.class).putExtra(Constants.ARG_PARAM1,Integer.parseInt(userID)).putExtra(Constants.ARG_PARAM2,user.getUsername()).putExtra(Constants.ARG_PARAM3,user.getProfile_image()));
                break;
            case R.id.layoutFollower:
                startActivity(new Intent(OtherUserProfileActivity.this, FollowersAndFollowingListActivity.class).putExtra(Constants.ARG_PARAM1, userID).putExtra(Constants.ARG_PARAM2,true));

                break;
            case R.id.layoutFollowing:
                startActivity(new Intent(OtherUserProfileActivity.this, FollowersAndFollowingListActivity.class).putExtra(Constants.ARG_PARAM1, userID).putExtra(Constants.ARG_PARAM2,false));
                break;
            case R.id.layoutFollowStatus:
                if (user.getIs_follow() == 1) {
                    followAndUnfollowUser(0);
//                    user.setTotal_followers(user.getTotal_followers() - 1);
//                    txtFollowerCount.setText(user.getTotal_followers() + "");
                    imgFollowStatus.setImageResource(R.drawable.ic_add_circle);
//                    user.setIs_follow(0);
                } else {
                    followAndUnfollowUser(1);
//                    user.setTotal_followers(user.getTotal_followers() + 1);
//                    txtFollowerCount.setText(user.getTotal_followers() + "");
                    imgFollowStatus.setImageResource(R.drawable.ic_tick_circle);
//                    user.setIs_follow(1);
                }

                break;
            case R.id.txtLikedVideo:
                setSavedVideoButtonProperty();
                break;
            case R.id.txtMyVideo:
                setMyVideoButtonProperty();
                break;
        }
    }

    private void followAndUnfollowUser(int status) {
        showProgressDialog(true);
        try {
            CommonApiHandler.setCommonResponse(response -> {
                showProgressDialog(false);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    loadData();
                    user.setIs_follow(status);
                    if (response.getMessage() != null) {

                        Utils.showToast(OtherUserProfileActivity.this, response.getMessage());
                    } else {
                        Utils.showToast(OtherUserProfileActivity.this,   Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("status", status);
            object.put("user_id", userID);
            CommonApiHandler.commonResponse(OtherUserProfileActivity.this, object, AppURL.FOLLOW_UNFOLLOW, Request.Method.POST);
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
            UserHandler.setUserProfile(userResponse -> {
                showProgressDialog(false);
                if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (userResponse.getData() != null) {
                        user = userResponse.getData();
                        setUserData(user);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", userID);
            UserHandler.UserProfile(OtherUserProfileActivity.this, Request.Method.POST, AppURL.USER_PROFILE, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }


    }

    private void setUserData(User user) {

        btnMessage.setEnabled(true);
        layoutFollowStatus.setEnabled(true);
        if (user.getCover_video() != null)
            playProfileVideo(AppURL.STORAGE_BASEURL + user.getCover_video());

        if (user.getName() != null) {
            txtUserName.setText("@" + user.getName());
        }
        if (user.getIs_follow() == 0) {
            imgFollowStatus.setImageResource(R.drawable.ic_add_circle);
        } else {
            imgFollowStatus.setImageResource(R.drawable.ic_tick_circle);

        }
        Utils.showLoger("userID "+userID);
        Utils.showLoger("myId "+myId);
        if (userID.equals(myId)){
            btnMessage.setVisibility(View.GONE);
            layoutFollowStatus.setVisibility(View.GONE);
        }else {
            btnMessage.setVisibility(View.VISIBLE);
            layoutFollowStatus.setVisibility(View.VISIBLE);
            if (user.getIs_friend() == 1) {
                btnMessage.setVisibility(View.VISIBLE);
            } else {
                btnMessage.setVisibility(View.GONE);
            }
        }



        if (user.getUsername() != null)
            txtPageTitle.setText(user.getUsername());
        if (user.getDescription() != null)
            txtBio.setText(user.getDescription());
        txtFollowerCount.setText("" + user.getTotal_followers());
        txtFollowingCount.setText("" + user.getTotal_following());
        txtLikesCount.setText("" + user.getTotal_likes());

        Glide
                .with(this)
                .load(AppURL.STORAGE_BASEURL + user.getProfile_image())
                .centerCrop()
                .placeholder(R.drawable.ic_user_profile_orange)
                .into(imgUserProfile);

        if (user.getVideos() != null) {
            videosDataList = user.getVideos();
            populateData(videosDataList);
        }

    }


    private void playProfileVideo(String url) {
        Utils.showLoger("url  .. " + url);

        videoPlayerWidget.autoStartPlay(url, MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
        videoPlayerWidget.mBackButton.setVisibility(View.INVISIBLE);

    }

    protected void populateData(ArrayList<VideoModel> dataList) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(dataList, this);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(false);
        recyclerView.setAdapter(adapter);
    }


    private void setMyVideoButtonProperty() {
        if (videosDataList != null)
            populateData(videosDataList);

        txtMyVideo.setBackgroundResource(R.drawable.left_round__darker_bg);
        txtLikedVideo.setBackgroundResource(R.drawable.right_rounded_white_bg);

        txtMyVideo.setTextColor(Utils.getColor(this, R.color.colorWhite));
        txtLikedVideo.setTextColor(Utils.getColor(this, R.color.text_darker));
    }


    private void setSavedVideoButtonProperty() {
        if (likedVideoDataList != null && likedVideoDataList.size() > 0) {
            populateData(likedVideoDataList);
        } else {
            loadLikedVideoData();
        }
        txtMyVideo.setBackgroundResource(R.drawable.left_round_white_bg);
        txtLikedVideo.setBackgroundResource(R.drawable.right_round_darker_bg);
        txtMyVideo.setTextColor(Utils.getColor(this, R.color.text_darker));
        txtLikedVideo.setTextColor(Utils.getColor(this, R.color.colorWhite));
    }


    private void loadLikedVideoData() {
        likedVideoDataList = new ArrayList<>();
        showProgressDialog(true);
        VideoApiHandler.setVideoListData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    likedVideoDataList = response.getData();
                    populateData(likedVideoDataList);
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(this,  response.getMessage());
                } else {
                    Utils.showToast(this, Constants.Connection_Error);
                }
            }
        });

        try {

            JSONObject jsonObject = new JSONObject();
            jsonObject.put("user_id", userID);

            VideoApiHandler.videoListData(this, Request.Method.POST, AppURL.LIKED_VIDEO_LIST_BY_ID, jsonObject);
        } catch (Exception e) {
            Utils.showLoger("Exception      ............." + e.getMessage());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}