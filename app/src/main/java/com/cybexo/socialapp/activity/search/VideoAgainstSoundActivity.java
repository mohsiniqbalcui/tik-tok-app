package com.cybexo.socialapp.activity.search;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.utils.Utils;

public class VideoAgainstSoundActivity extends AppCompatActivity {
    private String TAG = " VideoAgainstSoundActivity ";

    private int songID;
    TextView txtPageTitle;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_against_sound);

        songID = getIntent().getIntExtra(Constants.ARG_PARAM1,0);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG);
        initView();
    }

    private void initView() {
        txtPageTitle = findViewById(R.id.txtPageTitle);
    }
}