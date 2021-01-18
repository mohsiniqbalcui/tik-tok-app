package com.cybexo.vidyouapp.activity.profileandsettings;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;

import com.android.volley.Request;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.SplashActivity;
import com.cybexo.vidyouapp.activity.auth.LoginActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.handler.CommonApiHandler;
import com.cybexo.vidyouapp.utils.Utils;
import com.google.firebase.auth.FirebaseAuth;

import org.json.JSONException;
import org.json.JSONObject;

public class PrivacySettingActivity extends AppCompatActivity implements View.OnClickListener {
    TextView titleText, txtVersionName;
    ImageView imgBack;
    String titleString = "Setting and Privacy";
    int click = 0;
//    ProfileShareDialog shareDialog;

    LinearLayout view_MyAccount, view_balance, view_shareProfile, view_Language, view_reportProbolem,
            view_termsCondiations, view_SafteyCenter;
    LinearLayout view_privacyPolicy, view_copyrightPolicy, view_freeupSpace, view_logout;
    private String TAG = "Privacy Setting ";
    private FragmentActivity mActivity;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privacy_setting);
        initUI();
    }


    private void initUI() {
        mActivity = this;
        Utils.showLoger(TAG);
        initView();
        initClicklisteners();
        getApplicationVersionName();
    }

    private void getApplicationVersionName() {
        try {
            PackageInfo pInfo = this.getPackageManager().getPackageInfo(this.getPackageName(), 0);
            String version = pInfo.versionName;
            txtVersionName.setText("Version " + version);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void initView() {
        Utils.showLoger(TAG);
        titleText = findViewById(R.id.txtPageTitle);
        imgBack = findViewById(R.id.imgBack);
        titleText.setText(titleString);
        view_MyAccount = findViewById(R.id.layout_MyAccount);
        view_balance = findViewById(R.id.layout_balance);
        view_shareProfile = findViewById(R.id.layout_share_profile);
        txtVersionName = findViewById(R.id.txtVersionName);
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
        imgBack.setOnClickListener(this);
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
    public void onResume() {
        super.onResume();
        view_MyAccount.setClickable(true);
        view_balance.setClickable(true);
        view_shareProfile.setClickable(true);
        view_Language.setClickable(true);
        view_reportProbolem.setClickable(true);
        view_termsCondiations.setClickable(true);
        view_SafteyCenter.setClickable(true);
        view_privacyPolicy.setClickable(true);
        view_copyrightPolicy.setClickable(true);
        view_freeupSpace.setClickable(true);
        view_logout.setClickable(true);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.layout_MyAccount:
                startActivity(new Intent(PrivacySettingActivity.this, ManageMyAccountActivity.class));
                view_MyAccount.setClickable(false);
                break;

            case R.id.layout_balance:
                startActivity(new Intent(PrivacySettingActivity.this, AppBalanceActivity.class));
                view_balance.setClickable(false);
                break;

            case R.id.layout_share_profile:
                view_shareProfile.setClickable(false);
                calldialog();
                /*wait 3 sec to renable the dialogue*/
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    public void run() {
                        view_shareProfile.setClickable(true);
                    }
                }, 1000);
                break;

            case R.id.layout_change_language:
                startActivity(new Intent(PrivacySettingActivity.this, ChangeAppLanguage.class));
                view_Language.setClickable(false);
                break;

            case R.id.layout_report_problem:
                startActivity(new Intent(PrivacySettingActivity.this, ComplaintActivity.class));
                view_reportProbolem.setClickable(false);
                break;

            case R.id.layout_terms_conditions:
                intent = new Intent(this, CommonWebViewActivity.class);
                intent.putExtra(getString(R.string.link), "https://cybexo.com/terms-and-conditions/");
                intent.putExtra(getString(R.string.title), "Terms And Condition");
                startActivity(intent);
                view_termsCondiations.setClickable(false);
                break;

            case R.id.layout_privacy_policy:
                intent = new Intent(this, CommonWebViewActivity.class);
                intent.putExtra(getString(R.string.link), "https://cybexo.com/privacy-policy/");
                intent.putExtra(getString(R.string.title), "Privacy Policy");
                startActivity(intent);
                view_privacyPolicy.setClickable(false);
                break;

            case R.id.layout_safty_center:
                intent = new Intent(this, CommonWebViewActivity.class);
                intent.putExtra(getString(R.string.link), "https://cybexo.com/");
                intent.putExtra(getString(R.string.title), "Safety Center");
                startActivity(intent);
                view_SafteyCenter.setClickable(false);
                break;

            case R.id.layout_copyright_policy:
                intent = new Intent(this, CommonWebViewActivity.class);
                intent.putExtra(getString(R.string.link), "https://cybexo.com/privacy-policy/");
                intent.putExtra(getString(R.string.title), "Copy Right");
                startActivity(intent);
                view_copyrightPolicy.setClickable(false);
                break;

            case R.id.layout_FreeSpace:
                Utils.clearAppCache(PrivacySettingActivity.this);
                Utils.showToast(this, "Cache cleared");
                view_freeupSpace.setClickable(false);
                break;

            case R.id.layout_logout:
                logoutUser();
                break;

            case R.id.imgBack:
                finish();
                break;
        }
    }

    private void logoutUser() {
        logout_user_from_server();

    }

    private void calldialog() {
        Utils.showLoger(TAG);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                showShareDialog();
            }
        }, 1);


    }

    private void showShareDialog() {
//         shareDialog = new ProfileShareDialog(this);
//        Window window = shareDialog.getWindow();
//        WindowManager.LayoutParams wlp = window.getAttributes();
//        shareDialog.setCanceledOnTouchOutside(false);
//        wlp.gravity = Gravity.BOTTOM;
//        wlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
//        window.setAttributes(wlp);
//        window.setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
//        shareDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
//        shareDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
//        shareDialog.show();
    }

    private void logout_user_from_server() {
            CommonApiHandler.setCommonResponse(response -> {

                Utils.showToast(PrivacySettingActivity.this, "LOGOUT");
                FirebaseAuth.getInstance().signOut();
                Utils.clearAppCache(PrivacySettingActivity.this);
                Intent i = new Intent(PrivacySettingActivity.this, LoginActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);

            });
            CommonApiHandler.commonResponse(this, new JSONObject(), AppURL.LOG_OUT, Request.Method.POST);
    }
}