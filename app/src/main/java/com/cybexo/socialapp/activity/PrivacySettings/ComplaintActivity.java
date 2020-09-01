package com.cybexo.socialapp.activity.PrivacySettings;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.common.BaseActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

public class ComplaintActivity extends BaseActivity implements View.OnClickListener {

    TextView titleText;
    String titleString = "Complaints";
    ImageView imgBack;
    Button btnComplaint;
    EditText edComplaint;
    private String TAG = "ComplaintActivity";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fill_complain);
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
        imgBack = findViewById(R.id.imgBack);
        btnComplaint = findViewById(R.id.btnComplaint);
        edComplaint = findViewById(R.id.edComplaint);
        titleText.setText(titleString);
    }

    private void initClicklisteners() {
        imgBack.setOnClickListener(this);
        btnComplaint.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                Utils.showLoger("imgBack");
                finish();
                break;

            case R.id.btnComplaint:
                Utils.showLoger("btnComplaint");
                checkData();
                break;

        }
    }

    private void checkData() {
        Utils.showLoger("checkData");
        String complaint = edComplaint.getText().toString().trim();
        int Complaintlength = complaint.length();

        if (complaint.isEmpty()) {
            Toast.makeText(this, "Please Enter Complaint ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (Complaintlength < 250) {
            registerComplaint(complaint);
        } else {
            Utils.showToast(getApplicationContext(), Complaintlength + "Please reduce the size of complaint");
        }

    }


    private void registerComplaint(String complaint) {
        try {
            CommonApiHandler.setCommonResponse(response -> {
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    Utils.showToast(ComplaintActivity.this, "Success " + response.getMessage());
                    finish();
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(ComplaintActivity.this, " " + response.getMessage());
                    } else {
                        Utils.showToast(ComplaintActivity.this, "Error " + Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("complaint_description", complaint);
            CommonApiHandler.commonResponse(ComplaintActivity.this, object, AppURL.SUBMIT_FEEDBACK_COMPLAINTS, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}