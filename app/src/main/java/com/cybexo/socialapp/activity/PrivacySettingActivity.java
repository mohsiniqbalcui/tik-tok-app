package com.cybexo.socialapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.auth.AuthActivity;
import com.cybexo.socialapp.activity.auth.SignUpActivity;
import com.cybexo.socialapp.dialog.ProfileShareDialog;

import com.cybexo.socialapp.utils.Utils;
import com.google.firebase.auth.FirebaseAuth;

public class PrivacySettingActivity extends AppCompatActivity implements View.OnClickListener {
    private String TAG = " Privacy_setting ";
    private FragmentActivity mActivity;
    TextView titleText;
    String titleString="Privacy And Setting";
    //these are the views that are on the linear layout n privancy screen
    LinearLayout view_MyAccount,view_balance,view_shareProfile,view_Language,view_reportProbolem, view_termsCondiations, view_SafteyCenter;
           LinearLayout view_privacyPolicy,view_copyrightPolicy, view_freeupSpace, view_logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privacy_setting);
        //getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
      //  getActionBar().hide();
        initUI();
    }


    private void initUI() {
        mActivity =this;
        Utils.showLoger(TAG);
        initView();
        initClicklisteners();
    }

    private void initView() {
        Utils.showLoger(TAG);
        titleText.setText(titleString);
        titleText = findViewById(R.id.txtPageTitle);
        view_MyAccount = findViewById(R.id.layout_MyAccount);
        view_balance = findViewById(R.id.layout_balance);
        view_shareProfile = findViewById(R.id.layout_share_profile);
        view_Language = findViewById(R.id.layout_change_language);
        view_reportProbolem = findViewById(R.id.layout_report_problem);
        view_termsCondiations = findViewById(R.id.layout_terms_conditions);
        view_SafteyCenter = findViewById(R.id.layout_safty_center);
        view_privacyPolicy = findViewById(R.id.layout_privacy_policy);
        view_copyrightPolicy = findViewById(R.id.layout_copyright_policy);
        view_freeupSpace = findViewById(R.id.layout_FreeSpace);
        view_logout = findViewById(R.id.layout_logout);
        initClicklisteners();
    }

    private void initClicklisteners() {

        view_MyAccount.setOnClickListener(this);
        view_balance.setOnClickListener(this);
        view_shareProfile.setOnClickListener(this);
        view_Language.setOnClickListener(this);
        view_reportProbolem.setOnClickListener(this);
        view_termsCondiations.setOnClickListener(this);
        view_SafteyCenter.setOnClickListener(this);
        view_privacyPolicy.setOnClickListener(this);
        view_copyrightPolicy.setOnClickListener(this);
        view_freeupSpace.setOnClickListener(this);
        view_logout.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.layout_MyAccount:
                startActivity(new Intent(PrivacySettingActivity.this, ManageMyAccountActivity.class));
                break;

            case R.id.layout_balance:
                startActivity(new Intent( PrivacySettingActivity.this, AppBalanceActivity.class));
                break;

            case R.id.layout_share_profile:
                calldialog();
                break;

            case R.id.layout_change_language:
                 startActivity(new Intent( PrivacySettingActivity.this, SignUpActivity.class));
                break;

            case R.id.layout_report_problem:
                 startActivity(new Intent( PrivacySettingActivity.this, SignUpActivity.class));
                break;

            case R.id.layout_terms_conditions:
                 startActivity(new Intent( PrivacySettingActivity.this, SignUpActivity.class));
                break;

            case R.id.layout_privacy_policy:
                //todo layout_privacy_policy

                startActivity(new Intent( PrivacySettingActivity.this, SignUpActivity.class));
                break;

            case R.id.layout_safty_center:
                 startActivity(new Intent( PrivacySettingActivity.this, SignUpActivity.class));
                break;


            case R.id.layout_copyright_policy:
                //todo layout_copyright_policy

                startActivity(new Intent( PrivacySettingActivity.this, SignUpActivity.class));
                break;
            case R.id.layout_FreeSpace:
                Utils.clearAppCache(PrivacySettingActivity.this);
                break;
            case R.id.layout_logout:
                logoutUser();
                break;

        }
    }

    private void logoutUser() {
        Utils.clearAppCache(PrivacySettingActivity.this);
        Utils.showToast(PrivacySettingActivity.this,"LOGOUT");
        FirebaseAuth.getInstance().signOut();
        startActivity(new Intent(PrivacySettingActivity.this, AuthActivity.class));
        finish();
    }

    private void calldialog() {
        Utils.showLoger(TAG);
        // Todo remove delay when functionality implemented
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                showShareDialog();
            }
        }, 100);

    }

    private void showShareDialog() {
        ProfileShareDialog shareDialog = new ProfileShareDialog(this);
        Window window = shareDialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        shareDialog.setCanceledOnTouchOutside(false);
        wlp.gravity = Gravity.BOTTOM;
        wlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        window.setAttributes(wlp);
        window.setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
        shareDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        shareDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        shareDialog.show();
    }


}