package com.cybexo.vidyouapp.activity.auth;

import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.utils.Utils;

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
        new Handler().postDelayed(() -> Utils.showAuthDialog(this, false), 1000);

    }
    
}