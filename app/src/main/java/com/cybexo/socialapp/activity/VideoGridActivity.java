package com.cybexo.socialapp.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.profile.TempVideosAdapter;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;

public class VideoGridActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = "VideoGridActivity";
    LinearLayout tagLayout;
    ImageView imgBack, imgShare;
    TextView txtPageTitle, tagViewCount;
    RecyclerView recyclerView;
    Button btnAddFvaHash;
    ArrayList<VideoModel> dataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_grid);
        intiUI();
    }

    private void intiUI() {
        Utils.showLoger(TAG);
        intiView();
        intiClickListener();
        loadData();
    }

    private void loadData() {
        dataList = new ArrayList<>();
        for (int i = 0; i < 25; i++) {
            VideoModel videoModel = new VideoModel();
            dataList.add(videoModel);

        }
        populateData();
    }


    private void intiView() {

        imgBack = findViewById(R.id.imgBack);
        imgShare = findViewById(R.id.imgShare);
        tagLayout = findViewById(R.id.tagLayout);
        recyclerView = findViewById(R.id.recyclerView);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        tagViewCount = findViewById(R.id.tagViewCount);
        btnAddFvaHash = findViewById(R.id.btnAddFvaHash);

    }

    private void intiClickListener() {
        imgBack.setOnClickListener(this);
        imgShare.setOnClickListener(this);
        btnAddFvaHash.setOnClickListener(this);


    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.imgBack:
                finish();
                break;
            case R.id.imgShare:
                break;
            case R.id.btnAddFvaHash:
                break;
        }
    }

    protected void populateData() {
        Utils.showLoger("videosDataList " + dataList.size());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        TempVideosAdapter adapter = new TempVideosAdapter(dataList, this);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(false);
        recyclerView.setAdapter(adapter);
    }

}