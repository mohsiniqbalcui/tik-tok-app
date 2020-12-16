package com.cybexo.socialapp.activity.profileandsettings;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.utils.Utils;

public class ChangeAppLanguage extends AppCompatActivity implements View.OnClickListener {


    TextView titleText;
    private String TAG = "Change Language";
    String titleString = TAG;
    ImageView imgBack;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_language);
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
        titleText.setText(titleString);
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