package com.cybexo.vidyouapp.videoEditingModule;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.opengl.GLException;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.anilokcun.uwmediapicker.UwMediaPicker;
import com.blackbox.ffmpeg.examples.callback.FFMpegCallback;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.activity.search.SoundSearchActivity;
import com.cybexo.vidyouapp.adapter.VideoFilterAdapter;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.dialog.CommonTwoButtonDialog;
import com.cybexo.vidyouapp.interfaces.CommonTwoValueListener;
import com.cybexo.vidyouapp.model.common.RecordingVideo;
import com.cybexo.vidyouapp.utils.Utils;
import com.cybexo.vidyouapp.videoEditingModule.filter.FilterType;
import com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule.PreviewAndEditVideoActivity;
import com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule.audioVideoMerge.AudioVideoMerger;
import com.cybexo.vidyouapp.videoEditingModule.previewAndEditVideoModule.videoTrimmer.VideoTrimmerActivity;
import com.cybexo.vidyouapp.wiget.SampleCameraGLView;
import com.daasuu.gpuv.camerarecorder.CameraRecordListener;
import com.daasuu.gpuv.camerarecorder.GPUCameraRecorder;
import com.daasuu.gpuv.camerarecorder.GPUCameraRecorderBuilder;
import com.daasuu.gpuv.camerarecorder.LensFacing;
import com.daasuu.gpuv.egl.filter.GlFilter;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;
import com.github.hiteshsondhi88.libffmpeg.ExecuteBinaryResponseHandler;
import com.github.hiteshsondhi88.libffmpeg.FFmpeg;
import com.github.hiteshsondhi88.libffmpeg.LoadBinaryResponseHandler;
import com.github.hiteshsondhi88.libffmpeg.exceptions.FFmpegCommandAlreadyRunningException;
import com.github.hiteshsondhi88.libffmpeg.exceptions.FFmpegNotSupportedException;
import com.github.ybq.android.spinkit.SpinKitView;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.container.mp4.MovieCreator;
import com.googlecode.mp4parser.authoring.tracks.AppendTrack;
import com.homesoft.encoder.Muxer;
import com.homesoft.encoder.MuxingCompletionListener;
import com.iammert.library.cameravideobuttonlib.CameraVideoButton;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.IntBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;

import static com.potyvideo.library.utils.PathUtil.isDownloadsDocument;
import static com.potyvideo.library.utils.PathUtil.isExternalStorageDocument;
import static com.potyvideo.library.utils.PathUtil.isMediaDocument;

public class BaseCameraActivity extends BaseActivity implements View.OnClickListener, FFMpegCallback {

    TextView txtTime_0_3x, txtTime_0_5x, txtTime_1x, txtTime_2x, txtTime_3x, txtSound;
    private String VIDEO_SAVING_FOLDER_NAME = "/cybexo_app/";
    private ArrayList<RecordingVideo> videoPartsPathList;
    private static final String FILEPATH = "filepath";
    protected LensFacing lensFacing = LensFacing.BACK;
    private boolean isVideoTimeSelectionShow = false;
    LinearLayout videoSpeedTimeLayout, toolsLayout, gallaryLayout;
    private boolean isSlowOrFastPLayAdded = true;
    private String VIDEO_SAVING_FILE_NAME = null;
    LinearLayout videoProgressLayout, timeLayout;
    CameraVideoButton btn_animated_video_record;
    public GPUCameraRecorder GPUCameraRecorder;
    private SampleCameraGLView sampleGLView;
    private boolean toggleClick = false;
    private boolean isEffetShow = false;
    private boolean isFlashOn = false;
    RecyclerView filterRecyclerView;
    Button btn_Done, btn_video_back;
    private TextView txt15, txt60;
    private Uri selectedVideoUri;
    FileChannel mergeVideoPath;
    GlFilter selectedGlFilter;
    boolean is15_sec_selected;
    ImageView imgOpenGallery;
    SpinKitView progressBar;
    private String filePath;
    private FFmpeg ffmpeg;
    int VIDEO_SPEED = 0;
    MediaPlayer mPlayer;
    Button btn_flash;
    Uri musicURI;

//    protected int cameraWidth = 1280,
//            cameraHeight = 720,
//            videoWidth = 720,
//            videoHeight = 1280,
//            videoCount = 0;


    protected int cameraWidth = 720,
            cameraHeight = 1450,
            videoWidth = 720,
            videoHeight = 1450,
            videoCount = 0;
    public long startTime,
            endTime,
            currentVideoTime,
            remainingTime = Constants.VIDEO_TIME_ONE;


    protected void onCreateActivity() {
        intiView();
        setVideoAndCameraDiamentions();
        intiClickListener();
        populateVideoFilterList();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }

    private void setVideoAndCameraDiamentions() {
        cameraWidth = getWindowManager().getDefaultDisplay().getWidth();
        cameraHeight = getWindowManager().getDefaultDisplay().getHeight();

        videoWidth = getWindowManager().getDefaultDisplay().getWidth();
        videoHeight = getWindowManager().getDefaultDisplay().getHeight();
    }

