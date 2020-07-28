package com.cybexo.socialapp.activity.auth;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthSettings;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.TimeUnit;

public class ForgetPasswordActivity extends BaseActivity implements View.OnClickListener {

    String verificationId = "", userFirebaseID = "", screenTitle = " Forget Password";
    TextView label, txtNewPasswordLabel, txtOtpLable, txtScreenTitle, txtConfirmPasswordLabel;
    TextInputLayout etPasswordLayout, etConfirmPasswordLayout;
    EditText edPhone, edOtp, edPassword, edConfirmPassword;
    private String TAG = " ForgetPasswordActivity ";
    RelativeLayout forgetPasswordLayout;
    ImageView imgBack, imgDone;
    FirebaseAuth firebaseAuth;
    int screenStatus = 0;
    // for 0 opt not send
    // for 1 opt send but not verified
    // for 2 opt verified but reset api not call


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            screenTitle = extras.getString(Constants.ARG_PARAM1);
        }
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG);
        initVIew();
        initClickListener();
    }


    private void initVIew() {
        label = findViewById(R.id.label);
        edOtp = findViewById(R.id.edOtp);
        edPhone = findViewById(R.id.edPhone);
        imgDone = findViewById(R.id.imgDone);
        imgBack = findViewById(R.id.imgBack);

        edPassword = findViewById(R.id.edPassword);
        txtOtpLable = findViewById(R.id.txtOtpLable);
        txtScreenTitle = findViewById(R.id.txtScreenTitle);
        etPasswordLayout = findViewById(R.id.etPasswordLayout);
        edConfirmPassword = findViewById(R.id.edConfirmPassword);
        txtNewPasswordLabel = findViewById(R.id.txtNewPasswordLabel);
        forgetPasswordLayout = findViewById(R.id.forgetPasswordLayout);
        txtConfirmPasswordLabel = findViewById(R.id.txtConfirmPasswordLabel);
        etConfirmPasswordLayout = findViewById(R.id.etConfirmPasswordLayout);
        txtScreenTitle.setText(screenTitle);
    }

    private void initClickListener() {
        imgDone.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        edPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
                    imgDone.setImageResource(R.drawable.ic_tick);
                    imgDone.setEnabled(true);
                } else {
                    imgDone.setImageResource(R.drawable.ic_tick_gray);
                    imgDone.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        edPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (edPassword.getText().toString().length() > 5 && edOtp.getText().toString().length() > 5) {
                    imgDone.setImageResource(R.drawable.ic_tick);
                    imgDone.setEnabled(true);
                } else {
                    imgDone.setImageResource(R.drawable.ic_tick_gray);
                    imgDone.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnEmail:
                break;
            case R.id.btnPhone:
                break;
            case R.id.imgBack:
                finish();
                break;
            case R.id.imgDone:
                if (screenStatus == 0) {
                    if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString())) {
                        checkNumberFromAPi(edPhone.getText().toString().trim());
                    } else {
                        Utils.showToast(this, "Not Valid Number");
                    }
                }
                if (screenStatus == 1) {
                    if (edOtp.getText().toString().length() > 5) {
                        screenStatus = 2;
                        verifiyCode();
                    } else {
                        Utils.showToast(this, "invalid opt ");
                    }
                } else if (screenStatus == 2) {
                    {
                        if (edPassword.getText().toString().length() > 5) {
                            if (edPassword.getText().toString().trim().equals(edConfirmPassword.getText().toString().trim())) {
                                updatePassword();
                            } else {
                                edConfirmPassword.setError("Password not match");
                                Utils.showToast(this, "Password not match");
                            }
                        } else {
                            Utils.showToast(this, "invalid opt or short password");
                        }
                    }
                }
                break;
        }
    }

    private void sendOtpFromFirebase() {
        Utils.showLoger("sendOtpFromFirebase");
        String phoneNum = edPhone.getText().toString();
        PhoneAuthProvider.getInstance().verifyPhoneNumber(
                phoneNum, 30L /*timeout*/, TimeUnit.SECONDS,
                this, new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onCodeSent(String mverificationId,
                                           PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                        verificationId = mverificationId;
                        Utils.showLoger("verificationId  " + verificationId);
                        screenStatus = 1;
                        txtOtpLable.setVisibility(View.VISIBLE);
                        edOtp.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onVerificationCompleted(PhoneAuthCredential phoneAuthCredential) {
                        Utils.showLoger("onVerificationCompleted phoneAuthCredential  ");
                    }

                    @Override
                    public void onVerificationFailed(FirebaseException e) {
                        Utils.showLoger("onVerificationFailed  " + e.getMessage());
                        Utils.showToast(ForgetPasswordActivity.this, e.getMessage());
                    }
                });
    }

    private void verifiyCode() {
        // The test phone number and code should be whitelisted in the console.
        String phoneNumber = edPhone.getText().toString();
        String smsCode = edOtp.getText().toString();

        firebaseAuth = FirebaseAuth.getInstance();
        FirebaseAuthSettings firebaseAuthSettings = firebaseAuth.getFirebaseAuthSettings();
        firebaseAuthSettings.setAutoRetrievedSmsCodeForPhoneNumber(phoneNumber, smsCode);

        PhoneAuthProvider phoneAuthProvider = PhoneAuthProvider.getInstance();
        phoneAuthProvider.verifyPhoneNumber(
                phoneNumber,
                60L,
                TimeUnit.SECONDS,
                this,
                new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(PhoneAuthCredential credential) {
                        Utils.showLoger("onVerificationCompleted .... ");
                        signInWithPhoneAuthCredential(credential);
                    }
                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        Utils.showToast(ForgetPasswordActivity.this, e.getMessage());

                    }
                });
    }

    private void updatePassword() {
        Utils.showLoger(TAG + " updatePassword");
        showProgressDialog(true);
        Utils.enableDisableView(forgetPasswordLayout, false);
        try {
            UsersHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse userResponse) {
                    showProgressDialog(false);
                    Utils.enableDisableView(forgetPasswordLayout, false);
                    if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        Utils.showToast(ForgetPasswordActivity.this, "Password updated successfully ");
                        Intent i = new Intent(ForgetPasswordActivity.this, AuthActivity.class);
                        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(i);
                    } else {
                        if (userResponse.getMessage() != null) {
                            Utils.showToast(ForgetPasswordActivity.this, "Error " + userResponse.getMessage());
                        } else {
                            Utils.showToast(ForgetPasswordActivity.this, "Error " + Constants.Connection_Error);
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("user_firebase_id", userFirebaseID);
            object.put("password", edPassword.getText().toString());
            object.put("device_id", Utils.getDiviceId(this));
            object.put("device_type", 1);
            UsersHandler.UserProfile(ForgetPasswordActivity.this, Request.Method.POST, AppURL.RESET_PASSWORD, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }

    }



    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        firebaseAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            FirebaseUser user = task.getResult().getUser();
                            userFirebaseID = user.getUid();
                            screenStatus = 2;
                            edOtp.setEnabled(false);
                            edPhone.setEnabled(false);
                            etPasswordLayout.setVisibility(View.VISIBLE);
                            txtNewPasswordLabel.setVisibility(View.VISIBLE);
                            etConfirmPasswordLayout.setVisibility(View.VISIBLE);
                            txtConfirmPasswordLabel.setVisibility(View.VISIBLE);
                        } else {
                            Utils.showLoger(TAG + "signInWithCredential:failure " + task.getException());
                            if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                                Utils.showToast(ForgetPasswordActivity.this, task.getException().getMessage());
                            }
                        }
                    }
                });
    }

    private void checkNumberFromAPi(String number) {
        showProgressDialog(true);
        imgDone.setEnabled(false);
        try {
            UsersHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse response) {
                    showProgressDialog(false);
                    imgDone.setEnabled(true);
                    if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        sendOtpFromFirebase();
                    } else {
                        if (response.getMessage() != null) {
                            Utils.showToast(ForgetPasswordActivity.this, R.string.Error  + response.getMessage());
                        } else {
                            Utils.showToast(ForgetPasswordActivity.this,  R.string.Error + Constants.Connection_Error);
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("phone", number);
            object.put("device_id", Utils.getDiviceId(ForgetPasswordActivity.this));
            object.put("device_type", 1);
            UsersHandler.UserProfile(ForgetPasswordActivity.this, Request.Method.POST, AppURL.CHECK_PHONENUMBER, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


}