package com.cybexo.socialapp.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.auth.LoginActivity;
import com.cybexo.socialapp.activity.auth.SignUpActivity;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.utils.Utils;


public class VideoPrivacyDialog extends Dialog implements View.OnClickListener {
    public Context mActivity;
    CommonTwoValueListener commonTwoValueListener;


    public VideoPrivacyDialog(Context activity,CommonTwoValueListener listener) {
        super(activity);
        this.mActivity = activity;
        this.commonTwoValueListener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_video_privicy);
        initUI();
    }

    private void initUI() {

    }

    private void initClicklisteners() {


    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {

        }
    }
}
