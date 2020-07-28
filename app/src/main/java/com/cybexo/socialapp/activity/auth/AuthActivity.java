package com.cybexo.socialapp.activity.auth;

import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.Window;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.dialog.AuthDialog;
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
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                showAuthDialog();
            }
        }, 1000);

    }

    private void showAuthDialog() {
        Constants.IS_FROM_POST = false;
//TODO will show on Condition base ( action which required user info)
        AuthDialog authDialog = new AuthDialog(this);
        Window window = authDialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        authDialog.setCanceledOnTouchOutside(false);
        wlp.gravity = Gravity.BOTTOM;
        wlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        window.setAttributes(wlp);
        authDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        authDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        authDialog.show();
    }


}