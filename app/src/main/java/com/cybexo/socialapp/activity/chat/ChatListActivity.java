package com.cybexo.socialapp.activity.chat;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.activity.SplashActivity;
import com.cybexo.socialapp.adapter.chat.ChatUserListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.ChatListHandler;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.handler.UserListHandler;
import com.cybexo.socialapp.interfaces.ChatListResponseListener;
import com.cybexo.socialapp.model.common.LastMessage;
import com.cybexo.socialapp.model.response.ChatListResponse;
import com.cybexo.socialapp.model.response.ChatListResponseData;
import com.cybexo.socialapp.utils.Utils;
import com.pusher.client.Pusher;
import com.pusher.client.PusherOptions;
import com.pusher.client.channel.Channel;
import com.pusher.client.channel.PrivateChannel;
import com.pusher.client.channel.PrivateChannelEventListener;
import com.pusher.client.channel.PusherEvent;
import com.pusher.client.channel.SubscriptionEventListener;
import com.pusher.client.connection.ConnectionEventListener;
import com.pusher.client.connection.ConnectionState;
import com.pusher.client.connection.ConnectionStateChange;
import com.pusher.client.util.HttpAuthorizer;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class ChatListActivity extends BaseActivity {
    private String TAG = "ChatListActivity";
    TextView txtOne, txtTwo, txtPageTitle;
    ArrayList<ChatListResponseData> dataList;
    RecyclerView recyclerView;
    ImageView imgBack;
    ImageView imgSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_list);

        intiUi();

    }

    private void intiUi() {
        Utils.showLoger(TAG);
        imgBack = findViewById(R.id.imgBack);
        recyclerView = findViewById(R.id.recyclerView);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        txtPageTitle.setText("Messages");
        intiSocket();
        initClickListener();
        loadData();

    }

    private void initClickListener() {
//        imgBack.setOnClickListener(this);
    }

    private void loadData() {
        dataList = new ArrayList<>();

        showProgressDialog(true);
        ChatListHandler.setChatListResponseData(new ChatListResponseListener() {
            @Override
            public void onChatListResponseListener(ChatListResponse response) {
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getData() != null) {
                        dataList= response.getData();
                        populateData();

                    }
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(ChatListActivity.this, "Error " + response.getMessage());

                    } else {
                        if (response.getMessage() != null) {
                            Utils.showToast(ChatListActivity.this, "Error " + response.getMessage());
                        } else {
                            Utils.showToast(ChatListActivity.this, "Error " + Constants.Connection_Error);
                        }
                    }
                }
            }
        });
        ChatListHandler.chatResponseData(ChatListActivity.this, Request.Method.POST, AppURL.CHAT_LIST, new JSONObject());

    }

    private void populateData() {

        Utils.showLoger("populateData " + dataList.size());

        GridLayoutManager gridLayoutManager = new GridLayoutManager(ChatListActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        ChatUserListAdapter adapter = new ChatUserListAdapter(dataList, ChatListActivity.this);
        recyclerView.setAdapter(adapter);
    }

    private void intiSocket() {
        imgBack = findViewById(R.id.imgBack);
        txtOne = findViewById(R.id.txtOne);
        txtTwo = findViewById(R.id.txtTwo);


//        final HttpAuthorizer authorizer = new HttpAuthorizer(
//                "https://cybexo.net/ticktok/social_media_app_tiktok/api/pusher/auth/205");
//        final PusherOptions options = new PusherOptions().setAuthorizer(authorizer).setEncrypted(true);


        PusherOptions options = new PusherOptions();
        options.setCluster("ap2");

        Pusher pusher = new Pusher("d2c39519bb1763b14c6b", options);


        pusher.connect(new ConnectionEventListener() {
            @Override
            public void onConnectionStateChange(ConnectionStateChange change) {
                Utils.showLoger("Pusher State changed from " + change.getPreviousState() +
                        " to " + change.getCurrentState());
            }

            @Override
            public void onError(String message, String code, Exception e) {
                Utils.showLoger("Pusher There was a problem connecting! " +
                        "\ncode: " + code +
                        "\nmessage: " + message +
                        "\nException: " + e
                );
            }
        }, ConnectionState.ALL);


        Channel channel = pusher.subscribe("view-profile");
        channel.bind("UserProfile", new SubscriptionEventListener() {
            @Override
            public void onEvent(PusherEvent event) {
                Utils.showLoger("Pusher Received event with data: " + event.toString());
                txtTwo.setText("view-profile data: " + event.toString());

            }
        });

//    channel.trigger("client-myEvent", "{\"myName\":\"Bob\"}");


        Channel channe2 = pusher.subscribe("yo-view-profile");
        channe2.bind("UserProfile", new SubscriptionEventListener() {
            @Override
            public void onEvent(PusherEvent event) {
                Utils.showLoger("Pusher Received event with data: " + event.toString());
                txtTwo.setText("yo-view-profile data: " + event.toString());
            }
        });


//        PrivateChannel privateChannel = pusher.subscribePrivate("private-view-profile", new PrivateChannelEventListener() {
//            @Override
//            public void onAuthenticationFailure(String message, Exception e) {
//                Utils.showLoger("onAuthenticationFailure "+e.getMessage());
//            }
//
//            @Override
//            public void onSubscriptionSucceeded(String channelName) {
//                Utils.showLoger("onSubscriptionSucceeded");
//            }
//
//            @Override
//            public void onEvent(PusherEvent event) {
//                Utils.showLoger("onEvent"+event.getChannelName());
//            }
//        });


        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerApp();

            }
        });


    }
    private void registerApp() {

            CommonApiHandler.setCommonResponse(response -> {

                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(ChatListActivity.this, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(ChatListActivity.this, "Error " + Constants.Connection_Error);
                    }
                }
            });

            CommonApiHandler.commonResponse(ChatListActivity.this,  new JSONObject(), "https://cybexo.net/ticktok/social_media_app_tiktok/api/pusher/auth/205", Request.Method.POST);

    }

//    @Override
//    public void onClick(View v) {
//        switch (v.getId()) {
//            case R.id.imgBack:
//                finish();
//                break;
//        }
//    }


    private void loadChatData() {

    }
}
