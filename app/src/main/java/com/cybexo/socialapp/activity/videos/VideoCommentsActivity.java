package com.cybexo.socialapp.activity.videos;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;

public class VideoCommentsActivity extends AppCompatActivity implements View.OnClickListener {
    private String TAG = "  VideoCommentsActivity ";
    RecyclerView recyclerView;
    TextView commentCount;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_comments);
        intUI();
    }

    private void intUI() {
        initView();

    }

    private void initView() {
        imgBack = findViewById(R.id.imgBack);
        recyclerView = findViewById(R.id.recyclerView);
        commentCount = findViewById(R.id.commentCount);
        initClickLIstener();
    }

    private void initClickLIstener() {
        imgBack.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                break;
        }
    }
}