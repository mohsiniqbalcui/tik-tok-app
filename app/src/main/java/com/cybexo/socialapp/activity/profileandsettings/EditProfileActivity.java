package com.cybexo.socialapp.activity.profileandsettings;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.anilokcun.uwmediapicker.UwMediaPicker;
import com.bumptech.glide.Glide;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.activity.auth.ForgetPasswordActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.dialog.EditProfileDialog;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.firebase.auth.FirebaseAuth;

import java.io.File;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;


public class EditProfileActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " EditProfileActivity ";

    String imageFilePath = "", videoFilePath = "";
    CircleImageView userProfileImage,userProfileVideoThumb;
    RelativeLayout editProfileLayout;
    Uri userProfilefileUri;
    boolean isDataChange;
    Button btnUpdate;
    ImageView imgBack;
    User user;

    TextView txtdDisplayName, txtEmail, txtBio,
            txtWebsite, txtInstagramLink, txtFacebookLink,
            txtChangePassword, txtLabelFacebook, txtLabelName,
            txtLabelEmail, txtLabelBio, txtLabelWeb, txtLabelInstagram,
            txtPageTitle, txtChangeProfileVideo,
            txtChangeProfileImage,txtUserName;
    ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            user = (User) extras.getSerializable(Constants.ARG_PARAM1);
        }
        intiUI();
    }

    private void intiUI() {
        Utils.showLoger(TAG + " user name : " + user.getUsername());
        intiView();
        clickListener();
        setUserData(user);
    }


    private void intiView() {
        txtBio = findViewById(R.id.txtBio);
        imgBack = findViewById(R.id.imgBack);
        txtEmail = findViewById(R.id.txtEmail);
        btnUpdate = findViewById(R.id.btnUpdate);
        txtWebsite = findViewById(R.id.txtWebsite);
        txtUserName = findViewById(R.id.txtUserName);
        txtLabelName = findViewById(R.id.txtLabelName);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        txtLabelEmail = findViewById(R.id.txtLabelEmail);
        txtdDisplayName = findViewById(R.id.displayName);
        txtFacebookLink = findViewById(R.id.txtFacebookLink);
        userProfileImage = findViewById(R.id.userProfileImage);
        txtInstagramLink = findViewById(R.id.txtInstagramLink);
        txtLabelFacebook = findViewById(R.id.txtLabelFacebook);
        txtChangePassword = findViewById(R.id.txtChangePassword);
        userProfileVideoThumb = findViewById(R.id.userProfileVideoThumb);
        txtChangeProfileVideo = findViewById(R.id.txtChangeProfileVideo);
        txtChangeProfileImage = findViewById(R.id.txtChangeProfileImage);
//        main_activity_gif_vie = findViewById(R.id.main_activity_gif_vie);
        txtLabelInstagram = findViewById(R.id.txtLabelInstagram);
        editProfileLayout = findViewById(R.id.editProfileLayout);
        txtLabelBio = findViewById(R.id.txtLabelBio);
        txtLabelWeb = findViewById(R.id.txtLabelWeb);
        txtPageTitle.setText(R.string.Edit_Profile);

    }

    private void clickListener() {
        txtBio.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        txtEmail.setOnClickListener(this);
        btnUpdate.setOnClickListener(this);
//        main_activity_gif_vie.setOnClickListener(this);
        txtLabelBio.setOnClickListener(this);
        txtWebsite.setOnClickListener(this);
        txtLabelWeb.setOnClickListener(this);
        txtLabelName.setOnClickListener(this);
        txtLabelEmail.setOnClickListener(this);
        txtdDisplayName.setOnClickListener(this);
        txtFacebookLink.setOnClickListener(this);
        txtInstagramLink.setOnClickListener(this);
        userProfileImage.setOnClickListener(this);
        txtLabelFacebook.setOnClickListener(this);
        txtLabelInstagram.setOnClickListener(this);
        txtChangePassword.setOnClickListener(this);
        txtChangeProfileVideo.setOnClickListener(this);
        txtChangeProfileImage.setOnClickListener(this);
    }

    private void setUserData(User user) {
//        if (user.getCover_video() != null)
////            playProfileVideo(user.getCover_video());

        if (user.getName() != null)
            txtdDisplayName.setText(user.getName());

        if (user.getEmail() != null)
            txtEmail.setText(user.getEmail());

        if (user.getDescription() != null)
            txtBio.setText(user.getDescription());

        if (user.getWebsite() != null)
            txtWebsite.setText(user.getWebsite());

        if (user.getInstagram() != null)
            txtInstagramLink.setText(user.getInstagram());


        if (user.getFacebook() != null)
            txtFacebookLink.setText(user.getFacebook());


        if (user.getUsername() != null)
            txtUserName.setText(user.getUsername());


            Utils.showLoger("userProfilefileUri : "+AppURL.STORAGE_BASEURL + user.getProfile_image());
            Glide
                    .with(this)
                    .load(AppURL.STORAGE_BASEURL + user.getProfile_image())
                    .centerCrop()
                    .placeholder(R.drawable.ic_user_profile_orange)
                    .into(userProfileImage);


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.txtChangeProfileVideo:
//            case R.id.main_activity_gif_vie:
//                isDataChange = true;
//                selectVideo();
//                break;
            case R.id.txtChangeProfileImage:
            case R.id.userProfileImage:
                isDataChange = true;
                selectImage();
                break;
            case R.id.txtBio:
            case R.id.txtLabelBio:
                isDataChange = true;
                showUpdateprofileDialog("bio", txtBio.getText().toString().trim(), "Enter your bio", "BIO");
                break;
            case R.id.displayName:
            case R.id.txtLabelName:
                isDataChange = true;
                showUpdateprofileDialog("name", txtdDisplayName.getText().toString().trim(), "Enter your name", "NAME");
                break;
            case R.id.txtEmail:
            case R.id.txtLabelEmail:
                isDataChange = true;
                showUpdateprofileDialog("email", txtEmail.getText().toString().trim(), "Enter your email", "Email");
                break;
            case R.id.txtFacebookLink:
            case R.id.txtLabelFacebook:
                isDataChange = true;
                showUpdateprofileDialog("facebook", txtFacebookLink.getText().toString().trim(), "Enter your facebook link", "Facebook Link");
                break;
            case R.id.txtInstagramLink:
            case R.id.txtLabelInstagram:
                isDataChange = true;
                showUpdateprofileDialog("Instagram", txtInstagramLink.getText().toString().trim(), "Enter your Instagram link", "Instagram Link");
                break;
            case R.id.txtChangePassword:
                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(this, ForgetPasswordActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, "Reset Password");
                startActivity(intent);
                break;
            case R.id.txtWebsite:
            case R.id.txtLabelWeb:
                isDataChange = true;
                showUpdateprofileDialog("web", txtWebsite.getText().toString().trim(), "Enter your web site link ", "WEB SITE");
                break;
            case R.id.imgBack:
                finish();
                break;
            case R.id.btnUpdate:
                if (isDataChange) {
                    Utils.enableDisableView(editProfileLayout, false);
                    new ImageUploadTask().execute();
                } else {
                    Utils.showToast(EditProfileActivity.this, "No data change ");
                }
                break;
        }
    }

    private void test() {
        EditProfileDialog editProfileDialog = new EditProfileDialog(this, "", "", "", "", new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String valueOne, String valueTwo) {

            }


        });


    }

    private void showUpdateprofileDialog(final String key, final String value, String title, String label) {


        EditProfileDialog editProfileDialog = new EditProfileDialog(this, key, value, title, label, new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String key, String value) {
                Utils.showLoger("key  : " + key);
                Utils.showLoger("value : " + value);

                switch (key) {
                    case "name":
                        txtdDisplayName.setText(value);
                        break;
                    case "email":
                        txtEmail.setText(value);
                        break;
                    case "bio":
                        txtBio.setText(value);
                        break;
                    case "facebook":
                        txtFacebookLink.setText(value);
                        break;
                    case "Instagram":
                        txtInstagramLink.setText(value);
                        break;
                    case "web":
                        txtWebsite.setText(value);
                        break;
                    case "password":
                        txtChangePassword.setText(value);
                        break;
                }
            }
        });

        Window window = editProfileDialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        editProfileDialog.setCanceledOnTouchOutside(false);
        wlp.gravity = Gravity.CENTER_VERTICAL;
        wlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        window.setAttributes(wlp);
        editProfileDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        editProfileDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        editProfileDialog.show();
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        // TODO set video in video view after uploading ( required url to play video )
        super.onActivityResult(requestCode, resultCode, data);
        if (data != null && resultCode == Activity.RESULT_OK && requestCode == 100) {
            String[] selectedVideosPathsList = data.getStringArrayExtra(UwMediaPicker.UwMediaPickerVideosArrayKey);
            if (selectedVideosPathsList != null && selectedVideosPathsList.length > 0) {

                Utils.showLoger("selectedVideosPathsList " + selectedVideosPathsList[0]);
                videoFilePath = selectedVideosPathsList[0];
                Utils.showLoger("videoFilePath " + videoFilePath);

            } else {
                Utils.showLoger("selectedVideosPathsList null ");
            }
        } else if (resultCode == Activity.RESULT_OK && requestCode != 100) {

            userProfilefileUri = data.getData();
            imageFilePath = ImagePicker.Companion.getFilePath(data);
            userProfileImage.setImageURI(userProfilefileUri);

            Utils.showLoger("imageFilePath : " + imageFilePath);
        } else if (resultCode == ImagePicker.RESULT_ERROR) {
            Toast.makeText(this, ImagePicker.Companion.getError(data), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Task Cancelled", Toast.LENGTH_SHORT).show();
        }


    }

    private void selectImage() {
        ImagePicker.Companion.with(EditProfileActivity.this)
                .crop()
                .compress(1024)
                .maxResultSize(1080, 1080)
                .start();
    }

    private void selectVideo() {
        UwMediaPicker.Companion.with(EditProfileActivity.this)
                .setRequestCode(100)
                .setGalleryMode(UwMediaPicker.GalleryMode.VideoGallery)
                .setGridColumnCount(2)
                .setMaxSelectableMediaCount(1)
                .setLightStatusBar(true)
                .enableImageCompression(true)
                .setCompressionMaxWidth(1280F)
                .setCompressionMaxHeight(720F)
                .setCompressionQuality(85)
                .open();

    }


    public class ImageUploadTask extends AsyncTask<String, Void, String> {
        String sResponse = null;
        String review = "";
        String userId, token;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog(true);

        }

        @Override
        protected String doInBackground(String... params) {
//            showProgressDialog(true);

            try {
                Utils.showLoger("doInBackground   videoFilePath  " + videoFilePath);
                File userIageFile = null;
                File userVideoFile = null;
                if (!imageFilePath.isEmpty()) {
                    userIageFile = new File(imageFilePath);
                }

                if (!videoFilePath.isEmpty()) {
                    userVideoFile = new File(videoFilePath);
                }

                OkHttpClient client = new OkHttpClient().newBuilder().build();
                MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM);
                builder.addFormDataPart("user_id", "19");
                builder.addFormDataPart("email", txtEmail.getText().toString());
                builder.addFormDataPart("description", txtBio.getText().toString());
                builder.addFormDataPart("name", txtdDisplayName.getText().toString());
                builder.addFormDataPart("website", txtWebsite.getText().toString());
                builder.addFormDataPart("facebook", txtFacebookLink.getText().toString());
                builder.addFormDataPart("instagram", txtInstagramLink.getText().toString());
                builder.addFormDataPart("device_id", Utils.getDiviceId(EditProfileActivity.this));
                builder.addFormDataPart("device_type", "1");
                if (userIageFile != null) {
                    builder.addFormDataPart("profile_image", "product.png", RequestBody.create(MediaType.parse("application/octet-stream"), userIageFile));
                }
                if (userVideoFile != null) {
                    builder.addFormDataPart("cover_video", "video.mp4", RequestBody.create(MediaType.parse("application/octet-stream"), userVideoFile));
                }
                RequestBody body = builder.build();
                Utils.showLoger("RequestBody " + body.toString());

                Request request = new Request.Builder().url(AppURL.UPDATE_USER).method("POST", body).addHeader("Authorization", "Bearer " + Utils.retrieveValuesFromSharedPreferences(EditProfileActivity.this, Constants.USERTOKEN)).build();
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
            showProgressDialog(false);
            Utils.enableDisableView(editProfileLayout, true);
            Utils.showToast(EditProfileActivity.this, "Updated successfully ");
            finish();

//            if (sResponse != null) {
//                Constants.IS_UPDATE = true;
//                finish();
//            }
        }
    }


}