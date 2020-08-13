package com.cybexo.socialapp.fragments.profile;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.bumptech.glide.Glide;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.FollowersAndFollowingListActivity;
import com.cybexo.socialapp.activity.PrivacySettingActivity;
import com.cybexo.socialapp.activity.auth.AuthActivity;
import com.cybexo.socialapp.activity.profileandsettings.EditProfileActivity;
import com.cybexo.socialapp.activity.search.FindFriendsActivity;
import com.cybexo.socialapp.adapter.profile.VideosAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.UserApiHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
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
    RecyclerView recyclerView;
    CircleImageView imgUserProfile;
    Button btnEditProfile;
    ImageView findUser, imgMore;
    String myId = "";
    User user;
    Intent intent;
    RelativeLayout myProfileParentLayout;
    TextView txtuserName, txtFollowingCount,
            txtFollowerCount, txtLikesCount,
            txtBio, txtDisplayName;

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
        myId = Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID);
        // TODO remove when functionality implemented
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
//                playProfileVideo();
            }
        }, 1000);


    }


    private void intiView(View view) {
        imgMore = view.findViewById(R.id.imgMore);
        txtBio = view.findViewById(R.id.txtBio);
        findUser = view.findViewById(R.id.findUser);
        txtuserName = view.findViewById(R.id.txtuserName);
        recyclerView = view.findViewById(R.id.recyclerView);
        txtDisplayName = view.findViewById(R.id.txtDisplayName);
        layoutFollowers = view.findViewById(R.id.layoutFollowers);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        txtFollowingCount = view.findViewById(R.id.txtFollowingCount);
        txtFollowerCount = view.findViewById(R.id.txtFollowerCount);
        videoPlayerWidget = view.findViewById(R.id.mpw_video_player);
        txtLikesCount = view.findViewById(R.id.txtLikesCount);
        imgUserProfile = view.findViewById(R.id.imgUserProfile);
        myProfileParentLayout = view.findViewById(R.id.myProfileParentLayout);
    }

    private void clickListener() {
        layoutFollowers.setOnClickListener(this);
        btnEditProfile.setOnClickListener(this);
        findUser.setOnClickListener(this);
        imgMore.setOnClickListener(this);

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
            UserApiHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse userResponse) {
                    showProgressDialog(false);
                    Utils.enableDisableView(myProfileParentLayout, true);
                    if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {

                        if (userResponse.getData() != null) {
                            user = userResponse.getData();
                            setUserData(user);

                        } else {

                        }
                    } else {

                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", myId);
            UserApiHandler.UserProfile(mActivity, Request.Method.POST, AppURL.USER_PROFILE, object);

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
<<<<<<< HEAD
                mActivity.startActivity(new Intent(mActivity, FollowersAndFollowingListActivity.class)
                        .putExtra(Constants.ARG_PARAM1,Utils.retrieveValuesFromSharedPreferences(mActivity,Constants.USERID)));
=======
                mActivity.startActivity(new Intent(mActivity, FollowersAndFollowingListActivity.class).putExtra(Constants.ARG_PARAM1, Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID)).putExtra(Constants.ARG_PARAM2, true));
>>>>>>> origin/Develop/V0.1
                break;
            case R.id.findUser:
                mActivity.startActivity(new Intent(mActivity, FindFriendsActivity.class));
                break;
            case R.id.btnEditProfile:
                btnEditProfile.setEnabled(false);
                layoutFollowers.setEnabled(false);

                Intent intent = new Intent(mActivity, EditProfileActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, user);
                mActivity.startActivity(intent);
                break;
            case R.id.imgMore:
                Utils.showLoger("imgMore");
                // TODO temporary logout
//                logoutUser();
                mActivity.startActivity(new Intent(mActivity, PrivacySettingActivity.class));
                break;
        }
    }

    private void logoutUser() {
        Utils.clearAppCache(mActivity);
        Utils.showToast(mActivity, "LOGOUT");
        FirebaseAuth.getInstance().signOut();
        mActivity.startActivity(new Intent(mActivity, AuthActivity.class));
        mActivity.finish();
    }


    private void setUserData(User user) {

        if (user.getCover_video() != null)
            playProfileVideo(AppURL.STORAGE_BASEURL + user.getCover_video());

        if (user.getUsername() != null)
            txtuserName.setText(user.getUsername());

        if (user.getDescription() != null)
            txtBio.setText(user.getDescription());

        if (user.getFollowers_count() != null)
            txtFollowerCount.setText(user.getFollowers_count());

        if (user.getFollowing_count() != null)
            txtFollowingCount.setText(user.getFollowing_count());

        if (user.getLikes_count() != null)
            txtLikesCount.setText(user.getLikes_count());
        Utils.showLoger(AppURL.STORAGE_BASEURL + user.getProfile_image());
        Glide
                .with(mActivity)
                .load(AppURL.STORAGE_BASEURL + user.getProfile_image())
                .centerCrop()
                .placeholder(R.drawable.ic_user_profile_orange)
                .into(imgUserProfile);

        if (user.getName() != null)
            txtDisplayName.setText(user.getName());
        else txtDisplayName.setText(user.getUsername());
        videosDataList = user.getVideos();
        populateData();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadData();
    }
}