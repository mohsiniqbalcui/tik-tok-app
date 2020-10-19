package com.cybexo.socialapp.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.auth.LoginActivity;
import com.cybexo.socialapp.activity.auth.SignUpActivity;
import com.cybexo.socialapp.activity.auth.SocialLoginActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.utils.Utils;
import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginResult;
import com.facebook.login.widget.LoginButton;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FacebookAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.Executor;


public class AuthDialog extends Dialog implements View.OnClickListener {
    public Context mActivity;
    Button btnLogin, btnSignUp;
    ImageView imgGmail, imgTwitter, imgFacebook;
    CallbackManager mCallbackManager;
    private FirebaseAuth mAuth;

    public AuthDialog(Context activity) {
        super(activity);
        this.mActivity = activity;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_auth);
        initFirebase();
        initUI();

    }
    private void initFirebase() {
        Utils.showLoger("initFirebase ");
        mAuth = FirebaseAuth.getInstance();
    }

    private void initUI() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        btnLogin = findViewById(R.id.btnLogin);
        btnSignUp = findViewById(R.id.btnSignUp);
        imgGmail = findViewById(R.id.imgGmail);
        imgTwitter = findViewById(R.id.imgTwitter);
        imgFacebook = findViewById(R.id.imgFacebook);
        setData();

    }

    private void setData() {
        String html = "Already have an account? <span style='color:red;'>Login </span>";
        Utils.showHtmlInButton(btnLogin, html);
        initClickListener();
    }

    private void initClickListener() {
        btnLogin.setOnClickListener(this);
        btnSignUp.setOnClickListener(this);
        imgGmail.setOnClickListener(this);
        imgTwitter.setOnClickListener(this);
        imgFacebook.setOnClickListener(this);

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
            case R.id.imgGmail:
                mActivity.startActivity(new Intent(mActivity, SocialLoginActivity.class).putExtra(Constants.ARG_PARAM1,"Gmail"));
                dismiss();
                break;
            case R.id.imgTwitter:
                dismiss();
                break;
            case R.id.imgFacebook:
                mActivity.startActivity(new Intent(mActivity, SocialLoginActivity.class).putExtra(Constants.ARG_PARAM1,"Facebook"));
                break;
        }
    }

    private void loginWithFacebook() {
        Utils.showLoger("loginWithFacebook");
        mCallbackManager = CallbackManager.Factory.create();
        LoginButton loginButton = findViewById(R.id.login_button);
        loginButton.setReadPermissions("email", "public_profile");
        loginButton.registerCallback(mCallbackManager, new FacebookCallback<LoginResult>() {
            @Override
            public void onSuccess(LoginResult loginResult) {
                Utils.showLoger("facebook:onSuccess: " + loginResult);
                handleFacebookAccessToken(loginResult.getAccessToken());
            }

            @Override
            public void onCancel() {
                Utils.showLoger("facebook:onCancel");
            }

            @Override
            public void onError(FacebookException error) {
                Utils.showLoger("facebook:onError: " + error);
            }
        });

    }
    private void handleFacebookAccessToken(AccessToken token) {
        Utils.showLoger("handleFacebookAccessToken:" + token);

        AuthCredential credential = FacebookAuthProvider.getCredential(token.getToken());
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener((Executor) this, task -> {
                    if (task.isSuccessful()) {
                        Utils.showLoger("signInWithCredential:success");
                        FirebaseUser user = mAuth.getCurrentUser();
                        Utils.showLoger("user getUid "+user.getUid());
                        Utils.showLoger("user getEmail "+user.getEmail());
                        Utils.showLoger("user getProviderData "+user.getProviderData());
                        Utils.showLoger("user getPhoneNumber "+user.getPhoneNumber());
                        Utils.showLoger("user getPhotoUrl "+user.getPhotoUrl());
                        socialLoginSignUpUser(user);
//                        updateUI();
                    } else {
                        Utils.showLoger("signInWithCredential:failure : "+ task.getException());
                        Toast.makeText(mActivity, "Authentication failed.",
                                Toast.LENGTH_SHORT).show();

                    }

                    // ...
                });
    }

    private void socialLoginSignUpUser(FirebaseUser user) {

//        Utils.showLoger(TAG + "socialLoginSignUpUser");
//        showProgressDialog(true);
        try {
            UsersHandler.setUserProfile(userResponse -> {
//                showProgressDialog(false);
                if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (userResponse.getData() != null) {
                        if (userResponse.getData().getId() != null) {
                            Utils.showLoger("user id : " + userResponse.getData().getId());
                            Utils.showLoger("user token : " + userResponse.getData().getId());
                            Utils.storeValuesInSharedPreferences(mActivity, Constants.USERID,
                                    userResponse.getData().getId().toString());
                            Utils.storeValuesInSharedPreferences(mActivity, Constants.USERTOKEN,
                                    userResponse.getToken());
                            mActivity.startActivity(new Intent(mActivity, HomeActivity.class));
                            dismiss();
                        }
                    }
                } else {
                    if (userResponse.getMessage() != null) {
                        Utils.showToast(mActivity, userResponse.getMessage());
                    } else {
                        Utils.showToast(mActivity, Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            if (user.getEmail() == null) {
                object.put("phone", user.getPhoneNumber());
            } else {
                object.put("email", user.getEmail());
            }
            if (user.getEmail() != null) {
                object.put("is_email", 1);
            } else {
                object.put("is_email", 0);
            }

            object.put("username", "exoSocial_" + user.getUid());
            object.put("password", user.getUid());
            object.put("name", user.getDisplayName());
            object.put("device_id", Utils.getDiviceId(mActivity));
            object.put("device_type", 1);
            UsersHandler.UserProfile(mActivity, Request.Method.POST, AppURL.SOCIAL_LOGIN, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
