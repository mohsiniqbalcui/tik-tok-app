package com.cybexo.socialapp.activity.videos;

import android.content.Intent;
import android.os.Bundle;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.viewpager2.widget.ViewPager2;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.adapter.home.HomeVideoListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.handler.VideoApiHandler;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

public class VideoPlayFromNotificationActivity extends BaseActivity {
    private String TAG = "VideoPlayFromNotificationActivity";

    ViewPager2 view_pager_stories;
    ArrayList<VideoModel> dataList;
    HomeVideoListAdapter adapter;
    String videoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_play);
        videoId = getIntent().getStringExtra(Constants.ARG_PARAM1);
        Utils.showLoger(" videoId " + videoId);
        intUI();
    }

    private void intUI() {
        Utils.showLoger(TAG);
        view_pager_stories = findViewById(R.id.view_pager_stories);
        findViewById(R.id.imgBack).setOnClickListener(v -> {
            finish();
            if (adapter != null) {
                adapter.stopmusic();
            }
        });
        loadData();
    }


    protected void loadData() {
        dataList = new ArrayList<>();
        showProgressDialog(true);
        VideoApiHandler.setVideoAgainstVideoID(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList.add(response.getData());
                    populateData();
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(this, "Error " + response.getMessage());
                } else {
                    Utils.showToast(this, "Error " + Constants.Connection_Error);
                }
            }
        });
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("video_id", videoId);
            VideoApiHandler.videoDataById(this, Request.Method.POST, AppURL.NOTIFICATION_VIDEO_BY_ID, jsonObject);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateData() {
        adapter = new HomeVideoListAdapter(dataList, this);
        view_pager_stories.setAdapter(adapter);
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(VideoPlayFromNotificationActivity.this, HomeActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP |
                Intent.FLAG_ACTIVITY_CLEAR_TASK |
                Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }
}