package com.cybexo.socialapp.activity.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.fragments.chat.DirectMessageFragment;
import com.cybexo.socialapp.utils.Utils;

public class DirectMessageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_direct_message);
        Utils.switchToFragment(DirectMessageActivity.this, DirectMessageFragment.newInstance());


    }
}