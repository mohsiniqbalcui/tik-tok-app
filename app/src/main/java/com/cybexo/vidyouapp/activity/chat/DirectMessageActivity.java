package com.cybexo.vidyouapp.activity.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.fragments.chat.DirectMessageFragment;
import com.cybexo.vidyouapp.utils.Utils;

public class DirectMessageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_direct_message);
        Utils.switchToFragment(DirectMessageActivity.this, DirectMessageFragment.newInstance());


    }
}