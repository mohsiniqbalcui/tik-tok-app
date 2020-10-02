package com.cybexo.socialapp.fragments.auth;

import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthSettings;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.rilixtech.widget.countrycodepicker.CountryCodePicker;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.TimeUnit;

public class EmailAndPhoneFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " EmailAndPhoneFragment ";

    String mVerificationId = "", userFirebaseID = "", countrycode = "+92", phoneNum = "";
    LinearLayout layoutOtp, layoutPhoneNumber, layoutEmail;
    TextView btnEmail, btnPhone, screenTitle,txtErrorMessage;
    CountryCodePicker countCodePicker;
    EditText edPhone, edOtp,edEmail;
    FragmentActivity mActivity;
    FirebaseAuth firebaseAuth;
    private boolean isEmail;
    int screenStatus = 0;
    ImageView imgBack;
    Button btnDone;
    User user;
// screenStatus =0 for send opt
// screenStatus =1 for verified opt
    public EmailAndPhoneFragment() {
        // Required empty public constructor
    }


    public static EmailAndPhoneFragment newInstance(User data) {

        EmailAndPhoneFragment fragment = new EmailAndPhoneFragment();
        Bundle args = new Bundle();
        args.putSerializable(Constants.ARG_PARAM1, data);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            user = (User) getArguments().getSerializable(Constants.ARG_PARAM1);
        }

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_email_and_phone, container, false);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        mActivity = getActivity();
        Utils.showLoger(TAG);
        intiViews(view);
        initClickListener();

    }

    private void intiViews(View view) {
        firebaseAuth = FirebaseAuth.getInstance();
        edOtp = view.findViewById(R.id.edOtp);
        edEmail = view.findViewById(R.id.edEmail);
        imgBack = view.findViewById(R.id.imgBack);
        btnDone = view.findViewById(R.id.btnDone);
        edPhone = view.findViewById(R.id.edPhone);
        btnPhone = view.findViewById(R.id.btnPhone);
        btnEmail = view.findViewById(R.id.btnEmail);
        layoutOtp = view.findViewById(R.id.layoutshowotp);
        layoutEmail = view.findViewById(R.id.layoutEmail);
        screenTitle = view.findViewById(R.id.screenTitle);
        // btnResend = view.findViewById(R.id.btnResend);
        countCodePicker = view.findViewById(R.id.countCodePicker);
        txtErrorMessage = view.findViewById(R.id.txtErrorMessage);
        layoutPhoneNumber = view.findViewById(R.id.layoutPhoneNumber);
        setPhoneButtonProperty();

    }

    private void initClickListener() {
        btnEmail.setOnClickListener(this);
        btnPhone.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        btnDone.setOnClickListener(this);

        edPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_blue);
                    btnDone.setEnabled(true);
                    txtErrorMessage.setVisibility(View.GONE);

                } else {
                    txtErrorMessage.setVisibility(View.VISIBLE);
                    txtErrorMessage.setText("Not valid phone number formate");
                    btnDone.setBackgroundResource(R.drawable.app_button_round_disable);
                    btnDone.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        edEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if (Utils.isValidEmail(edEmail)) {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_blue);
                    btnDone.setEnabled(true);
                    txtErrorMessage.setVisibility(View.GONE);
                } else {
                    txtErrorMessage.setVisibility(View.VISIBLE);
                    txtErrorMessage.setText("Not valid email formate");
                    btnDone.setBackgroundResource(R.drawable.app_button_round_disable);
                    btnDone.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        edOtp.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (edOtp.getText().toString().length() > 5) {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_blue);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        countCodePicker.setOnCountryChangeListener(selectedCountry -> {
            Toast.makeText(getActivity(), "Updated " + selectedCountry.getPhoneCode(), Toast.LENGTH_SHORT).show();
            Utils.showLoger("countCodePicker : " + selectedCountry.getPhoneCode());
            countrycode = "+" + selectedCountry.getPhoneCode();
        });


    }

    @Override
    protected void populateData() {

    }

    @Override
    protected void loadData() {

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
            case R.id.btnDone:
                if (!isEmail){
                    if (edPhone.getText().toString().isEmpty()) {
                        edPhone.setError("Phone number missing");
                        return;
                    }
                    if (screenStatus == 0) {
                        phoneNum = countrycode + edPhone.getText().toString().trim();
                        Utils.showLoger(TAG + "phoneNum  " + phoneNum);
                        if (phoneNum.length() >= 10) {
                            if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
                                checkNumberOrEmailFromAPi(isEmail,phoneNum);
                            } else {
                                Utils.showToast(mActivity, "Not Valid Number");
                            }
                        } else {
                            Utils.showToast(mActivity, "Not Valid Number");
                        }
                    }
                    if (screenStatus == 1) {
                        if (edOtp.getText().toString().length() > 5) {
                            checkOtpThroughApi(edOtp.getText().toString().trim());
                        }
                    }
                }else {
                    if (edEmail.getText().toString().isEmpty()) {
                        edEmail.setError("Email missing");
                        return;
                    }
                    if (screenStatus == 0) {
                        if (Utils.isValidEmail(edEmail)) {
                            checkNumberOrEmailFromAPi(isEmail, edEmail.getText().toString());
                        } else {
                            Utils.showToast(mActivity, "Not Valid Email");
                        }
                    }
                    if (screenStatus == 1) {
                        if (edOtp.getText().toString().length() > 5) {
                            checkOtpThroughApi(edOtp.getText().toString().trim());
                        }

                    }
                }

                break;
            case R.id.imgBack:
                mActivity.onBackPressed();
                break;

        }
    }


    private void checkNumberOrEmailFromAPi(boolean isEmail, String value) {
        showProgressDialog(true);
        btnDone.setEnabled(false);
        try {
            UsersHandler.setUserProfile(response -> {
                showProgressDialog(false);
                btnDone.setEnabled(true);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {

                    screenStatus = 1;
                    btnDone.setBackgroundResource(R.drawable.app_button_round_disable);
                    btnDone.setText("verify");
                    edOtp.setVisibility(View.VISIBLE);
                    layoutOtp.setVisibility(View.VISIBLE);
                } else {

                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, response.getMessage());
                    } else {
                        Utils.showToast(mActivity,  Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", user.getId());
            String url ="";

            if (isEmail){
                object.put("email", value);
                url =AppURL.CHECK_EAIL;
            }else {
                object.put("phone", value);
                url =AppURL.CHECK_PHONENUMBER;
            }

            object.put("device_id", Utils.getDiviceId(mActivity));
            object.put("device_type", 1);
            UsersHandler.UserProfile(mActivity, Request.Method.POST, url, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    private void setPhoneButtonProperty() {
        txtErrorMessage.setVisibility(View.GONE);
        isEmail = false;
        btnPhone.setBackgroundResource(R.drawable.left_round__darker_bg);
        btnEmail.setBackgroundResource(R.drawable.email_inactive_round_bg);
        btnPhone.setTextColor(Utils.getColor(mActivity, R.color.colorWhite));
        btnEmail.setTextColor(Utils.getColor(mActivity, R.color.colorBlack));
        layoutPhoneNumber.setVisibility(View.VISIBLE);
        layoutEmail.setVisibility(View.GONE);
        screenTitle.setText("Enter your phone number");
        btnDone.setBackgroundResource(R.drawable.app_button_round_disable);

    }


    private void setEmailButtonProperty() {
        isEmail = true;
        txtErrorMessage.setVisibility(View.GONE);
        btnEmail.setBackgroundResource(R.drawable.right_round_darker_bg);
        btnPhone.setBackgroundResource(R.drawable.left_round_white_bg);
        btnEmail.setTextColor(Utils.getColor(mActivity, R.color.colorWhite));
        btnPhone.setTextColor(Utils.getColor(mActivity, R.color.colorBlack));
        layoutPhoneNumber.setVisibility(View.GONE);
        layoutEmail.setVisibility(View.VISIBLE);
        screenTitle.setText("Enter your email address");
        btnDone.setBackgroundResource(R.drawable.app_button_round_disable);


    }

    @Override
    protected void fragmentBackPressed() {
        mActivity.onBackPressed();
    }


    private void checkOtpThroughApi(String otp) {
        showProgressDialog(true);
        try {
            UsersHandler.setUserProfile(response -> {
                showProgressDialog(false);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getData() != null) {
                        Utils.switchToFragmentUsingAnimation(mActivity, DOBFragment.newInstance(response.getData(), isEmail), true, "", true);
                    }
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, response.getMessage());
                    } else {
                        Utils.showToast(mActivity, Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("user_id", user.getId());
            object.put("otp", otp);
            object.put("device_id", Utils.getDiviceId(mActivity));
            object.put("device_type", 1);
            UsersHandler.UserProfile(mActivity, Request.Method.POST, AppURL.CHECK_OTP, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }
}