package com.cybexo.vidyouapp.activity;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.abedelazizshe.lightcompressorlibrary.CompressionListener;
import com.abedelazizshe.lightcompressorlibrary.VideoCompressor;
import com.abedelazizshe.lightcompressorlibrary.VideoQuality;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.home.HomeActivity;
import com.cybexo.vidyouapp.activity.videos.SelectTagsForVideoActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.dialog.VideoPrivacyDialog;
import com.cybexo.vidyouapp.model.common.VideoModel;
import com.cybexo.vidyouapp.model.tags.Tags;
import com.cybexo.vidyouapp.utils.Utils;
import com.github.angads25.toggle.interfaces.OnToggledListener;
import com.github.angads25.toggle.model.ToggleableView;
import com.github.angads25.toggle.widget.LabeledSwitch;
import com.iceteck.silicompressorr.SiliCompressor;

import org.buffer.android.thumby.ThumbyActivity;
import org.buffer.android.thumby.util.ThumbyUtils;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;


public class PostVideoActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " PostVideoActivity ";
    private String SAVE_IN_PHONE_PATH = "Exo_Social_Save_Video";
    private String SAVE_IN_DRAFT_PATH = ".Exo_Social_Draft_Video";
    private String SAVE_IN_DRAFT_PATH_compress = ".compress";
    public static String filePath = "";
    public static String imagefilePath = "";
    LinearLayout layout_video_privicy, layout_public,
            layout_friends, layout_only_me;
    ImageView imgThumb, imgBack, imgAddTags;
    TextView txtPageTitle, imgChangeThumb, txtTags;
    EditText txtDescription;
    Button btnSaveInDraft, btnSaveInPhone, btnPublish, btnHash;
    Switch switch_duet_react, switch_allow_comment;
    RadioButton radio_public, radio_friends, radio_only_me;
    ArrayList<Tags> selectTagsDataList;
    ProgressBar progressBar1;
    VideoModel videoObj;
    String temTagsString = "";
    String temDescription = "";
    private boolean isSavedToPhone;
    File finalFile =null;
    LabeledSwitch switchComent;
    // 0 for public
    //1 for friends
    //2 for only me
    boolean commentAllow= true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_video);
        filePath = getIntent().getStringExtra(Constants.ARG_PARAM1);
        intUi();

    }

    private void intUi() {
        Utils.showLoger(TAG);
        intView();
        setData();
        clickListener();
    }

    private void intView() {
        selectTagsDataList = new ArrayList<>();
        txtTags = findViewById(R.id.txtTags);
        btnHash = findViewById(R.id.btnHash);
        imgBack = findViewById(R.id.imgBack);
        imgThumb = findViewById(R.id.imgThumb);
        imgAddTags = findViewById(R.id.imgAddTags);
        switchComent = findViewById(R.id.switchComent);
        btnPublish = findViewById(R.id.btnPublish);
        progressBar1 = findViewById(R.id.progressBar1);
        radio_friends = findViewById(R.id.radio_friends);
        radio_public = findViewById(R.id.radio_public);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        layout_public = findViewById(R.id.layout_public);
        layout_only_me = findViewById(R.id.layout_only_me);
        layout_friends = findViewById(R.id.layout_friends);
        radio_only_me = findViewById(R.id.radio_only_me);
        btnSaveInPhone = findViewById(R.id.btnSaveInPhone);
        imgChangeThumb = findViewById(R.id.imgChangeThumb);
        btnSaveInDraft = findViewById(R.id.btnSaveInDraft);
        txtDescription = findViewById(R.id.txtDescription);
        switch_duet_react = findViewById(R.id.switch_duet_react);
        switch_allow_comment = findViewById(R.id.switch_allow_comment);
        layout_video_privicy = findViewById(R.id.layout_video_privicy);
    }

    private void clickListener() {
        btnHash.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        imgThumb.setOnClickListener(this);
        imgAddTags.setOnClickListener(this);
        btnPublish.setOnClickListener(this);
        layout_friends.setOnClickListener(this);
        layout_only_me.setOnClickListener(this);
        layout_public.setOnClickListener(this);
        imgChangeThumb.setOnClickListener(this);
        btnSaveInPhone.setOnClickListener(this);
        btnSaveInDraft.setOnClickListener(this);
        switch_allow_comment.setOnClickListener(this);
        layout_video_privicy.setOnClickListener(this);
        switch_duet_react.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Utils.showLoger("switch_duet_react on");
            } else {
                Utils.showLoger("switch_duet_react off");
            }
        });
        switch_allow_comment.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Utils.showLoger("switch_allow_comment on");
            } else {
                Utils.showLoger("switch_allow_comment off");
            }
        });

        switchComent.setOnToggledListener(new OnToggledListener() {
            @Override
            public void onSwitched(ToggleableView toggleableView, boolean isOn) {
                commentAllow=isOn;
            }
        });
    }


    private void setData() {
        txtPageTitle.setText("Post Video");
        Bitmap bitmap2 = ThumbnailUtils.createVideoThumbnail(filePath, MediaStore.Images.Thumbnails.MINI_KIND);
        imgThumb.setImageBitmap(bitmap2);
        imagefilePath = String.valueOf(getImageUri(this,bitmap2));

        // CALL THIS METHOD TO GET THE URI FROM THE BITMAP
        Uri tempUri = getImageUri(getApplicationContext(), bitmap2);

        // CALL THIS METHOD TO GET THE ACTUAL PATH
         finalFile = new File(getRealPathFromURI(tempUri));
        Utils.showLoger("finalFile "+finalFile);
    }

    private void compressVIdeo() {
        showProgressDialog(true);
      final   String VIDEO_SAVING_FILE_NAME =  "exo_video_titu" + System.currentTimeMillis() + ".mp4";
        File moviesDir = Environment.getExternalStoragePublicDirectory(
                "cybexo_app"
        );

        File dest = new File(moviesDir, VIDEO_SAVING_FILE_NAME);
        VideoCompressor.start(filePath, moviesDir+VIDEO_SAVING_FILE_NAME, new CompressionListener() {
            @Override
            public void onStart() {

                // Compression start
                Utils.showLoger("onStart ");
            }

            @Override
            public void onSuccess() {
                // On Compression success
                Utils.showLoger("onSuccess ");
                filePath=moviesDir+VIDEO_SAVING_FILE_NAME;
                checkVideoPostData();
            }

            @Override
            public void onFailure(String failureMessage) {
                // On Failure
                Utils.showLoger("onFailure "+failureMessage);
                showProgressDialog(false);
            }

            @Override
            public void onProgress(float v) {
                // Update UI with progress value
                runOnUiThread(new Runnable() {
                    public void run() {

//                        progress.setText(progressPercent + "%");
//                        progressBar.setProgress((int) progressPercent);
                    }
                });
            }

            @Override
            public void onCancelled() {
                // On Cancelled
            }
        }, VideoQuality.MEDIUM, true, true);

    }


    public String getRealPathFromURI(Uri uri) {
        Cursor cursor = getContentResolver().query(uri, null, null, null, null);
        cursor.moveToFirst();
        int idx = cursor.getColumnIndex(MediaStore.Images.ImageColumns.DATA);
        return cursor.getString(idx);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data != null) {
            if (requestCode == 101) {
                if (data.getParcelableExtra("org.buffer.android.thumby.EXTRA_URI") != null) {
                    Uri uri = data.getParcelableExtra("org.buffer.android.thumby.EXTRA_URI");
                    long position = data.getLongExtra("org.buffer.android.thumby.EXTRA_THUMBNAIL_POSITION", 0);
                    Utils.showLoger("uri " + uri);
                    imgThumb.setImageURI(uri);
                    Bitmap bitmap = ThumbyUtils.INSTANCE.getBitmapAtFrame(this, uri, position,
                            200, 200);
                    imgThumb.setImageBitmap(bitmap);
                    imagefilePath = String.valueOf(getImageUri(this,bitmap));

                    Utils.showLoger("imagefilePath imagefilePath "+imagefilePath);

                }

            } else if (requestCode == 505) {
                if (data.getSerializableExtra(Constants.ARG_PARAM1) != null) {
                    selectTagsDataList = (ArrayList<Tags>) data.getSerializableExtra(Constants.ARG_PARAM1);
                    String tags = "";
                    for (int i = 0; i < selectTagsDataList.size(); i++) {
                        tags = tags + "#" + selectTagsDataList.get(i).getName() + "   ";
                    }
                    txtTags.setText(tags);
                }
            }
        }

    }

    public Uri getImageUri(Context inContext, Bitmap inImage) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        inImage.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
        String path = MediaStore.Images.Media.insertImage(inContext.getContentResolver(), inImage, "Title", null);
        return Uri.parse(path);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnSaveInDraft:
                showProgressDialog(true);
                if (!isSavedToPhone)
                    copyFileOrDirectory(filePath, Environment.getExternalStorageDirectory() + "/" + SAVE_IN_DRAFT_PATH);


                break;
            case R.id.btnSaveInPhone:
                if (Utils.isUserLogin(this)) {
                    checkVideoPostData();
//                    compressVIdeo();

                } else {
                    Utils.showAuthDialog(this, true);
                }
