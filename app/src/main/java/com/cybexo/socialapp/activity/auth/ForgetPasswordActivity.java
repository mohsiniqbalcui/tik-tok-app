package com.cybexo.socialapp.activity.auth;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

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
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.rilixtech.widget.countrycodepicker.CountryCodePicker;

import org.json.JSONException;
import org.json.JSONObject;

public class ForgetPasswordActivity extends BaseActivity implements View.OnClickListener {
    String phoneNum = "",  TAG = " ForgetPasswordActivity ";
    LinearLayout layoutOtp, layoutPassword, layoutConfirmPassword;
    TextView label, txtOtpLable, btnPhone, btnEmail, screenTitle;
    EditText edOtp, edPassword, edConfirmPassword, edPhone, edEmail;
    LinearLayout layoutEmail, layoutPhoneNumber;
    CheckBox passwordHider1, passwordHider;
    RelativeLayout forgetPasswordLayout;
    CountryCodePicker countCodePicker;
    private boolean isEmail;
    int screenStatus = 0;
    ImageView imgBack;
    Button btnDone;

    // for 0 otp not send
    // for 1 otp send but not verified
    // for 2 otp verified but reset api not call
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG);
        initVIew();
        initClickListener();
        setPhoneButtonProperty();
    }

    private void initVIew() {
        Utils.showLoger("initVIew");
        label = findViewById(R.id.label);
        edOtp = findViewById(R.id.edOtp);
        edEmail = findViewById(R.id.edEmail);
        edPhone = findViewById(R.id.edPhone);
        btnDone = findViewById(R.id.btnDone);
        imgBack = findViewById(R.id.imgBack);
        btnPhone = findViewById(R.id.btnPhone);
        btnEmail = findViewById(R.id.btnEmail);
        layoutOtp = findViewById(R.id.layoutOtp);
        edPassword = findViewById(R.id.edPassword);
        layoutEmail = findViewById(R.id.layoutEmail);
        screenTitle = findViewById(R.id.screenTitle);
        passwordHider = findViewById(R.id.password_hider);
        passwordHider1 = findViewById(R.id.password_hider1);
        layoutPassword = findViewById(R.id.layoutPassword);
        countCodePicker = findViewById(R.id.countCodePicker);
        edConfirmPassword = findViewById(R.id.edConfirmPassword);
        layoutPhoneNumber = findViewById(R.id.layoutPhoneNumber);
        forgetPasswordLayout = findViewById(R.id.forgetPasswordLayout);
        layoutConfirmPassword = findViewById(R.id.LayoutconfirmPassword);
    }

    private void initClickListener() {
        btnDone.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        btnPhone.setOnClickListener(this);
        btnEmail.setOnClickListener(this);
        layoutEmail.setOnClickListener(this);
        layoutPhoneNumber.setOnClickListener(this);

        countCodePicker.setOnCountryChangeListener(selectedCountry -> {
            Toast.makeText(getApplicationContext(), "Updated " + selectedCountry.getPhoneCode(), Toast.LENGTH_SHORT).show();
            Utils.showLoger("countCodePicker : " + selectedCountry.getPhoneCode());

        });

        edPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_blue);
                    btnDone.setEnabled(true);
                } else {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_disable);
                    btnDone.setEnabled(false);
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
                    btnDone.setBackgroundResource(R.drawable.app_button_round_blue);
                    btnDone.setEnabled(true);
                } else {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_disable);
                    btnDone.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        passwordHider.setOnCheckedChangeListener((compoundButton, checked) -> {

            if (checked) {
                edPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                passwordHider.setBackgroundResource(R.drawable.ic_baseline_remove_red_eye_24); // eye open
            } else {
                edPassword.setInputType(InputType.TYPE_TEXT_VARIATION_PASSWORD | InputType.TYPE_CLASS_TEXT);
                passwordHider.setBackgroundResource(R.drawable.ic_visibility_off_white);
            }
        });

        passwordHider1.setOnCheckedChangeListener((compoundButton, checked) -> {

            if (checked) {
                edConfirmPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                passwordHider1.setBackgroundResource(R.drawable.ic_baseline_remove_red_eye_24); // eye open
            } else {
                edConfirmPassword.setInputType(InputType.TYPE_TEXT_VARIATION_PASSWORD | InputType.TYPE_CLASS_TEXT);
                passwordHider1.setBackgroundResource(R.drawable.ic_visibility_off_white);
            }
        });

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnEmail:
                setEmailButtonProperty();
                break;
            case R.id.btnPhone:
                setPhoneButtonProperty();
                break;
            case R.id.layoutEmail:
                break;
            case R.id.edPhone:
                break;
            case R.id.imgBack:
                finish();
                break;
            case R.id.btnDone:
                checkData();
                break;
        }
    }

    private void checkData() {
        if (isEmail) {
            if (edEmail.getText().toString().isEmpty()) {
                edEmail.setError("Email  missing");
                return;
            }
            if (screenStatus == 0) {
                if (Utils.isValidEmail(edEmail)) {
                    forgetPasswordFromAPi(edEmail.getText().toString());
                } else {
                    Utils.showToast(this, "Not Valid Email");
                }
            }
        } else {
            if (edPhone.getText().toString().isEmpty()) {
                edPhone.setError("phone number missing");
                Utils.showToast(ForgetPasswordActivity.this, "phone number missing");
                return;
            }
            if (screenStatus == 0) {

                phoneNum = "+"+countCodePicker.getSelectedCountryCode() + edPhone.getText().toString().trim();
                Utils.showLoger(TAG + "phoneNum  " + phoneNum);

                if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
                    forgetPasswordFromAPi(phoneNum);
                } else {
                    Utils.showToast(this, "Not Valid Number");
                }
            }

        }

        if (screenStatus == 1) {

            if (edOtp.getText().toString().length() > 5) {
                Toast.makeText(this, "" + edOtp.getText().toString(), Toast.LENGTH_SHORT).show();
                screenStatus = 2;
                verifyOtpFromApi();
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

    }

    private void forgetPasswordFromAPi(String number) {
        showProgressDialog(true);
        btnDone.setEnabled(false);
        try {
            UsersHandler.setUserProfile(response -> {
                showProgressDialog(false);
                btnDone.setEnabled(true);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    Toast.makeText(ForgetPasswordActivity.this, "OTP sent", Toast.LENGTH_SHORT).show();
                    layoutOtp.setVisibility(View.VISIBLE);
                    edOtp.setVisibility(View.VISIBLE);
                    screenStatus = 1;

                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(ForgetPasswordActivity.this,  response.getMessage());
                    } else {
                        Utils.showToast(ForgetPasswordActivity.this,  Constants.Connection_Error);
                    }
                }
            });

            JSONObject object = new JSONObject();
            String apiUrl;
            if (isEmail) {
                apiUrl = AppURL.FORGET_PASSWORD_VIA_EMAIL;
                object.put("email", number);

            } else {
                apiUrl = AppURL.FORGET_PASSWORD_VIA_PHONE;
                object.put("phone", number);

            }
            object.put("device_id", Utils.getDiviceId(ForgetPasswordActivity.this));
            object.put("device_type", 1);
            UsersHandler.UserProfile(ForgetPasswordActivity.this, Request.Method.POST, apiUrl, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void verifyOtpFromApi() {
        showProgressDialog(true);
        btnDone.setEnabled(false);
        try {
            UsersHandler.setUserProfile(response -> {
                showProgressDialog(false);
                btnDone.setEnabled(true);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {

                    screenStatus = 2;
                    edOtp.setEnabled(false);
                    edPhone.setEnabled(false);
                    layoutPassword.setVisibility(View.VISIBLE);
                    layoutConfirmPassword.setVisibility(View.VISIBLE);
                    edPassword.setVisibility(View.VISIBLE);
                    edConfirmPassword.setVisibility(View.VISIBLE);
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(ForgetPasswordActivity.this,  response.getMessage());
                    } else {
                        Utils.showToast(ForgetPasswordActivity.this,  Constants.Connection_Error);
                    }
                }
            });

            JSONObject object = new JSONObject();
            String apiUrl;
            if (isEmail) {
                apiUrl = AppURL.VERIFY_OTP_VIA_EMAIL;
                object.put("email", edEmail.getText().toString());
            } else {
                apiUrl = AppURL.VERIFY_OTP_VIA_NUMBER;
                object.put("phone", "+"+countCodePicker.getSelectedCountryCode() + edPhone.getText().toString().trim());
            }
            object.put("otp", edOtp.getText());
            object.put("device_id", Utils.getDiviceId(ForgetPasswordActivity.this));
            object.put("device_type", 1);
            UsersHandler.UserProfile(ForgetPasswordActivity.this, Request.Method.POST, apiUrl, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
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
                        if (userResponse.getData() != null) {
                            Utils.showLoger("user id : " + userResponse.getData().getId());
                            Utils.showLoger("user token : " + userResponse.getData().getId());
                            Utils.storeValuesInSharedPreferences(ForgetPasswordActivity.this, Constants.USERID,
                                    userResponse.getData().getId().toString());
                            Utils.storeValuesInSharedPreferences(ForgetPasswordActivity.this, Constants.USERTOKEN,
                                    userResponse.getToken());
                            Intent i = new Intent(ForgetPasswordActivity.this, HomeActivity.class);
                            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(i);
                            finish();
                        }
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
            String apiUrl;
            if (isEmail) {
                apiUrl = AppURL.RESET_PASSWORD_VIA_EAIL;
                object.put("email", edEmail.getText().toString());
            } else {
                apiUrl = AppURL.RESET_PASSWORD_VIA_NUMBER;
                object.put("phone", "+"+countCodePicker.getSelectedCountryCode() + edPhone.getText().toString().trim());

            }
            object.put("password", edPassword.getText().toString());
            object.put("password", edPassword.getText().toString());
            object.put("device_id", Utils.getDiviceId(this));
            object.put("device_type", 1);
            UsersHandler.UserProfile(ForgetPasswordActivity.this, Request.Method.POST, apiUrl, object);

        } catch (JSONException e) {
            e.printStackTrace();
            Utils.showLoger("foregetpassword" + e.getMessage());
        }

    }

    private void setPhoneButtonProperty() {
        isEmail = false;
        btnPhone.setBackgroundResource(R.drawable.left_round__darker_bg);
        btnEmail.setBackgroundResource(R.drawable.email_inactive_round_bg);
        btnPhone.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnEmail.setTextColor(Utils.getColor(this, R.color.colorBlack));
        layoutPhoneNumber.setVisibility(View.VISIBLE);
        layoutEmail.setVisibility(View.GONE);
        screenTitle.setText("Enter Your Phone Number");

    }

    private void setEmailButtonProperty() {
        isEmail = true;
        btnEmail.setBackgroundResource(R.drawable.right_round_darker_bg);
        btnPhone.setBackgroundResource(R.drawable.left_round_white_bg);
        btnEmail.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnPhone.setTextColor(Utils.getColor(this, R.color.colorBlack));
        layoutPhoneNumber.setVisibility(View.GONE);
        layoutEmail.setVisibility(View.VISIBLE);
        screenTitle.setText("Enter Your Email Address");
    }
}