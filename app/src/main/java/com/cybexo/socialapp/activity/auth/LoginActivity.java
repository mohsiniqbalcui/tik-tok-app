package com.cybexo.socialapp.activity.auth;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;


import org.json.JSONException;
import org.json.JSONObject;

import frlgrd.animatededittext.AnimatedEditText;

public class LoginActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " LoginActivity ";
    TextView forgetPassword;
    AnimatedEditText edEmail, edPassword;
    ImageView imgLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI();
    }

    private void intiUI() {
        Utils.showLoger(TAG);
        initView();
        txtForgetPasswordProperty();
        initclickListeners();
    }


    private void initView() {
        imgLogin = findViewById(R.id.imgLogin);
        edEmail = findViewById(R.id.edEmail);
        edPassword = findViewById(R.id.edPassword);
        forgetPassword = findViewById(R.id.forgetPassword);
        edEmail.getEditText().setText("+923354903910");
        edPassword.getEditText().setText("1234567");
    }

    private void initclickListeners() {
        forgetPassword.setOnClickListener(this);
        imgLogin.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.forgetPassword:
                Intent intent = new Intent(this, ForgetPasswordActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, "Forget Password");
                startActivity(intent);
                break;
            case R.id.imgLogin:
                checkData();
                break;
        }
    }

    private void checkData() {
        Utils.showLoger("checkData");
        if (edEmail.getEditText().getText().toString().isEmpty()) {
            edEmail.getEditText().setError("Required");
            return;
        }
        if (edPassword.getEditText().getText().toString().isEmpty()) {
            edPassword.getEditText().setError("Required");
            return;
        }
        if (Utils.isValidEmail(edEmail.getEditText())) {
            loginUser(edEmail.getEditText().getText().toString().trim(), edPassword.getEditText().getText().toString().trim(), 1);
        } else if (PhoneNumberUtils.isGlobalPhoneNumber(edEmail.getEditText().getText().toString().trim())) {
            loginUser(edEmail.getEditText().getText().toString().trim(), edPassword.getEditText().getText().toString().trim(), 2);
        } else {
            edEmail.getEditText().setError("Not valid formate");
        }
    }

    private void loginUser(String email_or_number, String pass, int i) {
        showProgressDialog(true);
        imgLogin.setEnabled(false);
        Utils.hideKeyboardFrom(LoginActivity.this);
        try {
            UsersHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse userResponse) {
                    showProgressDialog(false);
                    imgLogin.setEnabled(true);

                    if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        if (userResponse.getData() != null) {
                            Utils.showLoger("user id : " + userResponse.getData().getId());
                            Utils.showLoger("user token : " + userResponse.getData().getId());
                            Utils.storeValuesInSharedPreferences(LoginActivity.this, Constants.USERID,
                                    userResponse.getData().getId().toString());
                            Utils.storeValuesInSharedPreferences(LoginActivity.this, Constants.USERTOKEN,
                                    userResponse.getToken());
                            if (Constants.IS_FROM_POST){
                                finish();
                            }else {
                                startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                                finish();
                            }

                        }
                    } else {
                        if (userResponse.getMessage() != null) {
                            Utils.showToast(LoginActivity.this, "Error " + userResponse.getMessage());
                        } else {
                            Utils.showToast(LoginActivity.this, "Error " + Constants.Connection_Error);
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("email", email_or_number);//TODO change email with number chang in api
            object.put("password", pass);
            object.put("device_id", Utils.getDiviceId(this));
            object.put("device_type", 1);
            UsersHandler.UserProfile(LoginActivity.this, Request.Method.POST, AppURL.CHECK_LOGIN, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void txtForgetPasswordProperty() {
        String html = "forget password? <span style='color:#0088FF;'>get help signing in </span>";
        Utils.showHtmlInTextVIew(forgetPassword, html);
    }

}