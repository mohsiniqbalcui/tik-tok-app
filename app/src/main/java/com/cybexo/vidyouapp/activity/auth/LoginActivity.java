package com.cybexo.vidyouapp.activity.auth;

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
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.activity.home.HomeActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.handler.UserHandler;
import com.cybexo.vidyouapp.utils.Utils;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;
import com.rilixtech.widget.countrycodepicker.CountryCodePicker;

import org.json.JSONException;
import org.json.JSONObject;

import pl.droidsonroids.gif.GifImageView;

public class LoginActivity extends BaseActivity implements View.OnClickListener, View.OnFocusChangeListener {
    TextView forgetPassword, btnPhone, btnEmail, screenTitle, btnUserName;
    LinearLayout layoutEmail, layoutPhoneNumber, layoutUserName;
    EditText edPhone, edEmail, edUSerName;
    private String TAG = " LoginActivity ";
    CountryCodePicker countCodePicker;
    String countrycode = "+92";
    private boolean isEmail;
    CheckBox passwordHider;
    EditText edPassword;
    String phoneNum = "";
    int login_type = 1;
    GifImageView logo;
    Button btnLogin;
    TextView txtTemHome;
    ImageView imgBack;

// login_type option
    // 0 userName
    // 1 phone
    // 2 email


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
        initClickListeners();
        setPhoneButtonProperty();

