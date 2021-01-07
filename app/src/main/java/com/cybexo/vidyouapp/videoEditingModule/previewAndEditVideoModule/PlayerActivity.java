package com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.SeekBar;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blackbox.ffmpeg.examples.callback.FFMpegCallback;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule.audioVideoMerge.AudioVideoMerger;
import com.cybexo.vidyouapp.videoEditingModule.filter.FilterAdjuster;
import com.cybexo.vidyouapp.videoEditingModule.filter.FilterType;
import com.cybexo.vidyouapp.videoEditingModule.widget.MovieWrapperView;
import com.cybexo.vidyouapp.videoEditingModule.widget.PlayerTimer;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.adapter.VideoFilterAdapter;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.interfaces.VideoFilterValueListener;
import com.daasuu.gpuv.egl.filter.GlFilter;
import com.daasuu.gpuv.player.GPUPlayerView;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.util.Util;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.List;

public class PlayerActivity extends BaseActivity implements FFMpegCallback, View.OnClickListener {
    private GPUPlayerView gpuPlayerView;
    private SimpleExoPlayer player;
    private SeekBar timeSeekBar;
    private SeekBar filterSeekBar;
    private PlayerTimer playerTimer;
    private GlFilter filter;
    private FilterAdjuster adjuster;
    Button btn_Effect, btn_Video_BackgroundMusic, btn_Video_Trimer;

    String STREAM_URI_MP4_VOD;

    public static void startActivity(Activity activity) {
        Intent intent = new Intent(activity, PlayerActivity.class);
        activity.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        STREAM_URI_MP4_VOD = getIntent().getStringExtra(Constants.ARG_PARAM1);
        initUi();

    }

    private void initUi() {
        timeSeekBar = (SeekBar) findViewById(R.id.timeSeekBar);
        filterSeekBar = (SeekBar) findViewById(R.id.filterSeekBar);
        btn_Effect = findViewById(R.id.btn_Effect);
        btn_Video_Trimer = findViewById(R.id.btn_Video_Trimer);
        btn_Video_BackgroundMusic = findViewById(R.id.btn_Video_BackgroundMusic);
        intiCLickListener();
        populateVideoFilterList();
    }

    private void intiCLickListener() {
        btn_Effect.setOnClickListener(this);
        btn_Video_Trimer.setOnClickListener(this);
        btn_Video_BackgroundMusic.setOnClickListener(this);
        timeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (player == null) return;

                if (!fromUser) {
                    return;
                }

                player.seekTo(progress * 1000);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        filterSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (adjuster != null) {
                    adjuster.adjust(filter, progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_Effect:
                break;
            case R.id.btn_animated_video_record:
                changeBackgroundMusic();
                break;
            case R.id.btn_Video_Trimer:
                break;
        }
    }

    private void changeBackgroundMusic() {
        AudioVideoMerger.Companion.with(getApplication())
                .setAudioFile(new File(Environment.getExternalStorageDirectory().toString() + "/Music/testaudio.mp3"))
                .setVideoFile(new File(STREAM_URI_MP4_VOD))
                .setOutputPath(Environment.getExternalStorageDirectory().toString())
                .setOutputFileName("/cybexo_app/merge.mp4")
                .setCallback(this)
                .merge();
    }

    private void populateVideoFilterList() {
        RecyclerView filterRecyclerView = findViewById(R.id.filterRecyclerView);
        final List<FilterType> filterTypes = FilterType.createFilterList();
        VideoFilterAdapter adapter = new VideoFilterAdapter(filterTypes, getApplicationContext(), new VideoFilterValueListener() {
            @Override
            public void onCommonSingleValueListener(int position) {
                filter = FilterType.createGlFilter(filterTypes.get(position), getApplicationContext());
                adjuster = FilterType.createFilterAdjuster(filterTypes.get(position));
                findViewById(R.id.filterSeekBarLayout).setVisibility(adjuster != null ? View.VISIBLE : View.GONE);
                gpuPlayerView.setGlFilter(filter);
            }
        });
        LinearLayoutManager horizontalLayoutManagaer
                = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.HORIZONTAL, false);
        filterRecyclerView.setLayoutManager(horizontalLayoutManagaer);
        filterRecyclerView.setAdapter(adapter);


    }

    private void setUpSimpleExoPlayer(String video_uri) {
        TrackSelector trackSelector = new DefaultTrackSelector();
        DefaultBandwidthMeter defaultBandwidthMeter = new DefaultBandwidthMeter();
        DataSource.Factory dataSourceFactory = new DefaultDataSourceFactory(this, Util.getUserAgent(this, "socialapp"), defaultBandwidthMeter);
        MediaSource mediaSource = new ExtractorMediaSource.Factory(dataSourceFactory).createMediaSource(Uri.parse(video_uri));
        player = ExoPlayerFactory.newSimpleInstance(this, trackSelector);
        player.prepare(mediaSource);
        player.setPlayWhenReady(true);
    }


    private void setUoGlPlayerView() {
        gpuPlayerView = new GPUPlayerView(this);
        gpuPlayerView.setSimpleExoPlayer(player);
        gpuPlayerView.setLayoutParams(new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        ((MovieWrapperView) findViewById(R.id.layout_movie_wrapper)).addView(gpuPlayerView);
        gpuPlayerView.onResume();
    }

    private void setUpTimer() {
        playerTimer = new PlayerTimer();
        playerTimer.setCallback(new PlayerTimer.Callback() {
            @Override
            public void onTick(long timeMillis) {
                long position = player.getCurrentPosition();
                long duration = player.getDuration();

                if (duration <= 0) return;

                timeSeekBar.setMax((int) duration / 1000);
                timeSeekBar.setProgress((int) position / 1000);
            }
        });
        playerTimer.start();
    }


    private void releasePlayer() {
        gpuPlayerView.onPause();
        ((MovieWrapperView) findViewById(R.id.layout_movie_wrapper)).removeAllViews();
        gpuPlayerView = null;
        player.stop();
        player.release();
        player = null;
    }

    @Override
    protected void onResume() {
        super.onResume();
        setUpSimpleExoPlayer(STREAM_URI_MP4_VOD);
        setUoGlPlayerView();
        setUpTimer();
    }

    @Override
    protected void onPause() {
        super.onPause();
        releasePlayer();
        if (playerTimer != null) {
            playerTimer.stop();
            playerTimer.removeMessages(0);
        }
    }


    @Override
    public void onProgress(@NotNull String progress) {
        showProgressDialog(true);
        STREAM_URI_MP4_VOD = Environment.getExternalStorageDirectory().toString()+"/cybexo_app/merge.mp4";
    }

    @Override
    public void onSuccess(@NotNull File convertedFile, @NotNull String type) {
        showProgressDialog(false);

    }

    @Override
    public void onFailure(@NotNull Exception error) {
        showProgressDialog(false);

    }

    @Override
    public void onNotAvailable(@NotNull Exception error) {
        showProgressDialog(false);

    }

    @Override
    public void onFinish() {
        showProgressDialog(false);

    }


}
