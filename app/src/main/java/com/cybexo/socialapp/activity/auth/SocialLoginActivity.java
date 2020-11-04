package com.cybexo.socialapp.activity.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.utils.Utils;
import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.login.LoginResult;
import com.facebook.login.widget.LoginButton;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FacebookAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;

import org.json.JSONException;
import org.json.JSONObject;

public class SocialLoginActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = "SocialLoginActivity";
    private FirebaseAuth mAuth;
    GoogleSignInClient mGoogleSignInClient;
    private boolean isEmail;
    CallbackManager mCallbackManager;
    Button btnLogin, btnSignUp;
    ImageView imgGmail, imgTwitter, imgFacebook;
    String key;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FacebookSdk.sdkInitialize(getApplicationContext());
        setContentView(R.layout.activity_social_login);
        mCallbackManager = CallbackManager.Factory.create();
        initUi();
        initFirebase();
        intiClickListener();


    }

    private void intiClickListener() {

        btnLogin.setOnClickListener(this);
        btnSignUp.setOnClickListener(this);
        imgGmail.setOnClickListener(this);
        imgTwitter.setOnClickListener(this);
        imgFacebook.setOnClickListener(this);
    }

    private void initUi() {
        Utils.showLoger("initUi ");
        btnLogin = findViewById(R.id.btnLogin);
        btnSignUp = findViewById(R.id.btnSignUp);
        imgGmail = findViewById(R.id.imgGmail);
        imgTwitter = findViewById(R.id.imgTwitter);
        imgFacebook = findViewById(R.id.imgFacebook);



    }

    @Override
    public void onStart() {
        super.onStart();
        // Check if user is signed in (non-null) and update UI accordingly.
        FirebaseUser currentUser = mAuth.getCurrentUser();
//        updateUI(currentUser);
    }

    private void loginWithFacebook() {
        Utils.showLoger("loginWithFacebook");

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

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnLogin:
                startActivity(new Intent(this, LoginActivity.class));
                finish();
                break;
            case R.id.btnSignUp:
                startActivity(new Intent(this, SignUpActivity.class));
                finish();
                break;
            case R.id.imgGmail:
                requestIdToken();
                loginWithGoogle();
                break;
            case R.id.imgTwitter:
                finish();
                break;
            case R.id.imgFacebook:
                loginWithFacebook();
                break;
        }
    }

    private void initFirebase() {
        Utils.showLoger("initFirebase ");
        mAuth = FirebaseAuth.getInstance();

    }

    private void loginWithGoogle() {
        Utils.showLoger("loginWithGoogle ");
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();
        startActivityForResult(signInIntent, 1010);
    }

    private void firebaseAuthWithGoogle(String idToken) {
        Utils.showLoger("firebaseAuthWithGoogle  idToken " + idToken);
        AuthCredential credential = GoogleAuthProvider.getCredential(idToken, null);
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        Utils.showLoger("signInWithCredential:success ");
                        FirebaseUser user = mAuth.getCurrentUser();
                        Utils.showLoger("getDisplayName  " + mAuth.getCurrentUser().getDisplayName());
                        Utils.showLoger("getEmail " + mAuth.getCurrentUser().getEmail());
                        Utils.showLoger("getPhoneNumber  " + mAuth.getCurrentUser().getPhoneNumber());

                        Utils.showLoger("getPhotoUrl   " + mAuth.getCurrentUser().getPhotoUrl());
                        socialLoginSignUpUser(user);

                    } else {
                        Utils.showLoger("signInWithCredential:failure " + task.getException());
                    }
                });

    }

    private void socialLoginSignUpUser(FirebaseUser user) {

        Utils.showLoger(TAG + "socialLoginSignUpUser");
        showProgressDialog(true);
        try {
            UsersHandler.setUserProfile(userResponse -> {
                showProgressDialog(false);
                if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (userResponse.getData() != null) {
                        if (userResponse.getData().getId() != null) {
                            Utils.showLoger("user id : " + userResponse.getData().getId());
                            Utils.showLoger("user token : " + userResponse.getData().getId());
                            Utils.storeValuesInSharedPreferences(SocialLoginActivity.this, Constants.USERID,
                                    userResponse.getData().getId().toString());
                            Utils.storeValuesInSharedPreferences(SocialLoginActivity.this, Constants.USERTOKEN,
                                    userResponse.getToken());
                            startActivity(new Intent(SocialLoginActivity.this, HomeActivity.class));
                            finish();
                        }
                    }
                } else {
                    if (userResponse.getMessage() != null) {
                        Utils.showToast(SocialLoginActivity.this, userResponse.getMessage());
                    } else {
                        Utils.showToast(SocialLoginActivity.this, Constants.Connection_Error);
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
            object.put("device_id", Utils.getDiviceId(this));
            object.put("device_type", 1);
            UsersHandler.UserProfile(this, Request.Method.POST, AppURL.SOCIAL_LOGIN, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void requestIdToken() {
        Utils.showLoger("requestIdToken");
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .build();
        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Utils.showLoger("onActivityResult requestCode " + requestCode);
        Utils.showLoger("onActivityResult resultCode " + resultCode);

        if (requestCode == 1010) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            try {
                GoogleSignInAccount account = task.getResult(ApiException.class);
                Utils.showLoger("firebaseAuthWithGoogle:" + account.getId());
                firebaseAuthWithGoogle(account.getIdToken());
            } catch (ApiException e) {
                Utils.showLoger("Google sign in failed " + e);
            }
        } else {
            mCallbackManager.onActivityResult(requestCode, resultCode, data);
            Utils.showLoger("onActivityResult mCallbackManager ");
        }
    }

    private void handleFacebookAccessToken(AccessToken token) {
        Utils.showLoger("handleFacebookAccessToken:" + token);

        AuthCredential credential = FacebookAuthProvider.getCredential(token.getToken());
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        Utils.showLoger("signInWithCredential:success");
                        FirebaseUser user = mAuth.getCurrentUser();
                        Utils.showLoger("user getUid " + user.getUid());
                        Utils.showLoger("user getEmail " + user.getEmail());
                        Utils.showLoger("user getProviderData " + user.getProviderData());
                        Utils.showLoger("user getPhoneNumber " + user.getPhoneNumber());
                        Utils.showLoger("user getPhotoUrl " + user.getPhotoUrl());
                        socialLoginSignUpUser(user);
                        updateUI();
                    } else {
                        Utils.showLoger("signInWithCredential:failure : " + task.getException());
                        Toast.makeText(SocialLoginActivity.this, "Authentication failed.",
                                Toast.LENGTH_SHORT).show();
                        updateUI();
                    }

                    // ...
                });
    }

    private void updateUI() {
        Utils.showLoger("updateUI");
    }
}