package com.cybexo.socialapp.activity.videos;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CameraMetadata;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.core.app.ActivityCompat;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SoundSearchActivity;
import com.cybexo.socialapp.utils.Utils;

import java.util.Arrays;

public class VideoServer extends Activity {

    // Widgets
    private CameraDevice cameraDevice;
    private CaptureRequest.Builder previewBuilder;
    private CameraCaptureSession previewSession;
    private FrameLayout container;
    TextureView textureView;
    ToggleButton btnchangeCamra, btnFlash, btnButyMode;
    String camraID = "3";
    private CameraManager mCameraManager;
    TextView txtSound;


    //Variables

    private static final int MY_PERMISSIONS_REQUEST_CAMERA = 1;
    private Size previewsize;

    private static final SparseIntArray ORIENTATIONS = new SparseIntArray();

    static {
        ORIENTATIONS.append(Surface.ROTATION_0, 90);
        ORIENTATIONS.append(Surface.ROTATION_90, 0);
        ORIENTATIONS.append(Surface.ROTATION_180, 270);
        ORIENTATIONS.append(Surface.ROTATION_270, 180);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_server);
        intiUI();
    }


    private void intiUI() {

        Utils.showLoger("SoundSearchActivity..");

        textureView = findViewById(R.id.textureview);
        btnchangeCamra = findViewById(R.id.btnchangeCamra);
        btnFlash = findViewById(R.id.btnFlash);
        btnButyMode = findViewById(R.id.btnButyMode);
        txtSound = findViewById(R.id.txtSound);
        openCameraStart();
        mCameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);


        btnchangeCamra.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b) {
                    camraID = "1";
                } else {
                    camraID = "3";
                }
                if (cameraDevice != null) {
                    cameraDevice.close();
                }
                openCamera(camraID);
            }
        });

        btnFlash.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                switchFlashLight(b);
            }
        });

        btnButyMode.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b) {
                    Utils.showToast(VideoServer.this, "Beauty mode on");
                } else {
                    Utils.showToast(VideoServer.this, "Beauty mode Off");
                }
            }
        });
        txtSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(VideoServer.this, SoundSearchActivity.class));
            }
        });
    }

    private void openCameraStart() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.CAMERA}, MY_PERMISSIONS_REQUEST_CAMERA);
            } else {
                textureView.setSurfaceTextureListener(surfaceTextureListener);
            }
        } else {
            textureView.setSurfaceTextureListener(surfaceTextureListener);
        }
    }

    public void openCamera(String id) {
        CameraManager manager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);
        try {
            String camerId = manager.getCameraIdList()[3];

            if (btnchangeCamra.isChecked()){
                id="1";
            }else {
                id= manager.getCameraIdList()[3];
            }
            Utils.showLoger("openCamera  camerId " + camerId);
            Utils.showLoger("openCamera  id " + id);
            Utils.showLoger("openCamera   manager.getCameraIdList() size " + manager.getCameraIdList().length);
            CameraCharacteristics characteristics = manager.getCameraCharacteristics(id);
            StreamConfigurationMap map = characteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            previewsize = map.getOutputSizes(SurfaceTexture.class)[1];
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                // TODO: Consider calling
                return;
            }
            manager.openCamera(id, stateCallback, null);

        } catch (Exception e) {
            Utils.showLoger("HomeCamraFragment " + e.getMessage());
        }
    }

    private TextureView.SurfaceTextureListener surfaceTextureListener = new TextureView.SurfaceTextureListener() {
        @Override
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            openCamera(camraID);
        }

        @Override
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        }

        @Override
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            return false;
        }

        @Override
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }
    };
    private CameraDevice.StateCallback stateCallback = new CameraDevice.StateCallback() {
        @Override
        public void onOpened(CameraDevice camera) {
            cameraDevice = camera;
            startCamera();

        }

        @Override
        public void onDisconnected(CameraDevice camera) {
        }

        @Override
        public void onError(CameraDevice camera, int error) {
        }
    };

    @Override
    public void onPause() {
        super.onPause();
        Utils.showLoger("..............HomeCamraFragment ....onPause");
        if (cameraDevice != null) {
            cameraDevice.close();
        }
    }

    @Override
    public void onResume() {
        Utils.showLoger("..............HomeCamraFragment ....onResume");
        super.onResume();
        if (this != null && cameraDevice != null && textureView != null) {
            openCamera(camraID);
        }

    }

    @Override
    public void onStop() {
        super.onStop();
        Utils.showLoger("..............HomeCamraFragment ....onStop");

    }

    void startCamera() {
        if (cameraDevice == null || !textureView.isAvailable() || previewsize == null) {
            return;
        }
        SurfaceTexture texture = textureView.getSurfaceTexture();

        if (texture == null) {
            return;
        }
        texture.setDefaultBufferSize(previewsize.getWidth(), previewsize.getHeight());
        Surface surface = new Surface(texture);
        try {
            previewBuilder = cameraDevice.createCaptureRequest(CameraDevice.TEMPLATE_PREVIEW);
        } catch (Exception e) {
        }
        if (previewBuilder != null) {
            previewBuilder.addTarget(surface);
        }
        try {
            cameraDevice.createCaptureSession(Arrays.asList(surface), new CameraCaptureSession.StateCallback() {
                @Override
                public void onConfigured(CameraCaptureSession session) {
                    previewSession = session;
                    getChangedPreview();
                }

                @Override
                public void onConfigureFailed(CameraCaptureSession session) {
                }
            }, null);
        } catch (Exception e) {
        }
    }

    void getChangedPreview() {
        if (cameraDevice == null) {
            return;
        }
        previewBuilder.set(CaptureRequest.CONTROL_MODE, CameraMetadata.CONTROL_MODE_AUTO);
        HandlerThread thread = new HandlerThread("changed Preview");
        thread.start();
        Handler handler = new Handler(thread.getLooper());
        try {
            previewSession.setRepeatingRequest(previewBuilder.build(), null, handler);
        } catch (Exception e) {
            Utils.showLoger("Exception getChangedPreview " + e.getMessage());
        }
    }

    public void switchFlashLight(boolean status) {
        Utils.showLoger("switchFlashLight status " + status);
        Utils.showLoger("switchFlashLight camraID " + camraID);
        try {
            mCameraManager.setTorchMode("0", status);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }
}


