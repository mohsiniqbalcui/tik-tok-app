package com.cybexo.socialapp.videoEditingModule;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.cybexo.socialapp.R;

public class AddVideoRecordingCameraActivity extends BaseCameraActivity {
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 88888;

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
        findViewById(R.id.btn_back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void checkPermission() {
        // request camera permission if it has not been grunted.
        if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED ||
                checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED ||
                checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
        ) {

            requestPermissions(new String[]{Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO, Manifest.permission.WRITE_EXTERNAL_STORAGE}, CAMERA_PERMISSION_REQUEST_CODE);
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
