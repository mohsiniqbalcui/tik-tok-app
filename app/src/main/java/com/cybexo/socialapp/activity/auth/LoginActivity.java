package com.cybexo.socialapp.activity.auth;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.text.InputType;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.UserApiHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.rilixtech.widget.countrycodepicker.CountryCodePicker;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends BaseActivity implements View.OnClickListener, View.OnFocusChangeListener {
    private String TAG = " LoginActivity ";
    TextView forgetPassword;
    EditText edPassword;
    ImageView imgLogin;
    EditText edPhone;
    CountryCodePicker countCodePicker;
    String countrycode = "+92";
    String phoneNum = "";
    CheckBox passwordHider;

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
        edPassword = findViewById(R.id.edPassword);
        edPhone = findViewById(R.id.edPhone);
        forgetPassword = findViewById(R.id.forgetPassword);
        passwordHider = findViewById(R.id.password_hider);
        countCodePicker =  findViewById(R.id.countCodePicker);

    }

    private void initclickListeners() {
        forgetPassword.setOnClickListener(this);
        imgLogin.setOnClickListener(this);
        countCodePicker.setOnCountryChangeListener(selectedCountry -> {
            Toast.makeText(getApplicationContext(), "Updated " + selectedCountry.getPhoneCode(), Toast.LENGTH_SHORT).show();
            Utils.showLoger("countCodePicker : " + selectedCountry.getPhoneCode());
            countrycode = "+" + selectedCountry.getPhoneCode();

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

        edPassword.setOnFocusChangeListener(this::onFocusChange);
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
                phoneNum = countrycode + edPhone.getText().toString().trim();
                Utils.showLoger(TAG + "phoneNum  " + phoneNum);
                checkData();
                break;
        }
    }

    private void checkData() {
        Utils.showLoger("checkData");
        int PhoneLength = edPhone.getText().toString().length();
        int passwordlength = edPassword.getText().toString().length();

        if (edPhone.getText().toString().isEmpty()) {
            Toast.makeText(this, "Enter phone number ", Toast.LENGTH_SHORT).show();
            return;
        }
        if (PhoneLength > 12 || PhoneLength < 10) {
            Utils.showToast(getApplicationContext(), "Invalid phone number");
            return;
        }
        if (passwordlength > 5 && PhoneLength > 10) {
            imgLogin.setImageResource(R.drawable.ic_tick_green);
        }
        if (edPassword.getText().toString().isEmpty()) {
            Utils.showToast(getApplicationContext(), "Please enter Password");
            return;
        }
        if (passwordlength > 20) {
            return;
        }
        if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
            loginUser(phoneNum, edPassword.getText().toString().trim(), 2);
        } else {
            Utils.showToast(getApplicationContext(), "Not valid formate");
        }

    }

    private void loginUser(String email_or_number, String pass, int i) {
        showProgressDialog(true);
        imgLogin.setEnabled(false);
        Utils.hideKeyboardFrom(LoginActivity.this);
        try {
            UserApiHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse userResponse) {
                    showProgressDialog(false);
                    imgLogin.setEnabled(true);

                    if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        if (userResponse.getData() != null) {
                            Utils.showLoger("user id : " + userResponse.getData().getId());
                            Utils.showLoger("user token : " + userResponse.getData().getId());

                            Utils.storeValuesInSharedPreferences(LoginActivity.this, Constants.USERID,
                                    userResponse.getData().getUser_firebase_id().toString());
                            Utils.storeValuesInSharedPreferences(LoginActivity.this, Constants.USERNAME,
                                    userResponse.getData().getUsername());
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
            UserApiHandler.UserProfile(LoginActivity.this, Request.Method.POST, AppURL.CHECK_LOGIN, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    private void txtForgetPasswordProperty() {
        String html = "forget password? <span style='color:#0088FF;'>get help signing in </span>";
        Utils.showHtmlInTextVIew(forgetPassword, html);
    }

    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        if (hasFocus) {
            passwordHider.setVisibility(View.VISIBLE);
        } else {
            passwordHider.setVisibility(View.INVISIBLE);

        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

        if (hasCapture) {
            passwordHider.setVisibility(View.VISIBLE);
        } else {
            passwordHider.setVisibility(View.INVISIBLE);

        }
    }
}