package com.cybexo.socialapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.FindFriendsActivity;
import com.cybexo.socialapp.adapter.profile.FollowersAndFollowingListAdapter;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.utils.Utils;
import java.util.ArrayList;


public class FollowersAndFollowingListActivity extends AppCompatActivity implements View.OnClickListener {
    private String TAG = " FollowersListActivity ";
    TextView btnFollowing, btnFollowers, txtPageTitle;
    ImageView addUser, imgBack;
    RecyclerView recyclerView;
    boolean isFollowing;
    ArrayList<TemModel> dataList;

    

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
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
        dataList = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            TemModel temModel = new TemModel();
            dataList.add(temModel);
        }
        populateData();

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