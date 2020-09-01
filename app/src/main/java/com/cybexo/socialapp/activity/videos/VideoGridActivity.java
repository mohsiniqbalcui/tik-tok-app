package com.cybexo.socialapp.activity.videos;

import android.app.AlertDialog;
import android.content.ContentUris;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.AudioPreviewActivity;
import com.cybexo.socialapp.activity.common.BaseActivity;
import com.cybexo.socialapp.adapter.profile.TempVideosAdapter;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;
import com.github.hiteshsondhi88.libffmpeg.ExecuteBinaryResponseHandler;
import com.github.hiteshsondhi88.libffmpeg.FFmpeg;
import com.github.hiteshsondhi88.libffmpeg.LoadBinaryResponseHandler;
import com.github.hiteshsondhi88.libffmpeg.exceptions.FFmpegCommandAlreadyRunningException;
import com.github.hiteshsondhi88.libffmpeg.exceptions.FFmpegNotSupportedException;

import java.io.File;
import java.util.ArrayList;

import static com.potyvideo.library.utils.PathUtil.isDownloadsDocument;
import static com.potyvideo.library.utils.PathUtil.isExternalStorageDocument;
import static com.potyvideo.library.utils.PathUtil.isMediaDocument;

public class VideoGridActivity extends BaseActivity implements View.OnClickListener {
    private static final String FILEPATH = "filepath";
    private String TAG = "VideoGridActivity";

    TextView txtPageTitle, tagViewCount;
    ArrayList<VideoModel> dataList;
    ImageView imgBack, imgShare;
    RecyclerView recyclerView;
    private String filePath;
    LinearLayout tagLayout;
    private int choice = 0;
    private FFmpeg ffmpeg;
    Button btnAddFvaHash;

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
        loadFFMpegBinary();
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
                extractAudioVideo();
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


    private void extractAudioVideo() {
        File moviesDir = Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_MUSIC
        );

        String filePrefix = "extract_audio";
        String fileExtn = ".mp3";
        String yourRealPath = getPath(VideoGridActivity.this, Uri.parse("http://cybexo.net/ticktok/social_media_app_tiktok/storage/app/videos/ioFNQOj8mZNRt8X3iFNymgqNOWElzpCf9KSSSd03.mp4"));
        File dest = new File(moviesDir, filePrefix + fileExtn);

        int fileNo = 0;
        while (dest.exists()) {
            fileNo++;
            dest = new File(moviesDir, filePrefix + fileNo + fileExtn);
        }
        Utils.showLoger("startTrim: src: " + yourRealPath);
        Utils.showLoger("startTrim: dest: " + dest.getAbsolutePath());

        filePath = dest.getAbsolutePath();

        String[] complexCommand = {"-y", "-i", yourRealPath, "-vn", "-ar", "44100", "-ac", "2", "-b:a", "256k", "-f", "mp3", filePath};

        execFFmpegBinary(complexCommand);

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

    private void execFFmpegBinary(final String[] command) {
        try {
            ffmpeg.execute(command, new ExecuteBinaryResponseHandler() {
                @Override
                public void onFailure(String s) {
                    Log.d(TAG, "FAILED with output : " + s);
                }

                @Override
                public void onSuccess(String s) {
                    Log.d(TAG, "SUCCESS with output : " + s);
                    if (choice == 4) {
                        Intent intent = new Intent(VideoGridActivity.this, AudioPreviewActivity.class);
                        intent.putExtra(FILEPATH, filePath);
                        startActivity(intent);
                    }
                }

                @Override
                public void onProgress(String s) {
               Utils.showLoger("Started command : ffmpeg " + command.toString());
               Utils.showLoger("progress : " + s);
                }

                @Override
                public void onStart() {
                    Log.d(TAG, "Started command : ffmpeg " + command.toString());
                    Utils.showLoger("Processing...");
                }

                @Override
                public void onFinish() {
                Utils.showLoger("Finished command : ffmpeg " + command.toString());


                }
            });
        } catch (FFmpegCommandAlreadyRunningException e) {
            // do nothing for now
        }
    }

    /**
     * Get the value of the data column for this Uri.
     */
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
            Utils.showLoger("EXception no controlada : " + e);

        }
    }

    private void showUnsupportedExceptionDialog() {
        new AlertDialog.Builder(VideoGridActivity.this)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setTitle("Not Supported")
                .setMessage("Device Not Supported")
                .setCancelable(false)
                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        VideoGridActivity.this.finish();
                    }
                })
                .create()
                .show();

    }
}