package com.cybexo.socialapp.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.bumptech.glide.Glide;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.profile.VideosAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.common.TemModel;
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

    ImageView imgBack;
    TextView txtPageTitle, txtUserName, txtFollowingCount,
            txtFollowerCount, txtLikesCount, txtBio;

    MxVideoPlayerWidget videoPlayerWidget;
    RelativeLayout layoutFollowStatus;
    CircleImageView imgUserProfile;
    RecyclerView recyclerView;
    Button btnMessage;
    ArrayList<VideoModel> videosDataList;
    private int userID;
    User user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_other_user_profile);
        userID = getIntent().getIntExtra(Constants.ARG_PARAM1,0);
        intiUi();


    }

    private void intiUi() {
        Utils.showLoger(TAG);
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

        txtFollowerCount = findViewById(R.id.txtFollowerCount);
        txtFollowingCount = findViewById(R.id.txtFollowingCount);
        layoutFollowStatus = findViewById(R.id.layoutFollowStatus);
        videoPlayerWidget = findViewById(R.id.mpw_video_player);
        txtPageTitle.setText("");
        intiClickListener();

    }

    private void intiClickListener() {
        btnMessage.setEnabled(false);
        layoutFollowStatus.setEnabled(false);
        imgBack.setOnClickListener(this);
        btnMessage.setOnClickListener(this);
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
                break;
            case R.id.layoutFollowStatus:
                break;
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
            UsersHandler.setUserProfile(userResponse -> {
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
            UsersHandler.UserProfile(OtherUserProfileActivity.this, Request.Method.POST, AppURL.USER_PROFILE, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }


    }

    private void setUserData(User user) {

        btnMessage.setEnabled(true);
        layoutFollowStatus.setEnabled(true);

        if (user.getCover_video() != null)
            playProfileVideo(AppURL.MEDIA_BASEURL + user.getCover_video());

        if (user.getName() != null){
            txtUserName.setText("@"+user.getName());
        }


        if (user.getUsername() != null)
            txtPageTitle.setText(user.getUsername());

        if (user.getDescription() != null)
            txtBio.setText(user.getDescription());

            txtFollowerCount.setText(""+user.getTotal_followers());

            txtFollowingCount.setText(""+user.getTotal_following());

            txtLikesCount.setText(""+user.getTotal_likes());

        Glide
                .with(this)
                .load(AppURL.MEDIA_BASEURL + user.getProfile_image())
                .centerCrop()
                .placeholder(R.drawable.ic_user_profile_orange)
                .into(imgUserProfile);

        if (user.getVideos()!=null){
            videosDataList=user.getVideos();
            populateData();
        }


<<<<<<< HEAD
        videosDataList = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            VideoModel temModel = new VideoModel();
            videosDataList.add(temModel);
        }
        populateData();
=======

//        populateData();
>>>>>>> feature/OtherUserProfile
    }


    private void playProfileVideo(String url) {
        Utils.showLoger("url  .. " + url);

        videoPlayerWidget.autoStartPlay(url, MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
        videoPlayerWidget.mBackButton.setVisibility(View.INVISIBLE);

    }

    protected void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(videosDataList, this);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(false);
        recyclerView.setAdapter(adapter);
    }
}