package com.cybexo.socialapp.fragments.auth;

import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CheckBox;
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
import com.cybexo.socialapp.handler.UserApiHandler;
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

public class EmailAndPhoneFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " EmailAndPhoneFragment ";
    TextView btnEmail, btnPhone, screenTitle;
    String mVerificationId = "", userFirebaseID = "";
    EditText  edPhone,edOtp;
    FragmentActivity mActivity;
    ImageView imgBack, imgDone;
    FirebaseAuth firebaseAuth;
    private boolean isEmail;
    // Button btnResend;
    String countrycode = "+92";
    int screenStatus = 0;
    User user;
    String phoneNum = "";
    LinearLayout layoutOtp;

    CountryCodePicker countCodePicker;
    CheckBox passwordHider;
    CheckBox passwordHider1;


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
        edOtp = view.findViewById(R.id.edOtp);
        layoutOtp = view.findViewById(R.id.layoutshowotp);
        imgBack = view.findViewById(R.id.imgBack);
        imgDone = view.findViewById(R.id.imgDone);
        edPhone = view.findViewById(R.id.edPhone);
        btnPhone = view.findViewById(R.id.btnPhone);
        btnEmail = view.findViewById(R.id.btnEmail);
        screenTitle = view.findViewById(R.id.screenTitle);
        // btnResend = view.findViewById(R.id.btnResend);
        countCodePicker =  view.findViewById(R.id.countCodePicker);
        setPhoneButtonProperty();

        firebaseAuth = FirebaseAuth.getInstance();

    }

    private void initClickListener() {
        btnEmail.setOnClickListener(this);
        btnPhone.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        imgDone.setOnClickListener(this);
        //    btnResend.setOnClickListener(this);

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
        edOtp.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (edOtp.getText().toString().length() > 5) {
                    imgDone.setBackgroundResource(R.drawable.ic_tick_green);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        countCodePicker.setOnCountryChangeListener(new CountryCodePicker.OnCountryChangeListener() {
            @Override
            public void onCountrySelected(Country selectedCountry) {
                Utils.showLoger("countCodePicker : " + selectedCountry.getPhoneCode());
                countrycode = "+" + selectedCountry.getPhoneCode();

            }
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
            case R.id.imgDone:
                /*empty number valiation added*/
                if (edPhone.getText().toString().isEmpty()) {
                    ////  edPhone.setError("phone number missing");
                    //Utils.showToast(getContext(),"");

                    return;
                }
                if (screenStatus == 0) {

                    phoneNum = countrycode + edPhone.getText().toString().trim();
                    Utils.showLoger(TAG+"phoneNum  " + phoneNum);

                    if (phoneNum.length()>10){
                        if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString().trim())) {
                            checkNumberFromAPi(phoneNum);
                        } else {
                            Utils.showToast(mActivity, "Not Valid Number");
                        }
                    }else{
                        Utils.showToast(mActivity, "Not Valid Number");
                    }
                }
                if (screenStatus == 1) {
                    if (edOtp.getText().toString().length() > 5) {
                        verifiyCode();
                    }

                }
                break;
            case R.id.imgBack:
                mActivity.onBackPressed();
                break;

        }
    }


    private void checkNumberFromAPi(String number) {
        showProgressDialog(true);
        imgDone.setEnabled(false);
        try {
            UserApiHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse response) {
                    showProgressDialog(false);

                    if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        /*this will send otp message*/
                        imgDone.setEnabled(true);
                        imgDone.setBackgroundResource(R.drawable.ic_tick_green);

                        sendOtpFromFirebase();
                    } else {
                        //error message
                        if (response.getMessage() != null) {
                            Utils.showToast(mActivity, "check phone number " );
                        } else {
                            Utils.showToast(mActivity, " " + Constants.Connection_Error);
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", user.getId());
            object.put("phone", number);
            object.put("device_id", Utils.getDiviceId(mActivity));
            object.put("device_type", 1);
            UserApiHandler.UserProfile(mActivity, Request.Method.POST, AppURL.CHECK_PHONENUMBER, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        firebaseAuth.signInWithCredential(credential)
                .addOnCompleteListener(mActivity, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Utils.showLoger(TAG + "signInWithCredential: success");
                            FirebaseUser firebaseUser = task.getResult().getUser();
                            Utils.showLoger("FirebaseUser   " + firebaseUser.getUid());
                            userFirebaseID = firebaseUser.getUid().toString();
                            Utils.showLoger("userFirebaseID   " + userFirebaseID);
                            edOtp.setEnabled(false);
                            layoutOtp.setEnabled(false);
                            edPhone.setEnabled(false);
                            screenStatus = 2;

                            //   btnResend.setClickable(false);
                            //    btnResend.setVisibility(View.INVISIBLE);
                            user.setUser_firebase_id(userFirebaseID);
                            user.setPhone(phoneNum); // phone with code
                            Utils.switchToFragmentUsingAnimation(mActivity, DOBFragment.newInstance(user, isEmail), true, "", true);

                        } else {

                            Utils.showLoger(TAG + "signInWithCredential:failure " + task.getException());
                            if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                                Utils.showToast(mActivity, task.getException().getLocalizedMessage());
                            }
                        }
                    }
                });
    }


    private void setPhoneButtonProperty() {
        isEmail = false;
        btnPhone.setBackgroundResource(R.drawable.phone_active_round_bg);
        btnEmail.setBackgroundResource(R.drawable.email_inactive_round_bg);
        btnPhone.setTextColor(Utils.getColor(mActivity, R.color.colorWhite));
        btnEmail.setTextColor(Utils.getColor(mActivity, R.color.colorBlack));
        edPhone.setVisibility(View.VISIBLE);
        screenTitle.setText("Enter your Phone number");
        edPhone.setText("");
//        edEmail.setText("");
        imgDone.setBackgroundResource(R.drawable.ic_tick_gray);

    }


    private void setEmailButtonProperty() {
        isEmail = true;
        btnEmail.setBackgroundResource(R.drawable.email_active_round_bg);
        btnPhone.setBackgroundResource(R.drawable.phone_inactive_round_bg);
        btnEmail.setTextColor(Utils.getColor(mActivity, R.color.colorWhite));
        btnPhone.setTextColor(Utils.getColor(mActivity, R.color.colorBlack));
        edPhone.setVisibility(View.GONE);
        screenTitle.setText("Enter your Email Address");
        edPhone.setText("");
        imgDone.setBackgroundResource(R.drawable.ic_tick_gray);


    }



    private void sendOtpFromFirebase() {
        PhoneAuthProvider.getInstance().verifyPhoneNumber(
                phoneNum, 60L /*timeout*/, TimeUnit.SECONDS,
                mActivity, new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                        @Override
                        public void onCodeSent(String mverificationId,
                                PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                            mVerificationId = mverificationId;
                            Utils.showLoger("mVerificationId  " + mVerificationId);
                            screenStatus = 1;
                            imgDone.setImageResource(R.drawable.ic_tick_gray);

                            // btnResend.setClickable(false);
                            //   btnResend.setVisibility(View.INVISIBLE);
                            edOtp.setVisibility(View.VISIBLE);
                            layoutOtp.setVisibility(View.VISIBLE);
                        }

                        @Override
                        public void onVerificationCompleted(PhoneAuthCredential phoneAuthCredential) {
                            // Sign in with the credential

                            Utils.showLoger("onVerificationCompleted phoneAuthCredential  ");
                            signInWithPhoneAuthCredential(phoneAuthCredential);
                        }

                        @Override
                        public void onVerificationFailed(FirebaseException e) {
                            Utils.showLoger("onVerificationFailed  " + e.getMessage());
                            Utils.showToast(mActivity, e.getLocalizedMessage());
                       //     Utils.showToast(mActivity, "Phone is incorrect");

                        }

                });

    }


    private void verifiyCode() {
        // The test phone number and code should be whitelisted in the console.
//        String phoneNumber = edPhone.getText().toString();
        String smsCode = edOtp.getText().toString();

        firebaseAuth = FirebaseAuth.getInstance();

        FirebaseAuthSettings firebaseAuthSettings = firebaseAuth.getFirebaseAuthSettings();
        firebaseAuthSettings.setAutoRetrievedSmsCodeForPhoneNumber(phoneNum, smsCode);

        PhoneAuthProvider phoneAuthProvider = PhoneAuthProvider.getInstance();
        phoneAuthProvider.verifyPhoneNumber(
                phoneNum,
                60L,
                TimeUnit.SECONDS,
                mActivity,
                new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(PhoneAuthCredential credential) {
                        Utils.showLoger("onVerificationCompleted .... ");

                        signInWithPhoneAuthCredential(credential);
                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        Utils.showToast(mActivity, "Code is incorrect/expired");

                    }
                });
    }

    @Override
    protected void fragmentBackPressed() {
        mActivity.onBackPressed();
    }

}