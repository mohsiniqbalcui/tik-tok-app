package com.cybexo.socialapp.activity.search;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.socialapp.InviteFriends;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.utils.Utils;

public class FindFriendsActivity extends AppCompatActivity implements View.OnClickListener {
    private String TAG = " FindFriendsActivity ";
    ImageView imgBack;

    LinearLayout inviteFriend;
    LinearLayout findContact;
    LinearLayout findFacebookFriends;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_friends);
        initUi();
    }

    private void initUi() {
        Utils.showLoger(TAG);
        inviteFriend = findViewById(R.id.inviteLayout);
        findContact = findViewById(R.id.findContact);
        findFacebookFriends = findViewById(R.id.findFaceBookFriend);
        imgBack = findViewById(R.id.imgBack);
        imgBack.setOnClickListener(this);
        findContact.setOnClickListener(this);
        findFacebookFriends.setOnClickListener(this);
        inviteFriend.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                finish();
                break;
                case R.id.findContact:
                    startActivity(new Intent(getApplicationContext(), InviteFriends.class));
                    findContact.setClickable(false);
                break;
                case R.id.findFaceBookFriend:
                    startActivity(new Intent(getApplicationContext(), InviteFriends.class));
                    findFacebookFriends.setClickable(false);
                break;
                case R.id.inviteLayout:
                    startActivity(new Intent(getApplicationContext(), InviteFriends.class));
                    inviteFriend.setClickable(false);
                break;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        findContact.setClickable(true);
        findFacebookFriends.setClickable(true);
        inviteFriend.setClickable(true);

    }
}