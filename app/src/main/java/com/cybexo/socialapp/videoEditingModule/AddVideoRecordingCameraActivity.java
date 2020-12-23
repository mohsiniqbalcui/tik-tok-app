package com.cybexo.socialapp.videoEditingModule;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.utils.Utils;

public class AddVideoRecordingCameraActivity extends BaseCameraActivity {
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 88888;
    public static  String key="",value="";

    public static void startActivity(Activity activity) {
        Intent intent = new Intent(activity, AddVideoRecordingCameraActivity.class);
        activity.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_portrait_camera);
        intiUi();

    }

    private void intiUi() {
        checkPermission();
        findViewById(R.id.btn_back).setOnClickListener(view -> finish());
        getDataFromIntant();


    }

    private void getDataFromIntant() {
        if (getIntent().getStringExtra("key_name")!=null){
            key = getIntent().getStringExtra("key_name");
            if (getIntent().getStringExtra("value_url")!=null){
                value = getIntent().getStringExtra("value_url");
                downloadMusicUrl();
            }
            Utils.showLoger("key AddVideoRecordingCameraActivity "+ key );
            Utils.showLoger("Value AddVideoRecordingCameraActivity "+ value );
        }




    }

    private void checkPermission() {
        // request camera permission if it has not been grunted.
        if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED ||
                checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED ||
                checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
        ) {

            requestPermissions(new String[]{Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO, Manifest.permission.WRITE_EXTERNAL_STORAGE}, CAMERA_PERMISSION_REQUEST_CODE);

            onCreateActivity();
        } else {
            onCreateActivity();
        }

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == CAMERA_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(AddVideoRecordingCameraActivity.this, "permission has been grunted.", Toast.LENGTH_SHORT).show();
                onCreateActivity();
            } else {
                Toast.makeText(AddVideoRecordingCameraActivity.this, "[WARN] permission is not grunted.", Toast.LENGTH_SHORT).show();
            }
        }
    }

}
