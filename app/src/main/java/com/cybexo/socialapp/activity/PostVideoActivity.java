package com.cybexo.socialapp.activity;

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
import android.text.Editable;
import android.text.TextWatcher;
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
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.adapter.TagsListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.dialog.VideoPrivacyDialog;
import com.cybexo.socialapp.handler.TagsApiHandler;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.interfaces.SingleValueListener;
import com.cybexo.socialapp.interfaces.TagsListResponseListener;
import com.cybexo.socialapp.model.common.TagListResponse;
import com.cybexo.socialapp.model.common.TagModel;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;

import org.buffer.android.thumby.ThumbyActivity;
import org.buffer.android.thumby.util.ThumbyUtils;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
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

    LinearLayout layout_video_privicy, layout_public, layout_friends,
            layout_only_me, videoPostPrivacyLayout, bottom_button_layout;
    String videoThumbpath, temTagsString = "", temDescription = "";
    Button btnSaveInDraft, btnSaveInPhone, btnPublish, btnHash;
    RadioButton radio_public, radio_friends, radio_only_me;
    Switch switch_duet_react, switch_allow_comment;
    TextView txtPageTitle, imgChangeThumb;
    public static String filePath = "";
    RadioGroup privacyRadioGroup;
    ArrayList<TagModel> dataList;
    ImageView imgThumb, imgBack;
    RecyclerView recyclerView;
    ProgressBar progressBar1;
    EditText txtDescription;
    ArrayList<String> tags;
    VideoModel videoObj;
    Uri videoThumbUri;
    int videoPrivacy = 0;

    // 0 for public
    //1 for friends
    //2 for only me


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_video);
        filePath = getIntent().getStringExtra(Constants.ARG_PARAM1);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intUi();

    }

    private void intUi() {
        Utils.showLoger(TAG);
        intView();
        setData();
        clickListener();
        loadData();
    }

    private void intView() {
        btnHash = findViewById(R.id.btnHash);
        imgBack = findViewById(R.id.imgBack);
        imgThumb = findViewById(R.id.imgThumb);
        btnPublish = findViewById(R.id.btnPublish);
        progressBar1 = findViewById(R.id.progressBar1);
        radio_public = findViewById(R.id.radio_public);
        recyclerView = findViewById(R.id.recyclerView);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        layout_public = findViewById(R.id.layout_public);
        layout_only_me = findViewById(R.id.layout_only_me);
        layout_friends = findViewById(R.id.layout_friends);
        radio_only_me = findViewById(R.id.radio_only_me);
        radio_friends = findViewById(R.id.radio_friends);
        btnSaveInPhone = findViewById(R.id.btnSaveInPhone);
        imgChangeThumb = findViewById(R.id.imgChangeThumb);
        btnSaveInDraft = findViewById(R.id.btnSaveInDraft);
        txtDescription = findViewById(R.id.txtDescription);
        privacyRadioGroup = findViewById(R.id.privacyRadioGroup);
        switch_duet_react = findViewById(R.id.switch_duet_react);
        bottom_button_layout = findViewById(R.id.bottom_button_layout);
        switch_allow_comment = findViewById(R.id.switch_allow_comment);
        layout_video_privicy = findViewById(R.id.layout_video_privicy);
        videoPostPrivacyLayout = findViewById(R.id.videoPostPrivacyLayout);
    }

    private void clickListener() {
        btnHash.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        imgThumb.setOnClickListener(this);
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

        txtDescription.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if (String.valueOf(s).equals("#")) {
                    Utils.showLoger("onTextChanged # found");
                    showTagListLayout(true);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        privacyRadioGroup.setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener) (group, checkedId) -> {
            RadioButton checkedRadioButton = (RadioButton) group.findViewById(checkedId);
            boolean isChecked = checkedRadioButton.isChecked();
            // 0 for public
            //1 for friends
            //2 for only me
            if (isChecked) {
                if (checkedRadioButton.getTag().equals("public")) {
                    videoPrivacy = 0;
                } else if (checkedRadioButton.getTag().equals("friends")) {
                    videoPrivacy = 1;
                } else {
                    videoPrivacy = 2;
                }
            }
        });

    }

    private void setData() {
        txtPageTitle.setText("Post");
        Bitmap bitmap2 = ThumbnailUtils.createVideoThumbnail(filePath, MediaStore.Images.Thumbnails.MINI_KIND);
        imgThumb.setImageBitmap(bitmap2);
        videoThumbpath = getRealPathFromURI(getImageUri(this, bitmap2));
    }

    private void loadData() {
        showProgressDialog(true);
        dataList = new ArrayList<>();
        TagsApiHandler.setTagsListResponseData(new TagsListResponseListener() {
            @Override
            public void onTagsListResponseListener(TagListResponse response) {
                showProgressDialog(false);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getData() != null) {
                        dataList = response.getData();
                        if (dataList != null) {
                            populateData(dataList);
                        }
                    }
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(PostVideoActivity.this, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(PostVideoActivity.this, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });
        TagsApiHandler.tagsListResponseData(PostVideoActivity.this, com.android.volley.Request.Method.POST, AppURL.TAGS_LIST);

    }

    private void showTagListLayout(boolean isShow) {
        if (isShow) {
            recyclerView.setVisibility(View.VISIBLE);
            videoPostPrivacyLayout.setVisibility(View.GONE);
            bottom_button_layout.setVisibility(View.GONE);
        } else {
            recyclerView.setVisibility(View.GONE);
            videoPostPrivacyLayout.setVisibility(View.VISIBLE);
            bottom_button_layout.setVisibility(View.VISIBLE);
        }
    }

    private void populateData(ArrayList<TagModel> dataList) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(PostVideoActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        TagsListAdapter adapter = new TagsListAdapter(dataList, PostVideoActivity.this, new SingleValueListener() {
            @Override
            public void onSingleValueListener(String value) {
                String temText = txtDescription.getText().toString();
                txtDescription.setText(temText + value);
                txtDescription.setSelection(txtDescription.getText().length());
                showTagListLayout(false);
            }
        });
        recyclerView.setAdapter(adapter);
    }

    public String getRealPathFromURI(Uri contentUri) {
        String[] proj = {MediaStore.Audio.Media.DATA};
        Cursor cursor = managedQuery(contentUri, proj, null, null, null);
        int column_index = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DATA);
        cursor.moveToFirst();
        return cursor.getString(column_index);
    }

    public Uri getImageUri(Context inContext, Bitmap inImage) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        inImage.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
        String path = MediaStore.Images.Media.insertImage(inContext.getContentResolver(), inImage, "Title", null);
        return Uri.parse(path);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101) {
            videoThumbUri = data.getParcelableExtra("org.buffer.android.thumby.EXTRA_URI");
            long position = data.getLongExtra("org.buffer.android.thumby.EXTRA_THUMBNAIL_POSITION", 0);
            imgThumb.setImageURI(videoThumbUri);
            Bitmap bitmap = ThumbyUtils.INSTANCE.getBitmapAtFrame(this, videoThumbUri, position,
                    200, 200);
            imgThumb.setImageBitmap(bitmap);
            videoThumbpath = getRealPathFromURI(getImageUri(this, bitmap));

        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnSaveInDraft:
                showProgressDialog(true);
                copyFileOrDirectory(filePath, Environment.getExternalStorageDirectory() + "/" + SAVE_IN_DRAFT_PATH);
                break;
            case R.id.btnSaveInPhone:
                copyFileOrDirectory(filePath, Environment.getExternalStorageDirectory() + "/" + SAVE_IN_PHONE_PATH);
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
                showVideoPrivacyDialog();
                break;
            case R.id.btnHash:
                showTagListLayout(true);
                txtDescription.setText(txtDescription.getText().toString() + " #");
                txtDescription.setSelection(txtDescription.getText().length());
                break;
            case R.id.imgThumb:
            case R.id.imgBack:
                finish();
                break;

        }
    }

    private void checkVideoPostData() {
        videoObj = new VideoModel();
        if (txtDescription.getText().toString().isEmpty()) {
            Utils.showToast(PostVideoActivity.this, "Video Description Required");
            return;
        }
        temDescription = txtDescription.getText().toString().trim();

        String[] splitDescription = temDescription.split("\\s+");
        tags = new ArrayList<>();

        temDescription = "";

        for (int i = 0; i < splitDescription.length; i++) {
            String test = splitDescription[i];
            String firstLetter = test.substring(0, 1);
            if (firstLetter.equals("#")) {
                tags.add(splitDescription[i]);
                temTagsString = temTagsString + " " + splitDescription[i];
            } else {
                temDescription = temDescription + " " + splitDescription[i];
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

    private void showVideoPrivacyDialog() {
        VideoPrivacyDialog videoPrivacyDialog = new VideoPrivacyDialog(this, new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String valueOne, String valueTwo) {
            }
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
                Utils.showToast(this, "Video Saved");
            } else {
                copyFile(src, dst);
            }
        } catch (Exception e) {
            showProgressDialog(false);
            Utils.showToast(this, "Try Again");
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
                File postVideoThumbFile = null;
                File postVideoFile = null;
                if (!filePath.isEmpty()) {
                    postVideoFile = new File(filePath);
                    Utils.showLoger("postVideoFile " + postVideoFile);
                }
                if (!videoThumbpath.isEmpty()) {
                    postVideoThumbFile = new File(String.valueOf(videoThumbpath));
                    Utils.showLoger("videoThumbpath postVideoThumbFile " + postVideoThumbFile);
                }
                OkHttpClient client = new OkHttpClient().newBuilder().build();
                MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM);
                builder.addFormDataPart("description", temDescription);
                builder.addFormDataPart("tags", String.valueOf(tags));

                builder.addFormDataPart("privacy", String.valueOf(videoPrivacy));
                if (switch_duet_react.isChecked()) {
                    builder.addFormDataPart("allow_duet_and_read", "1");
                } else {
                    builder.addFormDataPart("allow_duet_and_read", "0");
                }

                if (switch_allow_comment.isChecked()) {
                    builder.addFormDataPart("allow_comments", "1");
                } else {
                    builder.addFormDataPart("allow_comments", "0");
                }

                builder.addFormDataPart("device_id", Utils.getDiviceId(PostVideoActivity.this));
                builder.addFormDataPart("device_type", "1");
                if (postVideoFile != null) {
                    if (postVideoThumbFile != null) {
                        builder.addFormDataPart("video_thumbnail", "thumb.png", RequestBody.create(MediaType.parse("application/octet-stream"), postVideoThumbFile));
                    }
                    builder.addFormDataPart("video", "video.mp4", RequestBody.create(MediaType.parse("application/octet-stream"), postVideoFile));
                }
                RequestBody body = builder.build();
                Utils.showLoger("RequestBody " + body.toString());
                Utils.showLoger("RequestBody " + builder);
                Utils.showLoger("RequestBody " + builder.build().toString());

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
            if (sResponse != null) {
                try {
                    JSONObject jsonResponse = new JSONObject(sResponse);

                    String status = jsonResponse.getString("status");
                    String message = jsonResponse.getString("message");
                    if (status.equals("Success")) {
                        Utils.showLoger(message);
                        Utils.showToast(PostVideoActivity.this, message);
                        Intent i = new Intent(PostVideoActivity.this, HomeActivity.class);
                        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(i);
                    } else {
                        Utils.showLoger(message);
                        Utils.showToast(PostVideoActivity.this, message);
                    }
                    Utils.showLoger("status    " + status);
                } catch (JSONException e) {
                    e.printStackTrace();
                }


            } else {
                Utils.showToast(PostVideoActivity.this, "Failed to upload video ! ");
            }
        }
    }


}