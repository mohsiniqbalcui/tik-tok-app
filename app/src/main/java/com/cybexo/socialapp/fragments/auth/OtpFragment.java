package com.cybexo.socialapp.fragments.auth;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;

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
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;

import org.json.JSONException;
import org.json.JSONObject;


public class OtpFragment extends BaseFragment implements View.OnClickListener {
    FragmentActivity mActivity;
    private String TAG = " OtpFragment ";
    ImageView imgDone, imgBack;
    EditText edOPT;
    User user;
    boolean isEmail;
    String mVerificationId;
    FirebaseAuth mAuth;


    public OtpFragment() {
    }


    public static OtpFragment newInstance(User user, boolean isEmail, String mVerificationId) {
        OtpFragment fragment = new OtpFragment();
        Bundle args = new Bundle();
        args.putSerializable(Constants.ARG_PARAM1, user);
        args.putBoolean(Constants.ARG_PARAM2, isEmail);
        args.putString(Constants.ARG_PARAM3, mVerificationId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            user = (User) getArguments().getSerializable(Constants.ARG_PARAM1);
            isEmail = getArguments().getBoolean(Constants.ARG_PARAM2);
            mVerificationId = getArguments().getString(Constants.ARG_PARAM3);
        }
    }

    @Override
    protected void fragmentBackPressed() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_otp, container, false);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        mActivity = getActivity();
        Utils.showLoger(TAG);
        Utils.showLoger(TAG + "isEmail : " + isEmail);
        imgDone = view.findViewById(R.id.imgDone);
        edOPT = view.findViewById(R.id.edOPT);
        imgBack = view.findViewById(R.id.imgBack);
        initClickListener();
    }

    private void initClickListener() {
        imgDone.setOnClickListener(this);
        imgBack.setOnClickListener(this);

        edOPT.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if (edOPT.getText().toString().length() > 3) {
                    imgDone.setImageResource(R.drawable.ic_tick);
                    imgDone.setEnabled(true);
                } else {
                    imgDone.setImageResource(R.drawable.ic_tick_gray);
                    imgDone.setEnabled(true);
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
            case R.id.imgDone:
                if (isEmail) {
                    checkOtpThroughApi(edOPT.getText().toString().trim());
                } else {
                    verifyCode(edOPT.getText().toString().trim());
                }
//                Utils.switchToFragmentUsingAnimation(mActivity, DOBFragment.newInstance(username, isEmail, email_or_number, edOPT.getText().toString().trim()), true, "", true);
                break;
            case R.id.imgBack:
                mActivity.onBackPressed();
                break;
        }
    }
    private void verifyCode(String code) {
        try {
            PhoneAuthCredential credential = PhoneAuthProvider.getCredential(mVerificationId, code);
            signInWithPhoneAuthCredential(credential);
        }catch (Exception e){
            Utils.showLoger( "Verification Code is wrong");
        }

    }


    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(mActivity, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Utils.switchToFragmentUsingAnimation(mActivity, DOBFragment.newInstance(user, isEmail), true, "", true);
                        } else {
                            if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                                // The verification code entered was invalid
                                Utils.showLoger( task.getException().getMessage());
                            }
                        }
                    }
                });
    }

    @Override
    protected void populateData() {

    }

    @Override
    protected void loadData() {

    }

    private void checkOtpThroughApi(String otp) {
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
                            Utils.switchToFragmentUsingAnimation(mActivity, DOBFragment.newInstance(response.getData(), isEmail), true, "", true);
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