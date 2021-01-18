package com.cybexo.vidyouapp.fragments.auth;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;

import com.android.volley.Request;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.fragments.BaseFragment;
import com.cybexo.vidyouapp.handler.UserHandler;
import com.cybexo.vidyouapp.model.user.User;
import com.cybexo.vidyouapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.regex.Pattern;


public class UsernameFragment extends BaseFragment implements View.OnClickListener {
    Pattern pattern = Pattern.compile("[A-Za-z0-9_]+");
    TextView txtUserNameErrorMessage,screenTitle;
    String TAG = " UsernameFragment  ";
    FragmentActivity mActivity;
    EditText edUsername;
    ImageView imgBack;
    Button btnNext;

// username my be username so it will be filterless in starting username

    public UsernameFragment() {
    }


    public static UsernameFragment newInstance() {
        UsernameFragment fragment = new UsernameFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_username, container, false);
//        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN|WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        initUI(view);
        return view;
    }

    private void initUI(View view) {
        Utils.showLoger(TAG);
        mActivity = getActivity();
        intiView(view);
        initClickListeners();
    }


    private void intiView(View view) {
        txtUserNameErrorMessage = view.findViewById(R.id.txtUserNameErrorMessage);
        edUsername = view.findViewById(R.id.edUsername);
        btnNext = view.findViewById(R.id.btnNext);
        imgBack = view.findViewById(R.id.imgBack);
        screenTitle = view.findViewById(R.id.screenTitle);
        screenTitle.setText("Enter your user name");
    }

    private void initClickListeners() {
        imgBack.setOnClickListener(this);
        btnNext.setOnClickListener(this);

        edUsername.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                edUsername.setFilters(Utils.isValidUserName()); // special character filter
                if ((pattern.matcher(edUsername.getText().toString()).matches())
                        && (edUsername.getText().toString().length() > 2)) {

                    edUsername.getText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
                    edUsername.setFilters(Utils.isValidUserName());

                    if ((edUsername.getText().toString().trim().length() > 2) && (edUsername.getText().toString().length() > 20)) {

                        edUsername.getText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
                        btnNext.setBackgroundResource(R.drawable.app_button_round_blue);

                    }
                    btnNext.setBackgroundResource(R.drawable.app_button_round_blue);
                    txtUserNameErrorMessage.setVisibility(View.GONE);
                } else {
                    txtUserNameErrorMessage.setVisibility(View.VISIBLE);
                    txtUserNameErrorMessage.setText(R.string.username_too_small);
                    btnNext.setBackgroundResource(R.drawable.app_button_round_disable);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

    }

    @Override
    protected void loadData() {

    }

    @Override
    protected void populateData() {

    }

    @Override
    protected void fragmentBackPressed() {
        mActivity.onBackPressed();
        mActivity.finish();

    }


    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.btnNext:
                if (!edUsername.getText().toString().isEmpty()) {

                    edUsername.setFilters(Utils.isValidUserName());
                    if (edUsername.getText().toString().trim().length() < 2) {
                        txtUserNameErrorMessage.setText(R.string.username_too_small);
                    }

                    if ((edUsername.getText().toString().trim().length() > 2) && (edUsername.getText().toString().trim().length() <= 20)) {
                        Utils.hideKeyboardFrom(mActivity);
                        checkUsernameAvalibale();
                    }
                } else {
                    txtUserNameErrorMessage.setText(R.string.username_required);
                }
                break;
            case R.id.imgBack:
                mActivity.finish();
                break;
        }
    }

    private void checkUsernameAvalibale() {
        showProgressDialog(true);
        btnNext.setEnabled(false);
        edUsername.setEnabled(false);
        imgBack.setEnabled(false);
        imgBack.setEnabled(false);
        try {
            UserHandler.setUserProfile(response -> {
                showProgressDialog(false);
                btnNext.setEnabled(true);
                edUsername.setEnabled(true);
                imgBack.setEnabled(true);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getData() != null) {
                        Utils.switchToFragmentUsingAnimation(mActivity,
                                EmailAndPhoneFragment.newInstance(response.getData()), true, "", true);
                    }
                } else {
                    if (response.getMessage() != null) {
                        txtUserNameErrorMessage.setVisibility(View.VISIBLE);
                        txtUserNameErrorMessage.setText(R.string.Username_already_registered);
                        txtUserNameErrorMessage.setTextColor(Utils.getColor(mActivity, R.color.red));
                        Utils.showToast(mActivity, response.getMessage());
                    } else {
                        Utils.showToast(mActivity, Constants.Connection_Error);
                    }
                }
            });
            User user = new User();
            user.setUsername(edUsername.getText().toString().trim());
            JSONObject object = new JSONObject();
            object.put("username", edUsername.getText().toString().trim());
            object.put("device_id", Utils.getDiviceId(mActivity));
            object.put("device_type", 1);
            UserHandler.UserProfile(mActivity, Request.Method.POST, AppURL.CHECK_USERNAME, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}