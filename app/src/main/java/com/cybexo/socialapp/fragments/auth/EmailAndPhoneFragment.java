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
import android.widget.TextView;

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

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.TimeUnit;

public class EmailAndPhoneFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " EmailAndPhoneFragment ";
    TextView btnEmail, btnPhone, label, screenTitle, txtOtpLable;
    String mVerificationId = "", userFirebaseID = "";
    EditText edEmail, edPhone, edOtp;
    FragmentActivity mActivity;
    ImageView imgBack, imgDone;
    FirebaseAuth firebaseAuth;
    private boolean isEmail;
    Button btnResend;
    int screenStatus = 0;
    User user;
// test
//jhgjh
    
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
        label = view.findViewById(R.id.label);
        edOtp = view.findViewById(R.id.edOtp);
        imgBack = view.findViewById(R.id.imgBack);
        imgDone = view.findViewById(R.id.imgDone);
        edEmail = view.findViewById(R.id.edEmail);
        edPhone = view.findViewById(R.id.edPhone);
        btnPhone = view.findViewById(R.id.btnPhone);
        btnEmail = view.findViewById(R.id.btnEmail);
        screenTitle = view.findViewById(R.id.screenTitle);
        txtOtpLable = view.findViewById(R.id.txtOtpLable);
        btnResend = view.findViewById(R.id.btnResend);
        setPhoneButtonProperty();
        firebaseAuth = FirebaseAuth.getInstance();
    }

    private void initClickListener() {
        btnEmail.setOnClickListener(this);
        btnPhone.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        imgDone.setOnClickListener(this);
        btnResend.setOnClickListener(this);
        edEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (Utils.isValidEmail(edEmail)) {
                    imgDone.setImageResource(R.drawable.ic_tick);
                } else {
                    imgDone.setImageResource(R.drawable.ic_tick_gray);
                }
            }
            @Override
            public void afterTextChanged(Editable s) {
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
                if (screenStatus == 0) {
                    if (PhoneNumberUtils.isGlobalPhoneNumber(edPhone.getText().toString())) {
                        checkNumberFromAPi(edPhone.getText().toString());
                    } else {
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
            case R.id.btnResend:
                sendOtpFromFirebase();
                break;
        }
    }

    private void checkNumberFromAPi(String number) {
        showProgressDialog(true);
        imgDone.setEnabled(false);
        try {
            UsersHandler.setUserProfile(response -> {
                showProgressDialog(false);
                imgDone.setEnabled(true);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    sendOtpFromFirebase();
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", user.getId());
            object.put("phone", number);
            object.put("device_id", Utils.getDiviceId(mActivity));
            object.put("device_type", 1);
            UsersHandler.UserProfile(mActivity, Request.Method.POST, AppURL.CHECK_PHONENUMBER, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        firebaseAuth.signInWithCredential(credential)
                .addOnCompleteListener(mActivity, task -> {
                    if (task.isSuccessful()) {
                        Utils.showLoger(TAG + "signInWithCredential: success");
                        FirebaseUser firebaseUser = task.getResult().getUser();
                        Utils.showLoger("FirebaseUser   " + firebaseUser.getUid());
                        userFirebaseID = firebaseUser.getUid();
                        Utils.showLoger("userFirebaseID   " + userFirebaseID);
                        edOtp.setEnabled(false);
                        edPhone.setEnabled(false);
                        screenStatus = 2;
                        btnResend.setClickable(false);
                        btnResend.setVisibility(View.INVISIBLE);
                        user.setUser_firebase_id(userFirebaseID);
                        user.setPhone(edPhone.getText().toString());
                        Utils.switchToFragmentUsingAnimation(mActivity, DOBFragment.newInstance(user, isEmail), true, "", true);

                    } else {

                        Utils.showLoger(TAG + "signInWithCredential:failure " + task.getException());
                        if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                            Utils.showToast(mActivity, task.getException().getMessage());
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
        edEmail.setVisibility(View.GONE);
        label.setText(R.string.phone_lable);
        screenTitle.setText("Enter your phone number");
        edPhone.setText("");
        edEmail.setText("");
        imgDone.setBackgroundResource(R.drawable.ic_tick_gray);

    }


    private void setEmailButtonProperty() {
        isEmail = true;
        btnEmail.setBackgroundResource(R.drawable.email_active_round_bg);
        btnPhone.setBackgroundResource(R.drawable.phone_inactive_round_bg);
        btnEmail.setTextColor(Utils.getColor(mActivity, R.color.colorWhite));
        btnPhone.setTextColor(Utils.getColor(mActivity, R.color.colorBlack));
        edPhone.setVisibility(View.GONE);
        edEmail.setVisibility(View.VISIBLE);
        label.setText(R.string.email_lable);
        screenTitle.setText("Enter your Email Address");
        edPhone.setText("");
        edEmail.setText("");
        imgDone.setBackgroundResource(R.drawable.ic_tick_gray);


    }

    private void sendEmailForOpt(String userEmail) {
        showProgressDialog(true);
        imgDone.setEnabled(false);
        try {
            UsersHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse response) {
                    showProgressDialog(false);
                    imgDone.setEnabled(true);
                    if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        if (response.getData() != null) {
                            Utils.switchToFragmentUsingAnimation(mActivity, OtpFragment.newInstance(response.getData(), isEmail, mVerificationId), true, "", true);
                        }
                    } else {
                        if (response.getMessage() != null) {
                            Utils.showToast(mActivity, "Error " + response.getMessage());
                        } else {
                            Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("id", user.getId());
            object.put("email", userEmail);
            object.put("device_id", Utils.getDiviceId(mActivity));
            object.put("device_type", 1);
            UsersHandler.UserProfile(mActivity, Request.Method.POST, AppURL.SEND_EMAIL_FOR_OPT, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }


    }

    private void sendOtpFromFirebase() {
        String phoneNum = edPhone.getText().toString();
        PhoneAuthProvider.getInstance().verifyPhoneNumber(
                phoneNum, 30L /*timeout*/, TimeUnit.SECONDS,
                mActivity, new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                    @Override
                    public void onCodeSent(String mverificationId,
                                           PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                        mVerificationId = mverificationId;
                        Utils.showLoger("mVerificationId  " + mVerificationId);
                        screenStatus = 1;
                        btnResend.setClickable(false);
                        btnResend.setVisibility(View.INVISIBLE);
                        txtOtpLable.setVisibility(View.VISIBLE);
                        edOtp.setVisibility(View.VISIBLE);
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
                        Utils.showToast(mActivity, e.getMessage());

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
                mActivity,
                new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(PhoneAuthCredential credential) {
                        Utils.showLoger("onVerificationCompleted .... ");

                        signInWithPhoneAuthCredential(credential);
                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {

                    }
                });
    }

    @Override
    protected void fragmentBackPressed() {
        mActivity.onBackPressed();

    }
}