package com.cybexo.socialapp.activity.auth;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.activity.auth.AuthActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthSettings;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.rilixtech.widget.countrycodepicker.Country;
import com.rilixtech.widget.countrycodepicker.CountryCodePicker;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.TimeUnit;

import frlgrd.animatededittext.AnimatedEditText;

public class ForgetPasswordActivity extends BaseActivity implements View.OnClickListener {

    String verificationId = "", userFirebaseID = "", screenTitle = " Forget Password";
    TextView label, txtOtpLable, txtScreenTitle;
    EditText edOtp, edPassword, edConfirmPassword;
    private String TAG = " ForgetPasswordActivity ";
    RelativeLayout forgetPasswordLayout;
    CountryCodePicker countCodePicker;
    ImageView imgBack, imgDone;
    FirebaseAuth firebaseAuth;
    String countrycode = "+92";
    int screenStatus = 0;
    EditText edPhone;
    String phoneNum = "";
    Boolean otpSend = false;
    CheckBox passwordHider;
    CheckBox passwordHider1;
    LinearLayout layoutOtp;
    LinearLayout layoutPassword;
    LinearLayout layoutConfirmPassword;

    // for 0 otp not send
    // for 1 otp send but not verified
    // for 2 otp verified but reset api not call

    //CountryCodePicker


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
        Utils.showLoger("initVIew");
        label = findViewById(R.id.label);
        edOtp = findViewById(R.id.edOtp);
        edPhone = findViewById(R.id.edPhone);
        imgDone = findViewById(R.id.imgDone);
        imgBack = findViewById(R.id.imgBack);

        layoutOtp =findViewById(R.id.layoutOtp);
        layoutPassword =findViewById(R.id.layoutPassword);
        layoutConfirmPassword =findViewById(R.id.LayoutconfirmPassword);

