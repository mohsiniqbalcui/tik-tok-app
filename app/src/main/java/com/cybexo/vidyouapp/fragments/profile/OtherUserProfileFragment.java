package com.cybexo.vidyouapp.fragments.profile;

import android.os.Bundle;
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
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.adapter.profile.VideosAdapter;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.fragments.BaseFragment;
import com.cybexo.vidyouapp.handler.UserHandler;
import com.cybexo.vidyouapp.model.common.VideoModel;
import com.cybexo.vidyouapp.model.user.User;
import com.cybexo.vidyouapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import hb.xvideoplayer.MxVideoPlayer;
import hb.xvideoplayer.MxVideoPlayerWidget;

import static com.cybexo.vidyouapp.constants.Constants.ARG_PARAM1;

public class OtherUserProfileFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = "OtherUserProfileFragment ";
    private String userID = "";
    User user;
    FragmentActivity mActivity;

    MxVideoPlayerWidget videoPlayerWidget;
    ArrayList<VideoModel> videosDataList;
    RelativeLayout layoutFollowStatus;
    CircleImageView imgUserProfile;
    RecyclerView recyclerView;
    ImageView imgFollowStatus;
    Button btnMessage;
    boolean isFollow;

    RelativeLayout myProfileParentLayout;
    TextView txtuserName, txtFollowingCount,
            txtFollowerCount, txtLikesCount,
            txtBio, txtDisplayName;


    public OtherUserProfileFragment() {

    }


    public static OtherUserProfileFragment newInstance(String userID) {
        OtherUserProfileFragment fragment = new OtherUserProfileFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, userID);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            userID = getArguments().getString(ARG_PARAM1);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_other_user_profile, container, false);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        mActivity = getActivity();
        Utils.showLoger(TAG);
        intiView(view);
        clickListener();

    }

    private void intiView(View view) {
        txtBio = view.findViewById(R.id.txtBio);
        btnMessage = view.findViewById(R.id.btnMessage);
        txtuserName = view.findViewById(R.id.txtUserName);
        recyclerView = view.findViewById(R.id.recyclerView);
        txtLikesCount = view.findViewById(R.id.txtLikesCount);
        imgUserProfile = view.findViewById(R.id.imgUserProfile);
        txtDisplayName = view.findViewById(R.id.txtDisplayName);
        imgFollowStatus = view.findViewById(R.id.imgFollowStatus);
        txtFollowerCount = view.findViewById(R.id.txtFollowerCount);
        videoPlayerWidget = view.findViewById(R.id.mpw_video_player);
        txtFollowingCount = view.findViewById(R.id.txtFollowingCount);
        layoutFollowStatus = view.findViewById(R.id.layoutFollowStatus);
        myProfileParentLayout = view.findViewById(R.id.myProfileParentLayout);

    }

    private void clickListener() {
        layoutFollowStatus.setOnClickListener(this);
        btnMessage.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnMessage:
                break;
            case R.id.layoutFollowStatus:
                break;
        }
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

                    } else {

                    }
                } else {

                }
            });
            JSONObject object = new JSONObject();
            object.put("id", userID);
            UserHandler.UserProfile(mActivity, Request.Method.POST, AppURL.USER_PROFILE, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }


    }

    private void setUserData(User user) {
        if (user.getIs_follow() == 1) {
            isFollow=true;

        } else {
            isFollow=true;
        }
        if (user.getIs_friend() == 1) {
            btnMessage.setVisibility(View.VISIBLE);
        } else {
            btnMessage.setVisibility(View.GONE);
        }

        if (user.getCover_video() != null)
            playProfileVideo(AppURL.STORAGE_BASEURL + user.getCover_video());

        if (user.getUsername() != null)
            txtuserName.setText(user.getUsername());

        if (user.getDescription() != null)
            txtBio.setText(user.getDescription());

        if (user.getTotal_followers() != null)
            txtFollowerCount.setText(user.getTotal_followers());

        if (user.getTotal_following() != null)
            txtFollowingCount.setText(user.getTotal_following());

        if (user.getTotal_likes() != null)
            txtLikesCount.setText(user.getTotal_likes());

        Glide
                .with(mActivity)
                .load(AppURL.STORAGE_BASEURL + user.getProfile_image())
                .centerCrop()
                .placeholder(R.drawable.ic_user_profile_orange)
                .into(imgUserProfile);

        if (user.getName() != null) {
            txtDisplayName.setText(user.getName());

        } else {
            txtDisplayName.setText(user.getUsername());
        }


        if (user.getVideos() != null) {
            videosDataList = user.getVideos();
            populateData();
        }
    }


    @Override
    protected void populateData() {
        Utils.showLoger("populateData");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(videosDataList, mActivity);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(false);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void fragmentBackPressed() {

    }

    private void playProfileVideo(String url) {
        Utils.showLoger("url  .. " + url);


        videoPlayerWidget.autoStartPlay(url, MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
        videoPlayerWidget.mBackButton.setVisibility(View.INVISIBLE);

    }


}