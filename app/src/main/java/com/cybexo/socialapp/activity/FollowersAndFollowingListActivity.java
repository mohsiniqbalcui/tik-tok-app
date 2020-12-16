package com.cybexo.socialapp.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.FindFriendsActivity;
import com.cybexo.socialapp.adapter.profile.FollowersAndFollowingListAdapter;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UserListHandler;
import com.cybexo.socialapp.model.response.FollowerUserList;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;


public class FollowersAndFollowingListActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " FollowersListActivity ";
    TextView btnFollowing, btnFollowers, txtPageTitle;
    ImageView addUser, imgBack;
    RecyclerView recyclerView;
    ArrayList<FollowerUserList> dataList;
    boolean isFollowing;
    private String userID;
    int follower = 1;
    boolean isFollowerButton;

    // 1 for follower
    // 0 for following


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_followers_list);
        userID = getIntent().getStringExtra(Constants.ARG_PARAM1);
        isFollowerButton = getIntent().getBooleanExtra(Constants.ARG_PARAM2,false);
        intiUI();
    }

    private void intiUI() {
        Utils.showLoger(TAG);
        initView();
        clickListeners();
        addUser.setVisibility(View.VISIBLE);
        if (isFollowerButton){
            setFollowersButtonProperty();
        }else {
         setFollowingButtonProperty();

        }
    }

    private void initView() {
        btnFollowing = findViewById(R.id.btnFollowing);
        btnFollowers = findViewById(R.id.btnFollowers);
        recyclerView = findViewById(R.id.recyclerView);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        addUser = findViewById(R.id.adduser);
        imgBack = findViewById(R.id.imgBack);
    }

    private void clickListeners() {
        btnFollowing.setOnClickListener(this);
        btnFollowers.setOnClickListener(this);
        addUser.setOnClickListener(this);
        imgBack.setOnClickListener(this);
    }


    protected void loadData() {
        dataList = new ArrayList<>();
        showProgressDialog(true);
        UserListHandler.setFollowerUserResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    populateData();
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(FollowersAndFollowingListActivity.this, "Error " + response.getMessage());

                } else {
                    Utils.showToast(FollowersAndFollowingListActivity.this, "Error " + Constants.Connection_Error);
                }
            }
        });
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("follower", follower);
            jsonObject.put("user_id", userID);
            UserListHandler.followerUserResponseData(this, Request.Method.POST, AppURL.FOLLOW_UNFOLLOW_LIST, jsonObject);
        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }

    }


    protected void populateData() {
        if (dataList.size()==0){
            showErrorMsg();
        }else {
            hideErrorMsg();
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        FollowersAndFollowingListAdapter adapter = new FollowersAndFollowingListAdapter(dataList, this,isFollowing);
        recyclerView.setAdapter(adapter);
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnFollowers:
                setFollowersButtonProperty();
                break;
            case R.id.btnFollowing:
                setFollowingButtonProperty();
                break;
            case R.id.adduser:
                startActivity(new Intent(this, FindFriendsActivity.class));
                break;
            case R.id.imgBack:
                finish();
                break;
        }

    }

    private void setFollowingButtonProperty() {
        isFollowing = true;
        follower = 0;
        btnFollowing.setBackgroundResource(R.drawable.following_active_round_bg);
        btnFollowers.setBackgroundResource(R.drawable.followers_inactive_round_bg);
        btnFollowing.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnFollowers.setTextColor(Utils.getColor(this, R.color.colorBlack));
        txtPageTitle.setText(getString(R.string.Following));
        loadData();
    }

    private void setFollowersButtonProperty() {
        isFollowing = false;
        follower = 1;
        btnFollowers.setBackgroundResource(R.drawable.followers_active_round_bg);
        btnFollowing.setBackgroundResource(R.drawable.following_inactive_round_bg);
        btnFollowers.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnFollowing.setTextColor(Utils.getColor(this, R.color.colorBlack));
        txtPageTitle.setText(getString(R.string.Followers));
        loadData();
    }
}

//es email 9181