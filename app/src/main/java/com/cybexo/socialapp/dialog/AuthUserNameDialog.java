package com.cybexo.socialapp.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.auth.EmailAndPhoneFragment;
import com.cybexo.socialapp.handler.UsersHandler;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;


public class AuthUserNameDialog extends Dialog implements View.OnClickListener {
    TextView dialogTitle, txtLabel, btnDone, txtError;
    CommonTwoValueListener commonTwoValueListener;
    public Context mActivity;
    EditText valueEditText;
    ImageView btnClose;

    public AuthUserNameDialog(Context activity, CommonTwoValueListener listener) {
        super(activity);
        this.mActivity = activity;
        this.commonTwoValueListener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.auth_username__dialog);
        initUI();
    }

    private void initUI() {
        initView();
        intiClickListeners();
    }

    private void initView() {
        dialogTitle = findViewById(R.id.dialogTitle);
        valueEditText = findViewById(R.id.valueEditText);
        txtError = findViewById(R.id.txtError);
        btnDone = findViewById(R.id.btnDone);
        txtLabel = findViewById(R.id.txtLabel);
        btnClose = findViewById(R.id.btnClose);
    }

    private void intiClickListeners() {
        btnDone.setOnClickListener(this);
        btnClose.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnDone:
                checkUserNameData();
                break;
            case R.id.btnClose:
                dismiss();
                break;
        }
    }

    private void checkUserNameData() {

        if (!valueEditText.getText().toString().isEmpty()) {

            valueEditText.setFilters(Utils.isValidUserName());
            if (valueEditText.getText().toString().trim().length() < 4) {
                txtError.setText(R.string.username_too_small);
            }
            if ((valueEditText.getText().toString().trim().length() > 3) && (valueEditText.getText().toString().trim().length() <= 20)) {
                Utils.hideKeyboardFrom(mActivity);
//                checkUsernameAvalibale();
            }
        } else {
            txtError.setText(R.string.username_required);
        }

    }



}
