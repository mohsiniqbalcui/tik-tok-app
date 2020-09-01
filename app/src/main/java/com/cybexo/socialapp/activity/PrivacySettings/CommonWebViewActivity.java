package com.cybexo.socialapp.activity.PrivacySettings;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.common.BaseActivity;
import com.cybexo.socialapp.utils.Utils;

import java.util.Objects;

public class CommonWebViewActivity extends BaseActivity implements View.OnClickListener {
    TextView titleText;
    WebView webView;
    ImageView imgBack;
    private String TAG = " CommonWebViewActivity ";
    private FragmentActivity mActivity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_web_view);
        mActivity = this;
        initUI();
    }


    private void initUI() {

        Utils.showLoger(TAG);
        initView();
        initClicklisteners();
    }

    private void initView() {
        Utils.showLoger(TAG);
        webView = (WebView) findViewById(R.id.webview);
        titleText = findViewById(R.id.txtPageTitle);
        imgBack = findViewById(R.id.imgBack);
        titleText.setText(Objects.requireNonNull(getIntent().getStringExtra(getString(R.string.title))));
        initClicklisteners();
    }

    private void initClicklisteners() {
        imgBack.setOnClickListener(this);
        showProgressDialog(true);

        webView.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        // Enable responsive layout
        webView.getSettings().setUseWideViewPort(true);
        // Zoom out if the content width is greater than the width of the viewport
        webView.getSettings().setLoadWithOverviewMode(true);

        webView.getSettings().setLoadsImagesAutomatically(true);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setUserAgentString("Android");
        webView.loadUrl(Objects.requireNonNull(getIntent().getStringExtra("link")));
        webView.setWebViewClient(new WebViewClient() {
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                showProgressDialog(true);
            }

            public void onPageFinished(WebView view, String url) {
                showProgressDialog(false);

            }

            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                showProgressDialog(false);
            }
        });


    }
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                finish();
                break;

        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_BACK) && this.webView.canGoBack()) {
            this.webView.goBack();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

}