package com.cybexo.socialapp.fragments.profile;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.bumptech.glide.Glide;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.FollowersAndFollowingListActivity;
import com.cybexo.socialapp.activity.auth.SocialLoginActivity;
import com.cybexo.socialapp.activity.profileandsettings.EditProfileActivity;
import com.cybexo.socialapp.activity.profileandsettings.PrivacySettingActivity;
import com.cybexo.socialapp.activity.search.FindFriendsActivity;
import com.cybexo.socialapp.adapter.profile.VideosAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.UserHandler;
import com.cybexo.socialapp.handler.VideoApiHandler;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.github.angads25.toggle.interfaces.OnToggledListener;
import com.github.angads25.toggle.model.ToggleableView;
import com.github.angads25.toggle.widget.LabeledSwitch;
import com.google.firebase.auth.FirebaseAuth;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import hb.xvideoplayer.MxVideoPlayer;
import hb.xvideoplayer.MxVideoPlayerWidget;


public class MyProfileFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " MyProfileFragment ";
    MxVideoPlayerWidget videoPlayerWidget;
    private FragmentActivity mActivity;
    ArrayList<VideoModel> videosDataList;
    RelativeLayout layoutFollowers;
    RelativeLayout myProfileParentLayout;
    TextView txtUserName, txtFollowingCount,
            txtFollowerCount, txtLikesCount,
            txtBio, txtDisplayName, txtLikedVideo,
            txtSavedVideo, txtMyVideo,editProfile;
    LinearLayout layoutFollower, layoutFollowing;
    CircleImageView imgUserProfile;
    ImageView  imgMore;
    RecyclerView recyclerView;
    Button btnEditProfile;
    private String userID;
    User user;
    LabeledSwitch switchComent;

    public MyProfileFragment() {
    }


    public static MyProfileFragment newInstance() {
        MyProfileFragment fragment = new MyProfileFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    protected void fragmentBackPressed() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_profile, container, false);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        mActivity = getActivity();
        Utils.showLoger(TAG);
        intiView(view);
        clickListener();
        userID = Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID);
        Utils.showLoger("userID " + userID);
        // TODO remove when functionality implemented
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
//                playProfileVideo();
            }
        }, 1000);

        setMyVideoButtonProperty();
    }


    private void intiView(View view) {
        imgMore = view.findViewById(R.id.imgMore);
        txtBio = view.findViewById(R.id.txtBio);

        switchComent = view.findViewById(R.id.switchComent);
        editProfile = view.findViewById(R.id.editProfile);
        txtMyVideo = view.findViewById(R.id.txtMyVideo);
        txtUserName = view.findViewById(R.id.txtUserName);
        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView = view.findViewById(R.id.recyclerView);
        txtLikedVideo = view.findViewById(R.id.txtLikedVideo);
        txtSavedVideo = view.findViewById(R.id.txtSavedVideo);
        txtLikesCount = view.findViewById(R.id.txtLikesCount);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        imgUserProfile = view.findViewById(R.id.imgUserProfile);
        txtDisplayName = view.findViewById(R.id.txtDisplayName);
        layoutFollower = view.findViewById(R.id.layoutFollower);
        layoutFollowing = view.findViewById(R.id.layoutFollowing);
        layoutFollowers = view.findViewById(R.id.layoutFollowers);
        txtFollowerCount = view.findViewById(R.id.txtFollowerCount);
        videoPlayerWidget = view.findViewById(R.id.mpw_video_player);
        txtFollowingCount = view.findViewById(R.id.txtFollowingCount);
        myProfileParentLayout = view.findViewById(R.id.myProfileParentLayout);
        switchComent.setOnToggledListener(new OnToggledListener() {
            @Override
            public void onSwitched(ToggleableView toggleableView, boolean isOn) {
                Utils.showLoger("isOn "+isOn);
            }
        });
    }

    private void clickListener() {
        imgMore.setOnClickListener(this);
        editProfile.setOnClickListener(this);
        txtMyVideo.setOnClickListener(this);
        txtLikedVideo.setOnClickListener(this);
        txtSavedVideo.setOnClickListener(this);
        layoutFollowers.setOnClickListener(this);
        btnEditProfile.setOnClickListener(this);
        layoutFollowing.setOnClickListener(this);
        layoutFollower.setOnClickListener(this);
        txtUserName.setOnClickListener(view -> {
            ClipboardManager clipboard = (ClipboardManager) getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("userName", txtUserName.getText().toString());
            clipboard.setPrimaryClip(clip);
            Utils.showToast(getActivity(), "Copied");
        });

    }

    private void playProfileVideo(String url) {
        Utils.showLoger("url  .. " + url);
        videoPlayerWidget.autoStartPlay(url, MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
        videoPlayerWidget.mBackButton.setVisibility(View.INVISIBLE);

    }


    @Override
    protected void loadData() {
        Utils.enableDisableView(myProfileParentLayout, false);
        showProgressDialog(true);
        try {
            UserHandler.setUserProfile(userResponse -> {
                showProgressDialog(false);
                Utils.enableDisableView(myProfileParentLayout, true);
                if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (userResponse.getData() != null) {
                        user = userResponse.getData();
                        setUserData(user);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", userID);
            UserHandler.UserProfile(mActivity, Request.Method.POST, AppURL.USER_PROFILE, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void populateData() {

        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(videosDataList, mActivity);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(false);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.layoutFollowers:
//                mActivity.startActivity(new Intent(mActivity, FollowersAndFollowingListActivity.class));
                startActivity(new Intent(mActivity, FollowersAndFollowingListActivity.class).putExtra(Constants.ARG_PARAM1, userID).putExtra(Constants.ARG_PARAM2, true));

                break;
//            case R.id.findUser:
//                mActivity.startActivity(new Intent(mActivity, FindFriendsActivity.class));
//                break;
            case R.id.txtLikedVideo:
                setLikedVideoButtonProperty();
                break;
            case R.id.txtSavedVideo:
                setSavedVideoButtonProperty();
                break;
            case R.id.txtMyVideo:
                setMyVideoButtonProperty();
                break;
            case R.id.editProfile:
                btnEditProfile.setEnabled(false);
                layoutFollowers.setEnabled(false);

                Intent intent = new Intent(mActivity, EditProfileActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, user);
                mActivity.startActivity(intent);
                break;
            case R.id.imgMore:
                // TODO temporary logout
                startActivity(new Intent(mActivity, PrivacySettingActivity.class).putExtra(Constants.ARG_PARAM1, userID).putExtra(Constants.ARG_PARAM2, true));

//                logoutUser();

                break;
            case R.id.layoutFollower:
                startActivity(new Intent(mActivity, FollowersAndFollowingListActivity.class).putExtra(Constants.ARG_PARAM1, userID).putExtra(Constants.ARG_PARAM2, true));

                break;
            case R.id.layoutFollowing:
                startActivity(new Intent(mActivity, FollowersAndFollowingListActivity.class).putExtra(Constants.ARG_PARAM1, userID).putExtra(Constants.ARG_PARAM2, false));
                break;
        }
    }

    private void logoutUser() {
        Utils.clearAppCache(mActivity);
        Utils.showToast(mActivity, "LOGOUT");
        FirebaseAuth.getInstance().signOut();
        mActivity.startActivity(new Intent(mActivity, SocialLoginActivity.class));
        mActivity.finish();
    }


    private void setUserData(User user) {
        Utils.showLoger("setUserData getName : " + user.getName());
        Utils.showLoger("setUserData getUsername : " + user.getUsername());
        if (user.getVideos() != null) {
            videosDataList = user.getVideos();
        }

        txtUserName.setText("@" + user.getUsername());


        if (user.getDescription() != null)
            txtBio.setText(user.getDescription());

        if (user.getTotal_followers() != null)
            txtFollowerCount.setText(user.getTotal_followers() + "");

        if (user.getTotal_following() != null)
            txtFollowingCount.setText(user.getTotal_following() + "");

        if (user.getTotal_likes() != null)
            txtLikesCount.setText(user.getTotal_likes() + "");

        if (user.getProfile_image()!=null){
            Glide
                    .with(mActivity)
                    .load(AppURL.STORAGE_BASEURL + user.getProfile_image())
                    .centerCrop()
                    .placeholder(R.drawable.ic_user_profile_orange)
                    .into(imgUserProfile);
        }


        if (user.getName() != null)
//            txtDisplayName.setText(user.getName());


        populateData();
    }

    @Override
    public void onResume() {
        super.onResume();
        setMyVideoButtonProperty();
        loadData();
    }

    private void setMyVideoButtonProperty() {
        videosDataList = new ArrayList<>();
    if ( user !=null && user.getVideos() != null) {
            videosDataList = user.getVideos();
        }
        populateData();
        txtMyVideo.setBackgroundResource(R.drawable.left_round__darker_bg);
        txtLikedVideo.setBackgroundColor(Utils.getColor(mActivity, R.color.colorWhite));
        txtSavedVideo.setBackgroundResource(R.drawable.email_inactive_round_bg);

        txtMyVideo.setTextColor(Utils.getColor(mActivity, R.color.colorWhite));
        txtLikedVideo.setTextColor(Utils.getColor(mActivity, R.color.text_darker));
        txtSavedVideo.setTextColor(Utils.getColor(mActivity, R.color.text_darker));
    }

    private void setLikedVideoButtonProperty() {
        LoadLikeAndSavedVideo(true);
        txtMyVideo.setBackgroundResource(R.drawable.left_round_white_bg);
        txtLikedVideo.setBackgroundColor(Utils.getColor(mActivity, R.color.text_darker));
        txtSavedVideo.setBackgroundResource(R.drawable.email_inactive_round_bg);

        txtMyVideo.setTextColor(Utils.getColor(mActivity, R.color.text_darker));
        txtLikedVideo.setTextColor(Utils.getColor(mActivity, R.color.colorWhite));
        txtSavedVideo.setTextColor(Utils.getColor(mActivity, R.color.text_darker));
    }

    private void LoadLikeAndSavedVideo(boolean isLikedVideo) {
        videosDataList = new ArrayList<>();
        showProgressDialog(true);

        VideoApiHandler.setVideoListData(response -> {
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                showProgressDialog(false);

                if (response.getData() != null) {
                    videosDataList = response.getData();
                    if (videosDataList != null) {
                        populateData();
                    }
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(mActivity, "Error " + response.getMessage());
                } else {
                    Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                }
            }
        });
        try {
            JSONObject jsonObject = new JSONObject();
            String apiUrl = "";
            if (isLikedVideo) {
                apiUrl = AppURL.LIST_OF_LIKED_BY_USER_ID;
                jsonObject.put("user_id", userID);

            } else {
                apiUrl = AppURL.LIST_OF_SAVED_VIDEO;
            }
            VideoApiHandler.videoListData(mActivity, Request.Method.POST, apiUrl, jsonObject);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void setSavedVideoButtonProperty() {
        LoadLikeAndSavedVideo(false);
        txtMyVideo.setBackgroundResource(R.drawable.left_round_white_bg);
        txtLikedVideo.setBackgroundColor(Utils.getColor(mActivity, R.color.colorWhite));
        txtSavedVideo.setBackgroundResource(R.drawable.right_round_darker_bg);

        txtMyVideo.setTextColor(Utils.getColor(mActivity, R.color.text_darker));
        txtLikedVideo.setTextColor(Utils.getColor(mActivity, R.color.text_darker));
        txtSavedVideo.setTextColor(Utils.getColor(mActivity, R.color.colorWhite));
    }


}