        logo.setOnClickListener(view -> {

        });
    }

    private void initView() {
        logo = findViewById(R.id.logo);
        edEmail = findViewById(R.id.edEmail);
        imgBack = findViewById(R.id.imgBack);
        edPhone = findViewById(R.id.edPhone);
        btnEmail = findViewById(R.id.btnEmail);
        btnPhone = findViewById(R.id.btnPhone);
        btnLogin = findViewById(R.id.btnLogin);
        txtTemHome = findViewById(R.id.txtTemHome);
        edUSerName = findViewById(R.id.edUSerName);
        edPassword = findViewById(R.id.edPassword);
        btnUserName = findViewById(R.id.btnUserName);
        screenTitle = findViewById(R.id.screenTitle);
        layoutEmail = findViewById(R.id.layoutEmail);
        passwordHider = findViewById(R.id.password_hider);
        forgetPassword = findViewById(R.id.forgetPassword);
        layoutUserName = findViewById(R.id.layoutUserName);
        countCodePicker = findViewById(R.id.countCodePicker);
        layoutPhoneNumber = findViewById(R.id.layoutPhoneNumber);
        imgBack.setVisibility(View.GONE);
        YoYo.with(Techniques.ZoomIn)
                .duration(800)
                .repeat(0)
                .playOn(logo);
    }

    private void initClickListeners() {
        txtTemHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, SignUpActivity.class));

            }
        });
        btnEmail.setOnClickListener(this);
        btnPhone.setOnClickListener(this);
        btnLogin.setOnClickListener(this);
        screenTitle.setOnClickListener(this);
        btnUserName.setOnClickListener(this);
        forgetPassword.setOnClickListener(this);
        screenTitle.setText("");

        countCodePicker.setOnCountryChangeListener(selectedCountry -> {
            Utils.showLoger("countCodePicker : " + selectedCountry.getPhoneCode());
            countrycode = "+" + selectedCountry.getPhoneCode();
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

        edPassword.setOnFocusChangeListener(this::onFocusChange);

        edPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (login_type == 2) {
                    if ((edPassword.getText().toString().trim().length() > 5) && Utils.isValidEmail(edEmail)) {
                        btnLogin.setBackgroundResource(R.drawable.app_button_round_blue);
                    } else {
                        btnLogin.setBackgroundResource(R.drawable.app_button_round_disable);
                    }
                }
                    else if (login_type == 1) {
                    if ((edPassword.getText().toString().trim().length() > 5) && (edPhone.getText().toString().length() > 9)) {
                        btnLogin.setBackgroundResource(R.drawable.app_button_round_blue);
                    } else {
                        btnLogin.setBackgroundResource(R.drawable.app_button_round_disable);
                    }
                } else  {
                    if ((edPassword.getText().toString().trim().length() > 5) && (edUSerName.getText().toString().length() >2 )) {
                        btnLogin.setBackgroundResource(R.drawable.app_button_round_blue);
                    } else {
                        btnLogin.setBackgroundResource(R.drawable.app_button_round_disable);
                    }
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
            case R.id.forgetPassword:
                forgetPassword.setEnabled(false);
                Intent intent = new Intent(this, ForgetPasswordActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, "Forget Password");
                startActivity(intent);
                break;
            case R.id.btnUserName:
                setUserNameButtonProperty();
                break;
            case R.id.btnPhone:
                setPhoneButtonProperty();
                break;
            case R.id.btnEmail:
                setEmailButtonProperty();
                break;
            case R.id.btnLogin:
                phoneNum = countrycode + edPhone.getText().toString().trim();
                Utils.showLoger(TAG + "phoneNum  " + phoneNum);
                checkData();
                break;
        }
    }

    private void checkData() {
        Utils.showLoger("checkData  ");
        int PhoneLength = edPhone.getText().toString().length();
        int passwordLength = edPassword.getText().toString().length();
        if (login_type == 2) {// 2 for email
            Utils.showLoger(" login_type " + login_type);
            if (!Utils.isValidEmail(edEmail)) {
                Utils.showToast(getApplicationContext(), "Invalid Email ");
                return;
            }
            loginUser(edEmail.getText().toString(), edPassword.getText().toString().trim(), 2);
        } else if (login_type == 1) { // 1 for number
            if (edPhone.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter Phone Number ", Toast.LENGTH_SHORT).show();
                return;
            }
            if (PhoneLength > 12 || PhoneLength < 10) {
                Utils.showToast(getApplicationContext(), "Invalid Phone Number");
                return;
            }
            if (passwordLength < 5) {
                btnLogin.setBackgroundResource(R.drawable.app_button_round_blue);
                btnLogin.setTextColor(Utils.getColor(LoginActivity.this, R.color.text_white));
                Utils.showToast(getApplicationContext(), "Password must be minimum 6 character");
                return;
            }
            if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
                loginUser(phoneNum, edPassword.getText().toString().trim(), 1);
            } else {
                Utils.showToast(getApplicationContext(), "Not valid Phone Number Formate ");
            }

        } else {
            if (edUSerName.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter User Name ", Toast.LENGTH_SHORT).show();
                return;
            }
            if (edUSerName.getText().toString().length() < 3) {
                Utils.showToast(getApplicationContext(), LoginActivity.this.getString(R.string.username_too_small));
                return;
            }
            if (passwordLength < 5) {
                btnLogin.setBackgroundResource(R.drawable.app_button_round_blue);
                btnLogin.setTextColor(Utils.getColor(LoginActivity.this, R.color.text_white));
                Utils.showToast(getApplicationContext(), "Password must be minimum 6 character");
                return;
            }
            loginUser(edUSerName.getText().toString(), edPassword.getText().toString().trim(), 0);

        }

    }

    private void loginUser(String key, String pass, int type) {
        showProgressDialog(true);
        btnLogin.setEnabled(false);
        Utils.hideKeyboardFrom(LoginActivity.this);
        try {
            UserHandler.setUserProfile(userResponse -> {
                showProgressDialog(false);
                btnLogin.setEnabled(true);

                if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (userResponse.getData() != null) {
                        if (userResponse.getData().getStatus()==0){
                            Utils.showToast(LoginActivity.this,"Your account have been disable ");
                            return;
                        }
                        Utils.showLoger("user id : " + userResponse.getData().getId());
                        Utils.storeValuesInSharedPreferences(LoginActivity.this, Constants.USERID,
                                userResponse.getData().getId().toString());
                        Utils.storeValuesInSharedPreferences(LoginActivity.this, Constants.USERTOKEN,
                                userResponse.getToken());
                        startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                        finish();
                    }
                } else {
                    if (userResponse.getMessage() != null) {
                        Utils.showToast(LoginActivity.this,  userResponse.getMessage());
                    } else {
                        Utils.showToast(LoginActivity.this,  Constants.Connection_Error);
                    }
                }


            });

            JSONObject object = new JSONObject();
            object.put("key", key);// may be username , email , or phoneNumber
            object.put("password", pass);
            object.put("device_id", Utils.getDiviceId(this));
            object.put("login_type", login_type);
            object.put("device_type", 1);

            UserHandler.UserProfile(LoginActivity.this, Request.Method.POST, AppURL.CHECK_LOGIN, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    private void txtForgetPasswordProperty() {
//        String html = "Forget Password? <span style='color:#ffffff;'>Get Help Sign in </span>";
        String html = "Forget Password?";
        Utils.showHtmlInTextVIew(forgetPassword, html);
    }

    @Override
    protected void onResume() {
        super.onResume();
        forgetPassword.setEnabled(true);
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

    private void setPhoneButtonProperty() {
        login_type = 1;
        isEmail = false;
        btnPhone.setBackgroundResource(R.drawable.left_round__darker_bg);
        btnEmail.setBackgroundResource(R.drawable.email_inactive_round_bg);
        btnPhone.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnEmail.setTextColor(Utils.getColor(this, R.color.text_darker));
        btnUserName.setBackgroundColor(Utils.getColor(LoginActivity.this, R.color.colorWhite));
        btnUserName.setTextColor(Utils.getColor(this, R.color.text_darker));
        layoutPhoneNumber.setVisibility(View.VISIBLE);
        layoutUserName.setVisibility(View.GONE);
        layoutEmail.setVisibility(View.GONE);
        screenTitle.setText("Enter your phone number");
//        edPhone.setText("");
//        edEmail.setText("");


    }

    private void setEmailButtonProperty() {
        login_type = 2;
        isEmail = true;
        btnEmail.setBackgroundResource(R.drawable.right_round_darker_bg);
        btnPhone.setBackgroundResource(R.drawable.left_round_white_bg);
        btnUserName.setBackgroundColor(Utils.getColor(LoginActivity.this, R.color.colorWhite));
        btnUserName.setTextColor(Utils.getColor(this, R.color.text_darker));
        btnEmail.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnPhone.setTextColor(Utils.getColor(this, R.color.text_darker));
        layoutPhoneNumber.setVisibility(View.GONE);
        layoutUserName.setVisibility(View.GONE);
        layoutEmail.setVisibility(View.VISIBLE);
        screenTitle.setText("Enter your email address");
//        edPhone.setText("");
//        edEmail.setText("");


    }

    private void setUserNameButtonProperty() {
        login_type = 0;
        isEmail = false;
        btnEmail.setBackgroundResource(R.drawable.right_rounded_white_bg);
        btnPhone.setBackgroundResource(R.drawable.left_round_white_bg);
        btnUserName.setBackgroundColor(Utils.getColor(LoginActivity.this, R.color.text_darker));
        btnUserName.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnEmail.setTextColor(Utils.getColor(this, R.color.text_darker));
        btnPhone.setTextColor(Utils.getColor(this, R.color.text_darker));
        layoutUserName.setVisibility(View.VISIBLE);
        layoutPhoneNumber.setVisibility(View.GONE);
        layoutEmail.setVisibility(View.GONE);
        screenTitle.setText("Enter your username");
    }


}