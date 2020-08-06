package com.cybexo.socialapp.activity;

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
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.FollowerAndFollowingListResponseListener;
import com.cybexo.socialapp.model.response.FollowerAndFollowingResponse;
import com.cybexo.socialapp.model.user.FollowerAndFollowing;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;


public class FollowersAndFollowingListActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " FollowersListActivity ";
    TextView btnFollowing, btnFollowers, txtPageTitle;
    ImageView addUser, imgBack;
    RecyclerView recyclerView;
    boolean isFollowing;
    private String userID;
    ArrayList<FollowerAndFollowing> dataList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        userID= getIntent().getStringExtra(Constants.ARG_PARAM1);
        setContentView(R.layout.activity_followers_list);
        intiUI();
    }

    private void intiUI() {
        Utils.showLoger(TAG);
        initView();
        clickListners();
        addUser.setVisibility(View.VISIBLE);
        setFollowingButtonProperty();
    }

    private void initView() {
        btnFollowing = findViewById(R.id.btnFollowing);
        btnFollowers = findViewById(R.id.btnFollowers);
        recyclerView = findViewById(R.id.recyclerView);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        addUser = findViewById(R.id.adduser);
        imgBack = findViewById(R.id.imgBack);
    }

    private void clickListners() {
        btnFollowing.setOnClickListener(this);
        btnFollowers.setOnClickListener(this);
        addUser.setOnClickListener(this);
        imgBack.setOnClickListener(this);
    }


    private void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        FollowersAndFollowingListAdapter adapter = new FollowersAndFollowingListAdapter(dataList, this, isFollowing);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(false);
        recyclerView.setAdapter(adapter);
    }


    private void loadData() {
        showProgressDialog(true);
        try {
            UsersHandler.setFollowerAndFollowingList(new FollowerAndFollowingListResponseListener() {
                @Override
                public void onFollowerAndFollowingListResponseListener(FollowerAndFollowingResponse response) {
                    showProgressDialog(false);
                    if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        if (response.getData() != null) {
                            dataList = response.getData();
                            if (isFollowing){
                                btnFollowing.setText("Following "+dataList.size());
                            }else {
                                btnFollowers.setText("Followers "+dataList.size());
                            }
                            populateData();
                        }
                    } else {
                        if (response.getMessage() != null) {
                            Utils.showToast(FollowersAndFollowingListActivity.this, "Error " + response.getMessage());
                        } else {
                            Utils.showToast(FollowersAndFollowingListActivity.this, "Error " + Constants.Connection_Error);
                        }
                    }

                }
            });
            JSONObject object = new JSONObject();
            if (isFollowing) {
                object.put("follower", 1);
            } else {
                object.put("follower", 0);
            }
            object.put("user_id", userID);
//            object.put("device_id", Utils.getDiviceId(this));
//            object.put("device_type", 1);
            UsersHandler.FollowerAndFollowingList(FollowersAndFollowingListActivity.this, Request.Method.POST, AppURL.LIST_FOLLOW_UNFOLLOW_USER, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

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
        btnFollowing.setBackgroundResource(R.drawable.following_active_round_bg);
        btnFollowers.setBackgroundResource(R.drawable.followers_inactive_round_bg);
        btnFollowing.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnFollowers.setTextColor(Utils.getColor(this, R.color.colorBlack));
        txtPageTitle.setText(getString(R.string.Following));
        loadData();
    }

    private void setFollowersButtonProperty() {
        isFollowing = false;
        btnFollowers.setBackgroundResource(R.drawable.followers_active_round_bg);
        btnFollowing.setBackgroundResource(R.drawable.following_inactive_round_bg);
        btnFollowers.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnFollowing.setTextColor(Utils.getColor(this, R.color.colorBlack));
        txtPageTitle.setText(getString(R.string.Followers));
        loadData();
    }
}