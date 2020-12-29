package com.cybexo.socialapp.adapter;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.cybexo.socialapp.R;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;

public class TemVideoPlayActivity extends AppCompatActivity {
    SimpleExoPlayer  simplePlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tem_video_play);
        simplePlayer = ExoPlayerFactory.newSimpleInstance(this);

}
}