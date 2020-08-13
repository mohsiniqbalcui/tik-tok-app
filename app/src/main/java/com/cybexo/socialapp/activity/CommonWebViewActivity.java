package com.cybexo.socialapp.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.utils.Utils;

import java.util.Objects;

public class CommonWebViewActivity extends AppCompatActivity implements View.OnClickListener {
    TextView titleText;
    WebView browser;
    private String TAG = " CommonWebViewActivity ";
    private FragmentActivity mActivity;
    Intent intent;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_web_view);
        initUI();
    }


    private void initUI() {
        mActivity = this;
        Utils.showLoger(TAG);
        initView();
        initClicklisteners();
    }

    private void initView() {
        Utils.showLoger(TAG);
        browser = (WebView) findViewById(R.id.webview);
        titleText = findViewById(R.id.txtPageTitle);
        imgBack =findViewById(R.id.imgBack);
        titleText.setText(Objects.requireNonNull(getIntent().getStringExtra(getString(R.string.title))));
        initClicklisteners();
    }

    @SuppressLint("SetJavaScriptEnabled")
    private void initClicklisteners() {
        imgBack.setOnClickListener(this);
        browser.getSettings().setLoadsImagesAutomatically(true);
        browser.getSettings().setJavaScriptEnabled(true);
        browser.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        browser.loadUrl(Objects.requireNonNull(getIntent().getStringExtra("link")));

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                finish();
                break;

        }
    }
}