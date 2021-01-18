package com.cybexo.vidyouapp.activity.videos;

import android.os.Bundle;
import android.os.Handler;

import androidx.viewpager2.widget.ViewPager2;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.adapter.home.HomeVideoListAdapter;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.model.common.VideoModel;

import java.util.ArrayList;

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
        adapter = new HomeVideoListAdapter(dataList, position, this);
        view_pager_stories.setAdapter(adapter);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                view_pager_stories.setCurrentItem(position);
            }
        }, 100);
        view_pager_stories.setOrientation(ViewPager2.ORIENTATION_VERTICAL);
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    public void onBackPressed() {

        super.onBackPressed();
        if (adapter!=null){
            adapter.stopmusic();
        }
    }
}