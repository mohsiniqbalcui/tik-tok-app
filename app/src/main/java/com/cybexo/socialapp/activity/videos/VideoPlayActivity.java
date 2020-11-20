package com.cybexo.socialapp.activity.videos;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.viewpager2.widget.ViewPager2;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.adapter.home.HomeVideoListAdapter;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.common.VideoModel;

import java.util.ArrayList;

import hb.xvideoplayer.MxVideoPlayer;

public class VideoPlayActivity extends BaseActivity {

    ViewPager2 view_pager_stories;
    ArrayList<VideoModel> dataList;
    HomeVideoListAdapter adapter;
    int position;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_play);
        dataList = (ArrayList<VideoModel>) getIntent().getSerializableExtra(Constants.ARG_PARAM1);
        position = getIntent().getIntExtra(Constants.ARG_PARAM2,0);
        intiUI();
    }

    private void intiUI() {
        view_pager_stories= findViewById(R.id.view_pager_stories);
        findViewById(R.id.imgBack).setOnClickListener(v -> {
            finish();
            if (adapter!=null){
                adapter.stopmusic();
            }
        });
        setData();
    }

    private void setData() {
        adapter = new HomeVideoListAdapter(dataList, this);
        view_pager_stories.setAdapter(adapter);
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    public void onBackPressed() {

        super.onBackPressed();
    }
}