    private void populateVideoFilterList() {
        final List<FilterType> filterTypes = FilterType.createFilterList();
        VideoFilterAdapter adapter = new VideoFilterAdapter(filterTypes, getApplicationContext(), position -> {
            if (GPUCameraRecorder != null) {
                selectedGlFilter = FilterType.createGlFilter(filterTypes.get(position), getApplicationContext());
                GPUCameraRecorder.setFilter(selectedGlFilter);
            }
        });
        LinearLayoutManager horizontalLayoutManagaer
                = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.HORIZONTAL, false);
        filterRecyclerView.setLayoutManager(horizontalLayoutManagaer);
        filterRecyclerView.setAdapter(adapter);


    }

    private void intiView() {
        mPlayer = new MediaPlayer();

        videoPartsPathList = new ArrayList<>();
        txt15 = findViewById(R.id.txt15);
        txt60 = findViewById(R.id.txt60);
        txtSound = findViewById(R.id.txtSound);
        btn_Done = findViewById(R.id.btn_Done);
        btn_flash = findViewById(R.id.btn_flash);
        txtTime_1x = findViewById(R.id.txtTime_1x);
        txtTime_2x = findViewById(R.id.txtTime_2x);
        txtTime_3x = findViewById(R.id.txtTime_3x);
        timeLayout = findViewById(R.id.timeLayout);
        toolsLayout = findViewById(R.id.toolsLayout);
        progressBar = findViewById(R.id.progressBar);
        txtTime_0_3x = findViewById(R.id.txtTime_0_3x);
        txtTime_0_5x = findViewById(R.id.txtTime_0_5x);
        btn_video_back = findViewById(R.id.btn_video_back);
        imgOpenGallery = findViewById(R.id.imgOpenGallery);
        gallaryLayout = findViewById(R.id.gallaryLayout);
        filterRecyclerView = findViewById(R.id.filterRecyclerView);
        videoProgressLayout = findViewById(R.id.videoProgressLayout);
        videoSpeedTimeLayout = findViewById(R.id.videoSpeedTimeLayout);
        btn_animated_video_record = findViewById(R.id.btn_animated_video_record);
        updateVideoTimeUi(txtTime_1x, txtTime_0_5x, txtTime_0_3x, txtTime_2x, txtTime_3x);
//        btn_Done.setVisibility(View.INVISIBLE);
        loadFFMpegBinary();

    }

    private void playMusic() {
        try {
            mPlayer.setDataSource(getApplicationContext(), musicURI);
        } catch (IllegalArgumentException e) {
            Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();
        } catch (SecurityException e) {

            Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();

        } catch (IllegalStateException e) {

            Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();

        } catch (IOException e) {

            e.printStackTrace();

        }

        try {

            mPlayer.prepare();

        } catch (IllegalStateException e) {

            Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();

        } catch (IOException e) {

            Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();
        }
    }

    private void intiClickListener() {
        btn_animated_video_record.setActionListener(new CameraVideoButton.ActionListener() {
            @Override
            public void onStartRecord() {
                startVideoRecording();
                if (musicURI != null) {
                    mPlayer.start();
                }
            }

            @Override
            public void onEndRecord() {
                endVideoRecording();
                if (musicURI != null) {
                    mPlayer.pause();

                }
            }

            @Override
            public void onDurationTooShortError() {
                Utils.showLoger("onDurationTooShortError");
            }

            @Override
            public void onSingleTap() {
                Utils.showLoger("onDurationTooShortError");
            }
        });

        btn_video_back.setOnClickListener(view -> showDiscardClipDialog());

        txt15.setOnClickListener(view -> {
            is15_sec_selected = true;
            changeVideoTimeColor(Constants.VIDEO_TIME_ONE, txt15, txt60);
        });

        txt60.setOnClickListener(view -> {
            is15_sec_selected = false;
            changeVideoTimeColor(Constants.VIDEO_TIME_TWO, txt60, txt15);
        });

        btn_Done.setOnClickListener(view -> {

            if(TimeUnit.MILLISECONDS.toSeconds(remainingTime)<=11){
                progressBar.setVisibility(View.VISIBLE);
                appendTwoVideos();
                GPUCameraRecorder.stop();
                GPUCameraRecorder.notifyOnDone();
                checkBackAndDoneButtonStatus(false, false);
                videoSpeedTimeLayout.setVisibility(View.GONE);
                btn_animated_video_record.setVisibility(View.GONE);
            }else {
                Utils.showToast(this,"Video must be grater then 4 second .");
            }

        });

        findViewById(R.id.btn_Effect).setOnClickListener(v -> {
            filterRecyclerView.setVisibility(View.VISIBLE);
            if (isEffetShow) {
                hideEffectLayout();

            } else {
                showEffectLayout();

            }
        });
        findViewById(R.id.btn_Timer).setOnClickListener(v -> {
            if (isVideoTimeSelectionShow) {
                hideVideoSpeedLayout();
            } else {
                showVideoSpeedLayout();
            }
        });

        findViewById(R.id.btn_flash).setOnClickListener(v -> {
            if (isFlashOn) {
                btn_flash.setBackgroundResource(R.drawable.ic_camra_flash_off);
                isFlashOn = false;
            } else {
                btn_flash.setBackgroundResource(R.drawable.ic_camra_flash_on);
                isFlashOn = true;
            }

            if (GPUCameraRecorder != null && GPUCameraRecorder.isFlashSupport()) {
                GPUCameraRecorder.switchFlashMode();
                GPUCameraRecorder.changeAutoFocus();
            }
        });

        findViewById(R.id.btn_switch_camera).setOnClickListener(v -> {
            switchCameraFacing();
        });

        findViewById(R.id.btn_image_capture).setOnClickListener(v -> {
            captureBitmap(bitmap -> {
                new Handler().post(() -> {
                    String imagePath = getImageFilePath();
                    saveAsPngImage(bitmap, imagePath);
                    exportPngToGallery(getApplicationContext(), imagePath);
                });
            });
        });
        txtTime_0_3x.setOnClickListener(this);
        txtTime_0_5x.setOnClickListener(this);
        txtTime_1x.setOnClickListener(this);
        txtTime_2x.setOnClickListener(this);
        txtTime_3x.setOnClickListener(this);
        txtSound.setOnClickListener(this);
        imgOpenGallery.setOnClickListener(this);
    }

    private void checkBackAndDoneButtonStatus(boolean isBtnDoneShow, boolean isBackButtonShow) {
        if (isBtnDoneShow) {
            if (videoCount != 0) {

                btn_Done.setVisibility(View.VISIBLE);
            }
        } else {
            btn_Done.setVisibility(View.GONE);
        }
        if (isBackButtonShow) {
            if (videoCount != 0) {
                btn_video_back.setVisibility(View.VISIBLE);
            }
        } else {
            btn_video_back.setVisibility(View.GONE);
        }

    }

    private void switchCameraFacing() {
        releaseCamera();
        if (lensFacing == LensFacing.BACK) {
            lensFacing = LensFacing.FRONT;
        } else {
            lensFacing = LensFacing.BACK;
        }
        toggleClick = true;

        YoYo.with(Techniques.FlipInY)
                .duration(1500)
                .repeat(0)
                .playOn(findViewById(R.id.btn_switch_camera));
    }

    private void endVideoRecording() {
        Utils.showLoger("endVideoRecording");
        endTime = System.currentTimeMillis();
        GPUCameraRecorder.stop();
        currentVideoTime = endTime - startTime;
        remainingTime = remainingTime - currentVideoTime;
        videoPartsPathList.get(videoCount).setVideoTime(currentVideoTime);
        if (remainingTime < 5) {
            btn_animated_video_record.setVisibility(View.GONE);
        }
        Utils.showLoger("remainingTime  in second " + TimeUnit.MILLISECONDS.toSeconds(remainingTime));
        videoCount++;
        addViewInLayoutForVideo();
        checkBackAndDoneButtonStatus(true, true);

    }

    private void startVideoRecording() {
        btn_animated_video_record.setVideoDuration(remainingTime);
        startTime = System.currentTimeMillis();
        RecordingVideo currrentVideo = new RecordingVideo();
        currrentVideo.setVideoPath(getVideoFilePath());
        currrentVideo.setVideoTime(0);
        videoPartsPathList.add(videoCount, currrentVideo);
        GPUCameraRecorder.start(videoPartsPathList.get(videoCount).getVideoPath());
        checkBackAndDoneButtonStatus(true, true);
        txtSound.setVisibility(View.GONE);
        gallaryLayout.setVisibility(View.GONE);
        timeLayout.setVisibility(View.GONE);
    }

    private void changeVideoTimeColor(long time, TextView txtActive, TextView txtInactive) {
        remainingTime = time;
        txtActive.setTextColor(Utils.getColor(getApplicationContext(), R.color.colorWhite));
        txtInactive.setTextColor(Utils.getColor(getApplicationContext(), R.color.gary));
    }

    private void showVideoSpeedLayout() {
        videoSpeedTimeLayout.setVisibility(View.VISIBLE);
        isVideoTimeSelectionShow = true;
        Utils.viewAnimate(findViewById(R.id.videoSpeedTimeLayout), Techniques.SlideInUp);
    }

    private void hideVideoSpeedLayout() {
        isVideoTimeSelectionShow = false;
        Utils.viewAnimate(findViewById(R.id.videoSpeedTimeLayout), Techniques.SlideOutDown);
    }

    private void showEffectLayout() {
        isEffetShow = true;
        Utils.viewAnimate(findViewById(R.id.filterRecyclerView), Techniques.SlideInUp);
        Utils.viewAnimate(findViewById(R.id.toolsLayout), Techniques.SlideOutDown);
        btn_animated_video_record.setVisibility(View.GONE);
        checkBackAndDoneButtonStatus(false, false);
        gallaryLayout.setVisibility(View.GONE);
        timeLayout.setVisibility(View.GONE);


    }

    private void hideEffectLayout() {
        isEffetShow = false;
        Utils.viewAnimate(findViewById(R.id.filterRecyclerView), Techniques.SlideOutDown);
        Utils.viewAnimate(findViewById(R.id.toolsLayout), Techniques.SlideInUp);
        btn_animated_video_record.setVisibility(View.VISIBLE);
        checkBackAndDoneButtonStatus(true, true);
        if (videoCount == 0) {
            gallaryLayout.setVisibility(View.VISIBLE);
            timeLayout.setVisibility(View.VISIBLE);
        }
    }

    private void showDiscardClipDialog() {
        CommonTwoButtonDialog commonTwoButtonDialog = new CommonTwoButtonDialog(this, "", "Discard the last clip?", "delete", "cancel", new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String action, String value) {
                if (action.equals("Done")) {
                    if (videoCount > 0) {
                        --videoCount;
                        btn_animated_video_record.setVisibility(View.VISIBLE);
                        remainingTime = remainingTime + videoPartsPathList.get(videoCount).getVideoTime();
                        btn_animated_video_record.setVideoDuration(remainingTime);
                        videoPartsPathList.remove(videoCount);
                        videoProgressLayout.removeViewAt(videoCount);
                        if (musicURI != null) {
                            if (is15_sec_selected) {
                                mPlayer.seekTo((int) (Constants.VIDEO_TIME_ONE - remainingTime));
                            } else {
                                mPlayer.seekTo((int) (Constants.VIDEO_TIME_TWO - remainingTime));
                            }
                        }

                        if (videoCount == 0) {

                            checkBackAndDoneButtonStatus(false, false);
                            txtSound.setVisibility(View.VISIBLE);
                            gallaryLayout.setVisibility(View.VISIBLE);
                            timeLayout.setVisibility(View.VISIBLE);
                        }
                    }
                }
            }
        });

        Utils.setDialogCommonProperties(commonTwoButtonDialog);

    }

    private void showDiscardAllClipsDialog() {
        CommonTwoButtonDialog commonTwoButtonDialog = new CommonTwoButtonDialog(this, "", "Discard current sound and recording progress?", "exit", "cancel", new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String action, String value) {
                if (action.equals("Done")) {
                    deleteTemporaryVideosFiles(new File(Environment.getExternalStorageDirectory(), "Social_app"));
                }
            }
        });

        Utils.setDialogCommonProperties(commonTwoButtonDialog);

    }

    private void addViewInLayoutForVideo() {
        LinearLayout myLayout = new LinearLayout(this);
        myLayout.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.app_button_round_app_color));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT, 1.0f
        );
        params.setMargins(0, 0, 10, 0);
        myLayout.setLayoutParams(params);
        videoProgressLayout.addView(myLayout);
    }

    @Override
    protected void onResume() {
        super.onResume();
        setUpCamera();
        if (btn_video_back != null) {
            if (videoCount == 0) {
                btn_Done.setVisibility(View.GONE);
                progressBar.setVisibility(View.GONE);
                btn_video_back.setVisibility(View.GONE);
            } else {
                btn_Done.setVisibility(View.VISIBLE);
//                progressBar.setVisibility(View.VISIBLE);
                btn_video_back.setVisibility(View.VISIBLE);
            }
            btn_animated_video_record.setVisibility(View.VISIBLE);

            if (GPUCameraRecorder != null) {

                if (selectedGlFilter != null) {
                    GPUCameraRecorder.setFilter(selectedGlFilter);
                }
            }
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        releaseCamera();
    }

    @Override
    public void onBackPressed() {
        if (isEffetShow) {
            hideEffectLayout();
        } else {
            if (videoPartsPathList.size() > 0) {
                showDiscardAllClipsDialog();
            } else {
                super.onBackPressed();
            }
        }
    }

    private void releaseCamera() {
        if (sampleGLView != null) {
            sampleGLView.onPause();
        }

        if (GPUCameraRecorder != null) {
            GPUCameraRecorder.stop();
            GPUCameraRecorder.release();
            GPUCameraRecorder = null;
        }

        if (sampleGLView != null) {
            ((FrameLayout) findViewById(R.id.wrap_view)).removeView(sampleGLView);
            sampleGLView = null;
        }
    }

    private void setUpCameraView() {
        runOnUiThread(() -> {
            FrameLayout frameLayout = findViewById(R.id.wrap_view);
            frameLayout.removeAllViews();
            sampleGLView = null;
            sampleGLView = new SampleCameraGLView(getApplicationContext());
            sampleGLView.setTouchListener((event, width, height) -> {
                if (GPUCameraRecorder == null) return;
                GPUCameraRecorder.changeManualFocusPoint(event.getX(), event.getY(), width, height);
            });
            frameLayout.addView(sampleGLView);
        });
    }

    private void setUpCamera() {
        setUpCameraView();

        GPUCameraRecorder = new GPUCameraRecorderBuilder(this, sampleGLView)
                //.recordNoFilter(true)
                .cameraRecordListener(new CameraRecordListener() {
                    @Override
                    public void onGetFlashSupport(boolean flashSupport) {
                        runOnUiThread(() -> {
                            findViewById(R.id.btn_flash).setEnabled(flashSupport);
                        });
                    }

                    @Override
                    public void onRecordComplete() {
                        exportMp4ToGallery(getApplicationContext(), videoPartsPathList.get(videoCount - 1).getVideoPath());
                    }

                    @Override
                    public void onRecordStart() {
                        runOnUiThread(() -> {
                        });
                    }

                    @Override
                    public void onError(Exception exception) {
                        Log.e("GPUCameraRecorder", exception.toString());
                    }

                    @Override
                    public void onCameraThreadFinish() {
                        if (toggleClick) {
                            runOnUiThread(() -> {
                                setUpCamera();
                            });
                        }
                        toggleClick = false;
                    }

                    @Override
                    public void onVideoFileReady() {

                    }
                })
                .videoSize(videoWidth, videoHeight)
                .cameraSize(cameraWidth, cameraHeight)
                .lensFacing(lensFacing)
                .build();


    }

    @Override
    public void onClick(View view) {

        switch (view.getId()) {
            case R.id.txtTime_0_3x:
                VIDEO_SPEED = -2;
                updateVideoTimeUi(txtTime_0_3x, txtTime_0_5x, txtTime_1x, txtTime_2x, txtTime_3x);
                break;
            case R.id.txtTime_0_5x:
                VIDEO_SPEED = -1;
                updateVideoTimeUi(txtTime_0_5x, txtTime_0_3x, txtTime_1x, txtTime_2x, txtTime_3x);
                break;
            case R.id.txtTime_1x:
                VIDEO_SPEED = 0;
                updateVideoTimeUi(txtTime_1x, txtTime_0_5x, txtTime_0_3x, txtTime_2x, txtTime_3x);
                break;
            case R.id.txtTime_2x:
                VIDEO_SPEED = 1;
                updateVideoTimeUi(txtTime_2x, txtTime_0_5x, txtTime_1x, txtTime_0_3x, txtTime_3x);
                break;
            case R.id.txtTime_3x:
                VIDEO_SPEED = 2;
                updateVideoTimeUi(txtTime_3x, txtTime_0_5x, txtTime_1x, txtTime_2x, txtTime_0_3x);
                break;
            case R.id.txtSound:
                Intent intentMusicActivity = new Intent(getApplicationContext(), SoundSearchActivity.class);
                startActivityForResult(intentMusicActivity, 203);
                break;
            case R.id.imgOpenGallery:
                selectVideo();
                break;
        }
    }

    private void selectVideo() {
        UwMediaPicker.Companion.with(this)
                .setRequestCode(303)
                .setGalleryMode(UwMediaPicker.GalleryMode.VideoGallery)
                .setGridColumnCount(2)
                .setMaxSelectableMediaCount(1)
                .setLightStatusBar(true)
                .enableImageCompression(true)
                .setCompressionMaxWidth(1280F)
                .setCompressionMaxHeight(720F)
                .setCompressionQuality(85)
                .open();
// images
//        UwMediaPicker.Companion
//                .with(this)                        // Activity or Fragment
//                .setGalleryMode(UwMediaPicker.GalleryMode.ImageGallery) // GalleryMode: ImageGallery/VideoGallery/ImageAndVideoGallery, default is ImageGallery
//                .setGridColumnCount(4)
//                .setRequestCode(403)// Grid column count, default is 3
//                .setMaxSelectableMediaCount(10)                         // Maximum selectable media count, default is null which means infinite
//                .setLightStatusBar(true)                                // Is llight status bar enable, default is true
//                .enableImageCompression(true)                // Is image compression enable, default is false
//                .setCompressionMaxWidth(1280F)                // Compressed image's max width px, default is 1280
//                .setCompressionMaxHeight(720F)                // Compressed image's max height px, default is 720
//                .setCompressFormat(Bitmap.CompressFormat.JPEG)        // Compressed image's format, default is JPEG
//                .setCompressionQuality(85)                // Image compression quality, default is 85
//                .setCompressedFileDestinationPath(getAndroidMoviesFolder().getAbsolutePath() + "/" + new SimpleDateFormat("yyyyMM_dd-HHmmss").format(new Date()) + "images_to_video.mp4")    // Compressed image file's destination path, default is "${application.getExternalFilesDir(null).path}/Pictures"
//                .open();


    }


    public void downloadMusicUrl() {
        Utils.showLoger("BaseCameraActivity value " + AddVideoRecordingCameraActivity.value);
        Utils.showLoger("BaseCameraActivity key " + AddVideoRecordingCameraActivity.key);
        if (AddVideoRecordingCameraActivity.value != null && AddVideoRecordingCameraActivity.key != null) {
            musicURI = Uri.parse(AddVideoRecordingCameraActivity.value);
            if (musicURI != null && mPlayer != null) {
                mPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                playMusic();
            }
        }

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Utils.showLoger("BaseCameraActivity requestCode " + requestCode);
        Utils.showLoger("BaseCameraActivity resultCode " + resultCode);
        if (requestCode == 203 && resultCode == 1) {

            Utils.showLoger("BaseCameraActivity  Constants.TEST " + Constants.SONG_PATH);
            if (data != null && data.getData() != null) {
                Utils.showLoger("BaseCameraActivity ARG_PARAM1 " + data.getParcelableExtra(Constants.ARG_PARAM1));
                Utils.showLoger("BaseCameraActivity ARG_PARAM2 " + data.getStringExtra(Constants.ARG_PARAM2));
                musicURI = Uri.parse(data.getStringExtra(Constants.ARG_PARAM1));
                txtSound.setText("" + data.getStringExtra(Constants.ARG_PARAM2));
                if (musicURI != null && mPlayer != null) {
                    mPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                    playMusic();
                }

            } else {
                musicURI = Uri.parse(Constants.SONG_PATH);
                txtSound.setText("" + Constants.SONG_NAME);
                if (musicURI != null && mPlayer != null) {
                    mPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                    playMusic();
                }
                Utils.showLoger("BaseCameraActivity data null ");
            }
        }
        if (data != null && resultCode == Activity.RESULT_OK && requestCode == 303) {
            Utils.showLoger("BaseCameraActivity  requestCode  " + requestCode);
            String[] selectedVideosPathsList = data.getStringArrayExtra(UwMediaPicker.UwMediaPickerVideosArrayKey);
            if (selectedVideosPathsList != null && selectedVideosPathsList.length > 0) {
                Utils.showLoger("selectedVideosPathsList " + selectedVideosPathsList[0]);
                filePath = selectedVideosPathsList[0];
                Utils.showLoger("videoFilePath " + filePath);
//                openVideoPreviewsActivity(filePath, isSlowOrFastPLayAdded);

                Intent intent = new Intent(getApplicationContext(), VideoTrimmerActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, filePath);
                startActivity(intent);
            } else {
                Utils.showLoger("selectedVideosPathsList null ");
            }

            progressBar.setVisibility(View.VISIBLE);
            if (GPUCameraRecorder != null) {
                GPUCameraRecorder.stop();
                GPUCameraRecorder.notifyOnDone();
            }

            checkBackAndDoneButtonStatus(false, false);
            videoSpeedTimeLayout.setVisibility(View.GONE);
            btn_animated_video_record.setVisibility(View.GONE);

        }
        if (data != null && resultCode == Activity.RESULT_OK && requestCode == 403) {

            String[] selectedVideosPathsList = data.getStringArrayExtra(UwMediaPicker.UwMediaPickerImagesArrayKey);
            Muxer muxer = new Muxer(getApplicationContext(), new File(getAndroidMoviesFolder().getAbsolutePath() + "/" + new SimpleDateFormat("yyyyMM_dd-HHmmss").format(new Date()) + "images_to_video.mp4"));
            ArrayList<String> imagesList = new ArrayList<>();

            for (int i = 0; i < selectedVideosPathsList.length; i++) {
                imagesList.add(selectedVideosPathsList[i]);
            }

            progressBar.setVisibility(View.VISIBLE);
            if (GPUCameraRecorder != null) {
                GPUCameraRecorder.stop();
                GPUCameraRecorder.notifyOnDone();
            }


            checkBackAndDoneButtonStatus(false, false);
            videoSpeedTimeLayout.setVisibility(View.GONE);
            btn_animated_video_record.setVisibility(View.GONE);
            muxer.setOnMuxingCompletedListener(new MuxingCompletionListener() {
                @Override
                public void onVideoSuccessful(@NotNull File file) {
                    Utils.showLoger("Video muxed - file path: ${file.absolutePath}");
                }

                @Override
                public void onVideoError(@NotNull Throwable throwable) {
                    Utils.showLoger("There was an error muxing the video");
                }
            });

            Thread thread = new Thread() {
                @Override
                public void run() {
                    muxer.mux(imagesList, R.raw.file_example);
                }
            };

            thread.start();

        }

    }

    private void updateVideoTimeUi(TextView txtTimeActive, TextView txtTimeInActiveOne, TextView txtTimeInActiveTwo, TextView txtTimeInActiveThree, TextView txtTimeInActiveFour) {
        txtTimeActive.setTextColor(Utils.getColor(getApplicationContext(), R.color.colorBlack));
        txtTimeInActiveOne.setTextColor(Utils.getColor(getApplicationContext(), R.color.colorWhite));
        txtTimeInActiveTwo.setTextColor(Utils.getColor(getApplicationContext(), R.color.colorWhite));
        txtTimeInActiveThree.setTextColor(Utils.getColor(getApplicationContext(), R.color.colorWhite));
        txtTimeInActiveFour.setTextColor(Utils.getColor(getApplicationContext(), R.color.colorWhite));

        txtTimeActive.setBackgroundColor(Utils.getColor(getApplicationContext(), R.color.colorWhite));
        txtTimeInActiveOne.setBackgroundColor(Utils.getColor(getApplicationContext(), R.color.transparent));
        txtTimeInActiveTwo.setBackgroundColor(Utils.getColor(getApplicationContext(), R.color.transparent));
        txtTimeInActiveThree.setBackgroundColor(Utils.getColor(getApplicationContext(), R.color.transparent));
        txtTimeInActiveFour.setBackgroundColor(Utils.getColor(getApplicationContext(), R.color.transparent));
    }

    @Override
    public void onProgress(@NotNull String progress) {

    }

    @Override
    public void onSuccess(@NotNull File convertedFile, @NotNull String type) {

    }

    @Override
    public void onFailure(@NotNull Exception error) {

    }

    @Override
    public void onNotAvailable(@NotNull Exception error) {

    }

    @Override
    public void onFinish() {

    }

    private interface BitmapReadyCallbacks {
        void onBitmapReady(Bitmap bitmap);
    }

    private void captureBitmap(final BitmapReadyCallbacks bitmapReadyCallbacks) {
        sampleGLView.queueEvent(() -> {
            EGL10 egl = (EGL10) EGLContext.getEGL();
            GL10 gl = (GL10) egl.eglGetCurrentContext().getGL();
            Bitmap snapshotBitmap = createBitmapFromGLSurface(sampleGLView.getMeasuredWidth(), sampleGLView.getMeasuredHeight(), gl);

            runOnUiThread(() -> {
                bitmapReadyCallbacks.onBitmapReady(snapshotBitmap);
            });
        });
    }

    private Bitmap createBitmapFromGLSurface(int w, int h, GL10 gl) {

        int[] bitmapBuffer = new int[w * h];
        int[] bitmapSource = new int[w * h];
        IntBuffer intBuffer = IntBuffer.wrap(bitmapBuffer);
        intBuffer.position(0);

        try {
            gl.glReadPixels(0, 0, w, h, GL10.GL_RGBA, GL10.GL_UNSIGNED_BYTE, intBuffer);
            int offset1, offset2, texturePixel, blue, red, pixel;
            for (int i = 0; i < h; i++) {
                offset1 = i * w;
                offset2 = (h - i - 1) * w;
                for (int j = 0; j < w; j++) {
                    texturePixel = bitmapBuffer[offset1 + j];
                    blue = (texturePixel >> 16) & 0xff;
                    red = (texturePixel << 16) & 0x00ff0000;
                    pixel = (texturePixel & 0xff00ff00) | red | blue;
                    bitmapSource[offset2 + j] = pixel;
                }
            }
        } catch (GLException e) {
            Utils.showLoger("createBitmapFromGLSurface: " + e.getMessage());
            return null;
        }

        return Bitmap.createBitmap(bitmapSource, w, h, Bitmap.Config.ARGB_8888);
    }

    public void saveAsPngImage(Bitmap bitmap, String filePath) {
        try {
            File file = new File(filePath);
            FileOutputStream outStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outStream);
            outStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void exportMp4ToGallery(Context context, String filePath) {
        Utils.showLoger("filePath............  " + filePath);
        final ContentValues values = new ContentValues(2);
        values.put(MediaStore.Video.Media.MIME_TYPE, "video/mp4");

        values.put(MediaStore.Video.Media.DATA, filePath);
        context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
                values);
        context.sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE,
                Uri.parse("file://" + filePath)));
    }

    public static String getVideoFilePath() {
        return getAndroidMoviesFolder().getAbsolutePath() + "/" + new SimpleDateFormat("yyyyMM_dd-HHmmss").format(new Date()) + "GPUCameraRecorder.mp4";
    }

    public static File getAndroidMoviesFolder() {
        File myDirectory = new File(Environment.getExternalStorageDirectory(), "Social_app");
        if (!myDirectory.exists()) {
            myDirectory.mkdirs();
        }
        return Environment.getExternalStoragePublicDirectory("Social_app");
    }

    private static void exportPngToGallery(Context context, String filePath) {
        Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
        File f = new File(filePath);
        Uri contentUri = Uri.fromFile(f);
        mediaScanIntent.setData(contentUri);
        context.sendBroadcast(mediaScanIntent);
    }

    public static String getImageFilePath() {
        return getAndroidImageFolder().getAbsolutePath() + "/" + new SimpleDateFormat("yyyyMM_dd-HHmmss").format(new Date()) + "GPUCameraRecorder.png";
    }

    public static File getAndroidImageFolder() {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
    }

    private void appendTwoVideos() {
        try {
            File myDirectory = new File(Environment.getExternalStorageDirectory(), VIDEO_SAVING_FOLDER_NAME);
            if (!myDirectory.exists()) {
                myDirectory.mkdirs();
            }
            Movie[] inMovies = new Movie[videoPartsPathList.size()];
            for (int i = 0; i < videoPartsPathList.size(); i++) {
                if (videoPartsPathList !=null && videoPartsPathList.get(i).getVideoPath()!=null){

                    inMovies[i] = MovieCreator.build(videoPartsPathList.get(i).getVideoPath());
                }
            }

            List<Track> videoTracks = new LinkedList<>();
            List<Track> audioTracks = new LinkedList<>();

            for (Movie m : inMovies) {
                for (Track t : m.getTracks()) {
                    if (t.getHandler().equals("soun")) {
                        audioTracks.add(t);
                    }
                    if (t.getHandler().equals("vide")) {
                        videoTracks.add(t);
                    }
                }
            }

            Movie result = new Movie();

            if (audioTracks.size() > 0) {
                result.addTrack(new AppendTrack(audioTracks
                        .toArray(new Track[audioTracks.size()])));
            }
            if (videoTracks.size() > 0) {
                result.addTrack(new AppendTrack(videoTracks
                        .toArray(new Track[videoTracks.size()])));
            }

            BasicContainer out = (BasicContainer) new DefaultMp4Builder().build(result);
            VIDEO_SAVING_FILE_NAME = "exo_video_" + System.currentTimeMillis() + ".mp4";
            mergeVideoPath = new RandomAccessFile(Environment.getExternalStorageDirectory() + VIDEO_SAVING_FOLDER_NAME + VIDEO_SAVING_FILE_NAME, "rw").getChannel();
            out.writeContainer(mergeVideoPath);
            mergeVideoPath.close();
            File videoFile = new File(Environment.getExternalStorageDirectory() + VIDEO_SAVING_FOLDER_NAME + VIDEO_SAVING_FILE_NAME);

            Utils.showLoger(" getImageContentUri  : " + getImageContentUri(getApplicationContext(), videoFile));

            selectedVideoUri = getImageContentUri(getApplicationContext(), videoFile);

            if (VIDEO_SPEED == -2) {
                if (selectedVideoUri != null) {
                    executeSlowMotionVideoCommand(-2);
                }
            } else if (VIDEO_SPEED == -1) {
                if (selectedVideoUri != null) {
                    executeSlowMotionVideoCommand(-1);
                }
            } else if (VIDEO_SPEED == 0) {


                isSlowOrFastPLayAdded = false;
                filePath = Environment.getExternalStorageDirectory() + VIDEO_SAVING_FOLDER_NAME + VIDEO_SAVING_FILE_NAME;
//                changeBackgroundMusic(musicURI);
                openVideoPreviewsActivity(filePath, isSlowOrFastPLayAdded);


            } else if (VIDEO_SPEED == 1) {
                if (selectedVideoUri != null) {
                    executeFastMotionVideoCommand(1);
                }
            } else if (VIDEO_SPEED == 2) {
                if (selectedVideoUri != null) {
                    executeFastMotionVideoCommand(2);
                }
            } else {
                Utils.showToastInfo(getApplicationContext(), "Something went roung");
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        String mFileName = Environment.getExternalStorageDirectory().getAbsolutePath();
        mFileName += "/" + "Social_app" + ".mp4";
        Utils.showLoger("appendTwoVideos mFileName" + mFileName);
    }

    private void openVideoPreviewsActivity(String filePath, boolean isSlowOrFastPLayAdded) {
//        btn_video_back.setVisibility(View.VISIBLE);
//        btn_Done.setVisibility(View.VISIBLE);
        checkBackAndDoneButtonStatus(true, true);
        btn_animated_video_record.setVisibility(View.VISIBLE);
        progressBar.setVisibility(View.GONE);
        Intent intent = new Intent(getApplicationContext(), PreviewAndEditVideoActivity.class);
        intent.putExtra(Constants.ARG_PARAM1, filePath);
        intent.putExtra(Constants.ARG_PARAM2, isSlowOrFastPLayAdded);
        startActivity(intent);

    }

    public boolean deleteTemporaryVideosFiles(File file) {
        if (file.exists()) {
            File[] files = file.listFiles();
            if (files == null) {
                return true;
            }
            for (File value : files) {
                if (value.isDirectory()) {
                    deleteTemporaryVideosFiles(value);
                } else {
                    value.delete();
                    finish();
                }
            }

        }

        return (file.delete());

    }

    private void executeFastMotionVideoCommand(int speed) {
        Utils.showLoger("executeFastMotionVideoCommand " + speed);
        File moviesDir = Environment.getExternalStoragePublicDirectory(
                "cybexo_app"
        );

        String yourRealPath = getPath(getApplicationContext(), selectedVideoUri);
        File dest = new File(moviesDir, VIDEO_SAVING_FILE_NAME);

        Utils.showLoger("executeFastMotionVideoCommand " + "startTrim: src: " + yourRealPath);
        Utils.showLoger("executeFastMotionVideoCommand " + "startTrim: dest: " + dest.getAbsolutePath());
        filePath = dest.getAbsolutePath();
        String[] complexCommand;
        if (speed == 1) {

            complexCommand = new String[]{"-y", "-i", yourRealPath, "-filter_complex", "[0:v]setpts=0.5*PTS[v];[0:a]atempo=1.5[a]", "-map", "[v]", "-map", "[a]", "-b:v", "2097k", "-r", "60", "-vcodec", "mpeg4", filePath};

        } else {
            complexCommand = new String[]{"-y", "-i", yourRealPath, "-filter_complex", "[0:v]setpts=0.5*PTS[v];[0:a]atempo=2.0[a]", "-map", "[v]", "-map", "[a]", "-b:v", "2097k", "-r", "60", "-vcodec", "mpeg4", filePath};

        }
        execFFmpegBinary(complexCommand);

    }

    private void executeSlowMotionVideoCommand(int speed) {
        Utils.showLoger("executeSlowMotionVideoCommand " + speed);
        File moviesDir = Environment.getExternalStoragePublicDirectory(
                "cybexo_app"
        );

        String yourRealPath = getPath(getApplicationContext(), selectedVideoUri);
        File dest = new File(moviesDir, VIDEO_SAVING_FILE_NAME);
        Utils.showLoger("executeSlowMotionVideoCommand " + "startTrim: src: " + yourRealPath);
        Utils.showLoger("executeSlowMotionVideoCommand " + "startTrim: dest: " + dest.getAbsolutePath());

        filePath = dest.getAbsolutePath();
        String[] complexCommand1;
        if (speed == -1) {
            complexCommand1 = new String[]{"-y", "-i", yourRealPath, "-filter_complex", "[0:v]setpts=1.5*PTS[v];[0:a]atempo=0.5[a]", "-map", "[v]", "-map", "[a]", "-b:v", "2097k", "-r", "60", "-vcodec", "mpeg4", filePath};

        } else {
            complexCommand1 = new String[]{"-y", "-i", yourRealPath, "-filter_complex", "[0:v]setpts=2.0*PTS[v];[0:a]atempo=0.5[a]", "-map", "[v]", "-map", "[a]", "-b:v", "2097k", "-r", "60", "-vcodec", "mpeg4", filePath};

        }
        execFFmpegBinary(complexCommand1);

    }

    private String getPath(final Context context, final Uri uri) {

        final boolean isKitKat = Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT;

        // DocumentProvider
        if (isKitKat && DocumentsContract.isDocumentUri(context, uri)) {
            // ExternalStorageProvider
            if (isExternalStorageDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];

                if ("primary".equalsIgnoreCase(type)) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                }

                // TODO handle non-primary volumes
            }
            // DownloadsProvider
            else if (isDownloadsDocument(uri)) {

                final String id = DocumentsContract.getDocumentId(uri);
                final Uri contentUri = ContentUris.withAppendedId(
                        Uri.parse("content://downloads/public_downloads"), Long.valueOf(id));

                return getDataColumn(context, contentUri, null, null);
            }
            // MediaProvider
            else if (isMediaDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];

                Uri contentUri = null;
                if ("image".equals(type)) {
                    contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(type)) {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(type)) {
                    contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }

                final String selection = "_id=?";
                final String[] selectionArgs = new String[]{
                        split[1]
                };

                return getDataColumn(context, contentUri, selection, selectionArgs);
            }
        }
        // MediaStore (and general)
        else if ("content".equalsIgnoreCase(uri.getScheme())) {
            return getDataColumn(context, uri, null, null);
        }
        // File
        else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }

        return null;
    }

    private String getDataColumn(Context context, Uri uri, String selection,
                                 String[] selectionArgs) {

        Cursor cursor = null;
        final String column = "_data";
        final String[] projection = {
                column
        };

        try {
            cursor = context.getContentResolver().query(uri, projection, selection, selectionArgs,
                    null);
            if (cursor != null && cursor.moveToFirst()) {
                final int column_index = cursor.getColumnIndexOrThrow(column);
                return cursor.getString(column_index);
            }
        } finally {
            if (cursor != null)
                cursor.close();
        }
        return null;
    }

    /**
     * Executing ffmpeg binary
     */
    private void execFFmpegBinary(final String[] command) {
        try {
            ffmpeg.execute(command, new ExecuteBinaryResponseHandler() {
                @Override
                public void onFailure(String s) {
                    Utils.showLoger("execFFmpegBinary " + "FAILED with output : " + s);
                }

                @Override
                public void onSuccess(String s) {
                    Utils.showLoger("execFFmpegBinary " + "SUCCESS with output : " + s);
                    isSlowOrFastPLayAdded = true;
                    openVideoPreviewsActivity(filePath, isSlowOrFastPLayAdded);

                }

                @Override
                public void onProgress(String s) {

                }

                @Override
                public void onStart() {

                    Utils.showLoger("Started command : ffmpeg " + command);

                }

                @Override
                public void onFinish() {
                    Utils.showLoger("Finished command : ffmpeg " + command);

                }
            });
        } catch (FFmpegCommandAlreadyRunningException e) {
            // do nothing for now
        }
    }

    private void loadFFMpegBinary() {
        try {
            if (ffmpeg == null) {
                Utils.showLoger("ffmpeg : era nulo");
                ffmpeg = FFmpeg.getInstance(this);
            }
            ffmpeg.loadBinary(new LoadBinaryResponseHandler() {
                @Override
                public void onFailure() {
                    showUnsupportedExceptionDialog();
                }

                @Override
                public void onSuccess() {
                    Utils.showLoger("ffmpeg : correct Loaded");
                }
            });
        } catch (FFmpegNotSupportedException e) {
            showUnsupportedExceptionDialog();
        } catch (Exception e) {
            Utils.showLoger("loadFFMpegBinary " + "EXception no controlada : " + e);
        }
    }

    private void showUnsupportedExceptionDialog() {
        new AlertDialog.Builder(getApplicationContext())
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setTitle("Not Supported")
                .setMessage("Device Not Supported")
                .setCancelable(false)
                .setPositiveButton(android.R.string.ok, (dialog, which) -> dialog.dismiss())
                .create()
                .show();

    }

    public static Uri getImageContentUri(Context context, File imageFile) {
        String filePath = imageFile.getAbsolutePath();
        Cursor cursor = context.getContentResolver().query(
                MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
                new String[]{MediaStore.Video.Media._ID},
                MediaStore.Video.Media.DATA + "=? ",
                new String[]{filePath}, null);
        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndex(MediaStore.MediaColumns._ID));
            cursor.close();
            return Uri.withAppendedPath(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "" + id);
        } else {
            if (imageFile.exists()) {
                ContentValues values = new ContentValues();
                values.put(MediaStore.Video.Media.DATA, filePath);
                return context.getContentResolver().insert(
                        MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values);
            } else {
                return null;
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mPlayer != null) {
            if (mPlayer.isPlaying()) {
                mPlayer.stop();
            }
        }
    }

    private void changeBackgroundMusic(Uri stringExtra) {
        Utils.showLoger("changeBackgroundMusic");
        showProgressDialog(true);
        String mergePath = "/cybexo_app/exo_marge_" + System.currentTimeMillis() + ".mp4";
        AudioVideoMerger.Companion.with(getApplication())
                .setAudioFile(new File(String.valueOf(stringExtra)))
                .setVideoFile(new File(filePath))
                .setOutputPath(Environment.getExternalStorageDirectory().toString())
                .setOutputFileName(mergePath)
                .setCallback(this)
                .merge();


    }
}
