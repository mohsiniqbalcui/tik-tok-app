package com.cybexo.socialapp.activity.auth;

import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.model.common.AudioModel;
import com.cybexo.socialapp.utils.Utils;

public class AuthActivity extends AppCompatActivity {
    private String TAG = " AuthActivity ";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);
        initUI();
    }

    private void initUI() {
        Utils.showLoger(TAG);
        // Todo remove delay when functionality implemented

        new Handler().postDelayed(() -> Utils.showAuthDialog(this, false), 1000);

    }
    
}