        edPassword = findViewById(R.id.edPassword);
        txtScreenTitle = findViewById(R.id.txtScreenTitle);
        edConfirmPassword = findViewById(R.id.edConfirmPassword);
        forgetPasswordLayout = findViewById(R.id.forgetPasswordLayout);
        countCodePicker = (CountryCodePicker) findViewById(R.id.countCodePicker);
        passwordHider=findViewById(R.id.password_hider);
        passwordHider1=findViewById(R.id.password_hider1);
        txtScreenTitle.setText(screenTitle);
    }

    private void initClickListener() {
        imgDone.setOnClickListener(this);
        imgBack.setOnClickListener(this);

        countCodePicker.setOnCountryChangeListener(new CountryCodePicker.OnCountryChangeListener() {
            @Override
            public void onCountrySelected(Country selectedCountry) {
                Toast.makeText(getApplicationContext(), "Updated " + selectedCountry.getPhoneCode(), Toast.LENGTH_SHORT).show();
                Utils.showLoger("countCodePicker : " + selectedCountry.getPhoneCode());
                countrycode = "+" + selectedCountry.getPhoneCode();

            }
        });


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
                if (edPassword.getText().toString().length() > 5 && edOtp.getText().toString().length() > 5
                        && edPassword.getText().toString().length() < 15) {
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
        passwordHider.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {

                if (checked) {
                    edPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    passwordHider.setBackgroundResource(R.drawable.ic_baseline_remove_red_eye_24); // eye open
                } else {
                    edPassword.setInputType(InputType.TYPE_TEXT_VARIATION_PASSWORD | InputType.TYPE_CLASS_TEXT);
                    passwordHider.setBackgroundResource(R.drawable.ic_visibility_off_white);
                }
            }
        });

        passwordHider1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {

                if (checked) {
                    edConfirmPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    passwordHider1.setBackgroundResource(R.drawable.ic_baseline_remove_red_eye_24); // eye open
                } else {
                    edConfirmPassword.setInputType(InputType.TYPE_TEXT_VARIATION_PASSWORD | InputType.TYPE_CLASS_TEXT);
                    passwordHider1.setBackgroundResource(R.drawable.ic_visibility_off_white);
                }
            }
        });

    }// clicklistner


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnEmail:
                break;
            case R.id.edPhone:
                break;
            case R.id.imgBack:
                finish();
                break;
            case R.id.imgDone:
                if (edPhone.getText().toString().isEmpty()) {
                    edPhone.setError("phone number missing");

                    Utils.showToast(ForgetPasswordActivity.this, "phone number missing");
                    return;
                }
                if (screenStatus == 0) {

                    phoneNum = countrycode + edPhone.getText().toString().trim();
                    Utils.showLoger(TAG + "phoneNum  " + phoneNum);

                    if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
                        checkNumberFromAPi(phoneNum);
                    } else {
                        Utils.showToast(this, "Not Valid Number");
                    }
                }
                if (screenStatus == 1) {

                    if (edOtp.getText().toString().length() > 5) {
                        Toast.makeText(this, "" + edOtp.getText().toString(), Toast.LENGTH_SHORT).show();
                        screenStatus = 2;
                        verifiyCode();
                    } else {
                        Utils.showToast(this, "invalid OTP ");
                    }
                } else if (screenStatus == 2) {
                    {
                        if (edPassword.getText().toString().length() > 5) {
                            if (edPassword.getText().toString().trim().equals(edConfirmPassword.getText().toString().trim())) {
                                updatePassword();
                            } else {
                                //  edConfirmPassword.setError("Password not match");
                                Utils.showToast(this, "Password not match");
                            }
                        } else {
                            Utils.showToast(this, "invalid OTP or short password");
                        }
                    }
                }
                break;
        }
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
                        if (response.getMessage().equalsIgnoreCase(Constants.Message_number_available)) {
                            sendOtpFromFirebase();
                        } else {
//                            Utils.showToast(getApplicationContext(), number + response.getMessage().toString());
                            Utils.showToast(getApplicationContext(), number + " "+"Phone not registered");
                        }
                    } else {
                        if (response.getMessage() != null) {
                            Utils.showToast(ForgetPasswordActivity.this, R.string.Error + response.getMessage());
                        } else {
                            Utils.showToast(ForgetPasswordActivity.this, R.string.Error + Constants.Connection_Error);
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


    private void sendOtpFromFirebase() {
        Utils.showLoger("sendOtpFromFirebase");
        try {
            //    Toast.makeText(this, "" + phoneNum, Toast.LENGTH_SHORT).show();
            PhoneAuthProvider.getInstance().verifyPhoneNumber(
                    phoneNum, 30L /*timeout*/, TimeUnit.SECONDS,
                    this, new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                        @Override
                        public void onCodeSent(String mverificationId,
                                               PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                            Toast.makeText(ForgetPasswordActivity.this, "OTP sent", Toast.LENGTH_SHORT).show();
                            verificationId = mverificationId;
                            Utils.showLoger("verificationId  " + verificationId);
                            layoutOtp.setVisibility(View.VISIBLE);
                            edOtp.setVisibility(View.VISIBLE);
                            screenStatus = 1;
                        }

                        @Override
                        public void onVerificationCompleted(PhoneAuthCredential phoneAuthCredential) {
                            Utils.showLoger("onVerificationCompleted phoneAuthCredential  ");

                        }

                        @Override
                        public void onVerificationFailed(FirebaseException e) {
                            Utils.showLoger("onVerificationFailed  " + e.getMessage());
                            Utils.showToast(ForgetPasswordActivity.this, "OTP not sended wait one hour");
                        }
                    });
        } catch (Exception e) {
            Utils.showToast(ForgetPasswordActivity.this, "phone number is not registered");
        }
    }

    private void verifiyCode() {
        //TODO  The test phone number and code should be whitelisted in the console.

        Toast.makeText(this, "" + phoneNum, Toast.LENGTH_SHORT).show();
        String smsCode = edOtp.getText().toString();

        firebaseAuth = FirebaseAuth.getInstance();
        FirebaseAuthSettings firebaseAuthSettings = firebaseAuth.getFirebaseAuthSettings();
        firebaseAuthSettings.setAutoRetrievedSmsCodeForPhoneNumber(phoneNum, smsCode);

        PhoneAuthProvider phoneAuthProvider = PhoneAuthProvider.getInstance();
        phoneAuthProvider.verifyPhoneNumber(
                phoneNum,
                60L,
                TimeUnit.SECONDS,
                this,
                new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(PhoneAuthCredential credential) {
                        Utils.showLoger("onVerificationCompleted .... ");
                        signInWithPhoneAuthCredential(credential);
                        Utils.showToast(ForgetPasswordActivity.this, "OTP verified");

                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        Utils.showToast(ForgetPasswordActivity.this, e.getMessage());
                        Utils.showToast(ForgetPasswordActivity.this, "OTP not verified ");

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
            Utils.showLoger("foregetpassword" + e.getMessage());
        }

    }


    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        firebaseAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Utils.showLoger(TAG + "signInWithCredential:success");
                            FirebaseUser user = task.getResult().getUser();
                            Utils.showLoger("FirebaseUser   " + user.getUid());
                            userFirebaseID = user.getUid().toString();
                            Utils.showLoger("userFirebaseID   " + userFirebaseID);

                            screenStatus = 2;
                            edOtp.setEnabled(false);
                            edPhone.setEnabled(false);

                            layoutPassword.setVisibility(View.VISIBLE);
                            layoutConfirmPassword.setVisibility(View.VISIBLE);
                            edPassword.setVisibility(View.VISIBLE);
                            edConfirmPassword.setVisibility(View.VISIBLE);
                        } else {

                            Utils.showLoger(TAG + "signInWithCredential:failure " + task.getException());
                            if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                                Utils.showToast(ForgetPasswordActivity.this, task.getException().getMessage());
                            }
                        }
                    }
                });
    }

}