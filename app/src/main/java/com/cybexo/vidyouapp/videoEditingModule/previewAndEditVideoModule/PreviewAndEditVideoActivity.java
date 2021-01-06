package com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.VideoView;

import androidx.annotation.Nullable;

import com.blackbox.ffmpeg.examples.callback.FFMpegCallback;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.activity.PostVideoActivity;
import com.cybexo.vidyouapp.activity.search.MyMusicActivity;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.utils.Utils;
import com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule.audioVideoMerge.AudioVideoMerger;
import com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule.textAndStickerOnVideo.PreviewVideoActivity;
import com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule.videoTrimmer.VideoTrimmerActivity;

import org.jetbrains.annotations.NotNull;

import java.io.File;

public class PreviewAndEditVideoActivity extends BaseActivity implements View.OnClickListener, FFMpegCallback {
    Button btn_sticker_on_video, btn_Video_Trimer, btn_Video_BackgroundMusic, btn_txt_on_video;
    private VideoView videoView;
    private int stopPosition;
    public static String filePath = "";
    String mergePath = "";
    Button imgDone;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);
        filePath = getIntent().getStringExtra(Constants.ARG_PARAM1);
        intiUi();
    }

    private void intiUi() {
        intiView();
        intiVideoView();
        intiClickListener();
    }


    private void intiView() {
        imgDone = findViewById(R.id.imgDone);
        btn_sticker_on_video = findViewById(R.id.btn_sticker_on_video);
        btn_Video_Trimer = findViewById(R.id.btn_Video_Trimer);
        btn_Video_BackgroundMusic = findViewById(R.id.btn_Video_BackgroundMusic);
        btn_txt_on_video = findViewById(R.id.btn_txt_on_video);
        int version = Build.VERSION.SDK_INT;
        if (version==29){
            // todo for temporary purpose error=13, Permission denied
            btn_Video_BackgroundMusic.setVisibility(View.GONE);
        }

    }

    private void intiClickListener() {
        btn_sticker_on_video.setOnClickListener(this);
        btn_Video_Trimer.setOnClickListener(this);
        btn_Video_BackgroundMusic.setOnClickListener(this);
        btn_txt_on_video.setOnClickListener(this);
        imgDone.setOnClickListener(this);
    }

    private void intiVideoView() {
        videoView = findViewById(R.id.videoView);
        videoView.setVideoURI(Uri.parse(filePath));
        videoView.start();
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            @Override
            public void onPrepared(MediaPlayer mp) {
                mp.setLooping(true);
            }
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        videoView.pause();
    }

    @Override
    protected void onStop() {
        super.onStop();
        videoView.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        videoView.setVideoURI(Uri.parse(filePath));
        videoView.start();
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // close this activity and return to preview activity (if there is any)
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_sticker_on_video:
            case R.id.btn_txt_on_video:
                startVideoTextOnStrkerActivity();
                break;

            case R.id.btn_Video_Trimer:
                startVideoTrimActivity();
                break;

            case R.id.btn_Video_BackgroundMusic:
//                changeBackgroundMusic();
                Intent intentMusicActivity=new Intent(PreviewAndEditVideoActivity.this,MyMusicActivity.class);
                startActivityForResult(intentMusicActivity,202);
                break;
            case R.id.imgDone:
                Intent intent = new Intent(PreviewAndEditVideoActivity.this, PostVideoActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, filePath);
                startActivity(intent);
                break;
        }
    }

    private void startVideoTextOnStrkerActivity() {
        Intent intent = new Intent(getApplicationContext(), PreviewVideoActivity.class);
        intent.putExtra(Constants.ARG_PARAM1, filePath);
        startActivity(intent);
    }

    private void startVideoTrimActivity() {
        Intent intent = new Intent(getApplicationContext(), VideoTrimmerActivity.class);
        intent.putExtra(Constants.ARG_PARAM1, filePath);
        startActivity(intent);

    }

    @Override
    public void onProgress(@NotNull String progress) {
        Utils.showLoger("onProgress");
    }

    @Override
    public void onSuccess(@NotNull File convertedFile, @NotNull String type) {
        showProgressDialog(false);
        Utils.showLoger("onSuccess");
        filePath = Environment.getExternalStorageDirectory().toString() + mergePath;
        videoView.setVideoURI(Uri.parse(filePath));
        videoView.start();
    }

    @Override
    public void onFailure(@NotNull Exception error) {
        showProgressDialog(false);
        Utils.showLoger("onFailure");

    }

    @Override
    public void onNotAvailable(@NotNull Exception error) {
        showProgressDialog(false);
        Utils.showLoger("onNotAvailable");


    }

    @Override
    public void onFinish() {
        Utils.showLoger("onFinish");
        showProgressDialog(false);

    }

    private void changeBackgroundMusic(String stringExtra) {
        Utils.showLoger("changeBackgroundMusic");
        showProgressDialog(true);
        mergePath = "/cybexo_app/exo_marge_" + System.currentTimeMillis() + ".mp4";
        AudioVideoMerger.Companion.with(getApplication())
                .setAudioFile(new File(stringExtra))
                .setVideoFile(new File(filePath))
                .setOutputPath(Environment.getExternalStorageDirectory().toString())
                .setOutputFileName(mergePath)
                .setCallback(this)
                .merge();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data!=null && data.getData()!=null){
            Utils.showLoger("requestCode "+requestCode);
            Utils.showLoger("resultCode "+resultCode);
            Utils.showLoger("data "+data.getData());
            Utils.showLoger("uri "+   data.getParcelableExtra(Constants.ARG_PARAM1)  );
            Utils.showLoger("uri "+   data.getStringExtra(Constants.ARG_PARAM1)  );
            changeBackgroundMusic(data.getStringExtra(Constants.ARG_PARAM1));
        }

    }

    // add sticker //


}