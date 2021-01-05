package com.cybexo.vidyouapp.activity.search;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.utils.Utils;

public class FindFriendsActivity extends AppCompatActivity implements View.OnClickListener {
    private String TAG = " FindFriendsActivity ";
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_friends);
        initUi();
    }

    private void initUi() {
        Utils.showLoger(TAG);
        imgBack = findViewById(R.id.imgBack);
        imgBack.setOnClickListener(this);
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