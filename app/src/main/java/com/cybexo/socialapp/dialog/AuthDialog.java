package com.cybexo.socialapp.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.auth.LoginActivity;
import com.cybexo.socialapp.activity.auth.SignUpActivity;
import com.cybexo.socialapp.utils.Utils;


public class AuthDialog extends Dialog implements View.OnClickListener {
    public Context mActivity;
    Button btnLogin, btnSignUp;

    public AuthDialog(Context activity) {
        super(activity);
        this.mActivity = activity;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_auth);
        initUI();
    }

    private void initUI() {
        btnLogin = findViewById(R.id.btnLogin);
        btnSignUp = findViewById(R.id.btnSignUp);
        String html ="Already have an account? <span style='color:red;'>Login </span>";
        Utils.showHtmlInButton(btnLogin,html);
        initClicklisteners();
    }

    private void initClicklisteners() {
        btnLogin.setOnClickListener(this);
        btnSignUp.setOnClickListener(this);

    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnLogin:
                mActivity.startActivity(new Intent(mActivity, LoginActivity.class));
                dismiss();
                break;
            case R.id.btnSignUp:
                dismiss();
                mActivity.startActivity(new Intent(mActivity, SignUpActivity.class));
                break;
        }
    }
}