//                copyFileOrDirectory(filePath, Environment.getExternalStorageDirectory() + "/" + SAVE_IN_PHONE_PATH);
                break;
            case R.id.imgChangeThumb:
                startActivityForResult(ThumbyActivity.Companion.getStartIntent(PostVideoActivity.this, Uri.fromFile(new File(filePath)), 0), 101);
                break;
            case R.id.layout_public:
                radio_public.setChecked(true);
                break;
            case R.id.layout_friends:
                radio_friends.setChecked(true);
                break;
            case R.id.layout_only_me:
                radio_only_me.setChecked(true);
                break;
            case R.id.btnPublish:
                if (Utils.isUserLogin(this)) {
                    checkVideoPostData();
                } else {
                    Utils.showAuthDialog(this, true);
                }
                break;
            case R.id.layout_video_privicy:
                showVideoPrivicyDialog();
                break;
            case R.id.btnHash:
                txtDescription.setText(txtDescription.getText().toString() + " #");
                txtDescription.setSelection(txtDescription.getText().length());
                break;
            case R.id.imgThumb:
            case R.id.imgBack:
                finish();
                break;
            case R.id.imgAddTags:
                Intent intentMusicActivity = new Intent(PostVideoActivity.this, SelectTagsForVideoActivity.class);
                startActivityForResult(intentMusicActivity, 505);
                break;

        }
    }


    private void checkVideoPostData() {
        Utils.showLoger("checkVideoPostData");
        btnSaveInPhone.setEnabled(false);
        btnSaveInDraft.setEnabled(false);
        videoObj = new VideoModel();

        if (txtDescription.getText().toString().isEmpty()) {
            btnSaveInPhone.setEnabled(true);
            btnSaveInDraft.setEnabled(true);
            Utils.showToast(PostVideoActivity.this, "Video Description Required");
            return;
        }
        temDescription = txtDescription.getText().toString().trim();

        String[] splitDescription = temDescription.split("\\s+");
        ArrayList<String> tags = new ArrayList<>();

        temDescription = "";

        for (int i = 0; i < splitDescription.length; i++) {
            String test = splitDescription[i];
            String firstLetter = test.substring(0, 1);
            if (firstLetter.equals("#")) {
                tags.add(splitDescription[i]);
                temTagsString = temTagsString + " " + splitDescription[i];
            } else {
                temDescription = temDescription + " " + tags.add(splitDescription[i]);
            }
        }

        videoObj.setDescription(temDescription);
        if (switch_allow_comment.isChecked()) {
            videoObj.setAllow_comments(1);
        } else {
            videoObj.setAllow_comments(0);
        }
        if (switch_duet_react.isChecked()) {
            videoObj.setAllow_duet_and_read(1);
        } else {
            videoObj.setAllow_duet_and_read(0);
        }

        // 0 for public
        //1 for friends
        //2 for only me

        if (radio_public.isChecked()) {
            videoObj.setPrivacy(0);
        } else if (radio_friends.isChecked()) {
            videoObj.setPrivacy(1);
        } else if (radio_only_me.isChecked()) {
            videoObj.setPrivacy(2);
        }

        new ImageUploadTask().execute();
    }

    private void showVideoPrivicyDialog() {
        VideoPrivacyDialog videoPrivacyDialog = new VideoPrivacyDialog(this, (valueOne, valueTwo) -> {
        });
        Window window = videoPrivacyDialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        videoPrivacyDialog.setCanceledOnTouchOutside(false);
        wlp.gravity = Gravity.CENTER_VERTICAL;
        wlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        window.setAttributes(wlp);
        videoPrivacyDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        videoPrivacyDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        videoPrivacyDialog.show();
    }

    public void copyFileOrDirectory(String srcDir, String dstDir) {
        Utils.showLoger("copyFileOrDirectory srcDir " + srcDir);
        Utils.showLoger("copyFileOrDirectory dstDir " + dstDir);
        isSavedToPhone = true;
        try {
            File src = new File(srcDir);
            File dst = new File(dstDir, src.getName());

            if (src.isDirectory()) {

                String files[] = src.list();
                int filesLength = files.length;
                for (int i = 0; i < filesLength; i++) {
                    String src1 = (new File(src, files[i]).getPath());
                    String dst1 = dst.getPath();
                    copyFileOrDirectory(src1, dst1);
                }
                showProgressDialog(false);
                Utils.showToast(this, "Video Saved at ");
            } else {
                copyFile(src, dst);
            }
            Utils.showToast(this, "Video Saved");
        } catch (Exception e) {
            showProgressDialog(false);
            e.printStackTrace();
        }
    }

    public void copyFile(File sourceFile, File destFile) throws IOException {
        Utils.showLoger("copyFileOrDirectory sourceFile " + sourceFile);
        Utils.showLoger("copyFileOrDirectory destFile " + destFile);
        if (!destFile.getParentFile().exists())
            destFile.getParentFile().mkdirs();

        if (!destFile.exists()) {
            destFile.createNewFile();
        }

        FileChannel source = null;
        FileChannel destination = null;

        try {
            source = new FileInputStream(sourceFile).getChannel();
            destination = new FileOutputStream(destFile).getChannel();
            destination.transferFrom(source, 0, source.size());
        } finally {
            if (source != null) {
                showProgressDialog(false);
                Utils.showToast(this, "Video Saved");
                source.close();
            }
            if (destination != null) {
                showProgressDialog(false);
                Utils.showToast(this, "Try Again");
                destination.close();
            }
        }
    }


    class ImageUploadTask extends AsyncTask<String, Void, String> {
        String sResponse = null;
        String review = "";
        String userId, token;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressBar1.setVisibility(View.VISIBLE);
            Utils.showLoger("onPreExecute ...... ");

        }

        @Override
        protected String doInBackground(String... params) {
            try {
                Utils.showLoger("doInBackground   videoFilePath  " + filePath);
                Utils.showLoger("doInBackground   imageFilePath  " + imagefilePath);
                File userIageFile = null;
                File postVideoFile = null;
                if (!filePath.isEmpty()) {
                    postVideoFile = new File(filePath);
                }

                if (!imagefilePath.isEmpty()) {
                    userIageFile = new File(imagefilePath);
                }
                OkHttpClient client = new OkHttpClient().newBuilder().build();
                MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM);
                builder.addFormDataPart("description", txtDescription.getText().toString());
//                builder.addFormDataPart("tags", String.valueOf(selectTagsDataList));
                for (int i = 0; i < selectTagsDataList.size(); i++) {
                    builder.addFormDataPart("tags[]", selectTagsDataList.get(i).getName());
                }
                builder.addFormDataPart("privacy", "0");
                builder.addFormDataPart("allow_comments", "1");
                builder.addFormDataPart("allow_duet_and_read", "1");
                builder.addFormDataPart("device_id", Utils.getDiviceId(PostVideoActivity.this));
                builder.addFormDataPart("device_type", "1");
                if (userIageFile != null) {
                    builder.addFormDataPart("video_thumbnail", "product.png", RequestBody.create(MediaType.parse("application/octet-stream"), finalFile));
                }else {
                    Utils.showLoger("video_thumbnail not send in data ");
                }
                if (postVideoFile != null) {
                    builder.addFormDataPart("video", "video.mp4", RequestBody.create(MediaType.parse("application/octet-stream"), postVideoFile));
                }
                RequestBody body = builder.build();
                Utils.showLoger("RequestBody ............... " + body.toString());

                Request request = new Request.Builder().url(AppURL.UPLOAD_VIDEO).method("POST", body).addHeader("Authorization", "Bearer " + Utils.retrieveValuesFromSharedPreferences(PostVideoActivity.this, Constants.USERTOKEN)).build();
                okhttp3.Response response = client.newCall(request).execute();
                Utils.showLoger("response " + response.body());


                if (response.body() != null) {
                    sResponse = response.body().string();
                    Utils.showLoger("sResponse " + sResponse);

                }
            } catch (Exception e) {
                Utils.showLoger("Exception " + e.getMessage());
            }
            return sResponse;
        }

        @Override
        protected void onPostExecute(String sResponse) {
            Utils.showLoger("onPostExecute ...... " + sResponse);
            progressBar1.setVisibility(View.GONE);

            Intent i = new Intent(PostVideoActivity.this, HomeActivity.class);
// set the new task and clear flags
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        }
    }


}