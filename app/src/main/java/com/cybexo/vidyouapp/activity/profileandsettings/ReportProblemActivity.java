package com.cybexo.vidyouapp.activity.profileandsettings;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.utils.Utils;

public class ReportProblemActivity extends AppCompatActivity implements View.OnClickListener {

    TextView titleText;
    private String TAG = "Report Problem";
    String titleString = "Feedback and Help";
    LinearLayout view_delete_video,view_number_already,view_insta,
            view_messagingNotAvailabale,view_growAccount,view_suggestion,view_profile,
            view_video,view_Follow,view_notification,view_crashing;
    ImageView imgBack,imgReportProblem;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_problem);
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
        imgBack =findViewById(R.id.imgBack);
        view_delete_video = findViewById(R.id.view_delete_video);
        view_growAccount = findViewById(R.id.view_grow);
        view_insta = findViewById(R.id.view_insta);
        view_messagingNotAvailabale = findViewById(R.id.view_messaging);
        view_number_already = findViewById(R.id.view_already_registed);
        view_crashing=findViewById(R.id.view_crashing);
        view_notification =findViewById(R.id.view_notification);
        view_Follow =findViewById(R.id.view_Follow);
        view_video = findViewById(R.id.view_video);
        view_profile = findViewById(R.id.view_profile);
        view_suggestion = findViewById(R.id.view_suggestion);
        imgReportProblem = findViewById(R.id.imgComplain);
        titleText.setText(titleString);

    }


    private void initClicklisteners() {
        imgBack.setOnClickListener(this);
        view_number_already.setOnClickListener(this);
        view_messagingNotAvailabale.setOnClickListener(this);
        view_insta.setOnClickListener(this);
        view_growAccount.setOnClickListener(this);
        view_delete_video.setOnClickListener(this);
        view_crashing.setOnClickListener(this::onClick);
        view_Follow.setOnClickListener(this::onClick);
        view_video.setOnClickListener(this::onClick);
        view_profile.setOnClickListener(this::onClick);
        view_suggestion.setOnClickListener(this::onClick);
        view_notification.setOnClickListener(this::onClick);
        imgReportProblem.setOnClickListener(this::onClick);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                Utils.showLoger("imgBack");
                finish();
                break;
                case R.id.imgComplain:
                Utils.showLoger("opening complain form");
                    startActivity(new Intent(this, ComplaintActivity.class));
                break;
            case R.id.view_already_registed:
                Utils.showLoger("account already registed");
                break;
            case R.id.view_delete_video:
                Utils.showLoger("deleted video");
                break;
            case R.id.view_grow:
                Utils.showLoger("Account grow");
                break;
            case R.id.view_insta:
                Utils.showLoger("Insatagram account");
                break;
            case R.id.view_notification:
                Utils.showLoger("Notification issue");
                break;
            case R.id.view_messaging:
                Utils.showLoger("Messaging issue");
                break;
            case R.id.view_find:
                Utils.showLoger("find");
                break;
            case R.id.view_profile:
                Utils.showLoger("view profile");
                break;
            case R.id.view_suggestion:
                Utils.showLoger("view suggestion");
                break;
            case R.id.view_Follow:
                Utils.showLoger("view Follow");
                break;
            case R.id.view_crashing:
                Utils.showLoger("view crashing");
                break;
            case R.id.view_video:
                Utils.showLoger("view video");
                break;
        }
    }

}