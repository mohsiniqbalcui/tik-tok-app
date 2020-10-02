package com.cybexo.socialapp.fragments.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.UserResponseListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;


public class PasswordFragment extends BaseFragment implements View.OnClickListener {
    FragmentActivity mActivity;
    private String TAG = " PasswordFragment ";
    ImageView  imgBack;
    Button btnDone;
    EditText edPassword,edConfirmPassword;
    TextView txtPasswordStrength,screenTitle;
    boolean isEmail;
    User user;
    CheckBox passwordHider;
    CheckBox passwordHider1;

    public PasswordFragment() {

    }


    public static PasswordFragment newInstance(User user, boolean isEmail) {
        PasswordFragment fragment = new PasswordFragment();
        Bundle args = new Bundle();
        args.putSerializable(Constants.ARG_PARAM1, user);
        args.putBoolean(Constants.ARG_PARAM2, isEmail);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            user = (User) getArguments().getSerializable(Constants.ARG_PARAM1);
            isEmail = getArguments().getBoolean(Constants.ARG_PARAM2);
        }

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_password, container, false);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        mActivity = getActivity();
        Utils.showLoger(TAG + "isEmail : " + isEmail);
        btnDone = view.findViewById(R.id.btnDone);
        imgBack = view.findViewById(R.id.imgBack);
        edPassword = view.findViewById(R.id.edPassword);
        edConfirmPassword = view.findViewById(R.id.edConfirmPassword);
        txtPasswordStrength = view.findViewById(R.id.txtPasswordStrength);
        passwordHider= view.findViewById(R.id.password_hider);
        passwordHider1= view.findViewById(R.id.password_hider1);
        screenTitle= view.findViewById(R.id.screenTitle);
        screenTitle.setText("Enter Your Password");
        initClickListener();


    }

    private void initClickListener() {
        btnDone.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        edPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (edPassword.getText().toString().length() == 0) {
                    txtPasswordStrength.setText(getString(R.string.password_enter_label));
                    btnDone.setEnabled(false);
                } else if (edPassword.getText().toString().length() > 5) {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_blue);
                    txtPasswordStrength.setText("");
                    btnDone.setEnabled(true);
                } else {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_disable);
                    txtPasswordStrength.setText(getString(R.string.Password_too_short));
                    btnDone.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        edConfirmPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (edConfirmPassword.getText().toString().length() == 0) {
                    txtPasswordStrength.setText(getString(R.string.password_enter_label));
                    btnDone.setEnabled(false);
                } else if (edPassword.getText().toString().length() > 5 && edPassword.getText().toString().length() > 5) {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_blue);
                    txtPasswordStrength.setText("");
                    btnDone.setEnabled(true);
                } else {
                    btnDone.setBackgroundResource(R.drawable.app_button_round_disable);
                    txtPasswordStrength.setText(getString(R.string.Password_too_short));
                    btnDone.setEnabled(false);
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
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnDone:
                if (edPassword.getText().toString().length() > 5) {
                    if (edPassword.getText().toString().trim().equals(edConfirmPassword.getEditableText().toString().trim())){
                        registerUser(edPassword.getText().toString().trim());
                    }else {
                        txtPasswordStrength.setText("Password not match");
                    }

                } else {
                    txtPasswordStrength.setText(getString(R.string.Password_too_short));
                }
                break;
            case R.id.imgBack:
                mActivity.onBackPressed();
                break;
        }
    }

    private void registerUser(String password) {
        Utils.showLoger(TAG + "registerUser");
        Utils.hideKeyboardFrom(mActivity);
        showProgressDialog(true);
        btnDone.setEnabled(false);
        try {
            UsersHandler.setUserProfile(new UserResponseListener() {
                @Override
                public void onUserResponseListener(User.UserResponse userResponse) {
                    showProgressDialog(false);
                    btnDone.setEnabled(true);
                    if (userResponse.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                        if (userResponse.getData() != null) {
                            if (userResponse.getData().getId() != null) {
                                Utils.showLoger("user id : " + userResponse.getData().getId());
                                Utils.showLoger("user token : " + userResponse.getData().getId());
                                Utils.storeValuesInSharedPreferences(mActivity, Constants.USERID,
                                        userResponse.getData().getId().toString());
                                Utils.storeValuesInSharedPreferences(mActivity, Constants.USERTOKEN,
                                        userResponse.getToken());
                                startActivity(new Intent(mActivity, HomeActivity.class));
                                mActivity.finish();
                            }
                        }
                    } else {
                        if (userResponse.getMessage() != null) {
                            Utils.showToast(mActivity,  userResponse.getMessage());
                        } else {
                            Utils.showToast(mActivity,  Constants.Connection_Error);
                        }
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("user_id", user.getId());
            object.put("user_firebase_id", user.getUser_firebase_id());
            object.put("date_of_birth", user.getDate_of_birth());
            object.put("password", password);

            if (isEmail){
                object.put("is_email", 1);
            }else {
                object.put("is_email", 0);
            }

            object.put("device_id", Utils.getDiviceId(mActivity));
            object.put("device_type", 1);
            UsersHandler.UserProfile(mActivity, Request.Method.POST, AppURL.USER_REGISTER, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    @Override
    protected void populateData() {

    }

    @Override
    protected void loadData() {

    }
    @Override
    protected void fragmentBackPressed() {
        mActivity.onBackPressed();
    }

}