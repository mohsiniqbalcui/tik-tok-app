package com.cybexo.socialapp.activity.PrivacySettings;


import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.common.BaseActivity;
import com.cybexo.socialapp.utils.Utils;


public class ManageMyAccountActivity extends BaseActivity implements View.OnClickListener {

    TextView titleText;
    private String TAG = " ManageMyAccountActivity ";
    String titleString = "My Account";
    ImageView imgBack;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_my_account);
        initUI();
    }


    private void initUI() {
        Utils.showLoger(TAG);
        initView();
        initClicklisteners();
    }

    private void initView() {
        Utils.showLoger(TAG);
        titleText = findViewById(R.id.txtPageTitle);
        titleText.setText(titleString);
        imgBack =findViewById(R.id.imgBack);
    }

    private void initClicklisteners() {
        imgBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                Utils.showLoger("imgBack");
                finish();
                break;

        }
    }
}