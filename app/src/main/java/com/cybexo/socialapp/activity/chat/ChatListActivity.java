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
import com.cybexo.socialapp.model.response.MessageListResponseData;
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

public class ChatListActivity extends BaseActivity implements View.OnClickListener {
    ArrayList<ChatListResponseData> dataList;
    private String TAG = "ChatListActivity";
    TextView txtOne, txtTwo, txtPageTitle;
    ChatUserListAdapter adapter;
    RecyclerView recyclerView;
    ImageView imgBack;
    ImageView imgSend;
    int myId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_list);
        myId= Integer.parseInt(Utils.retrieveValuesFromSharedPreferences(this, Constants.USERID));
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
        imgBack.setOnClickListener(this);
    }

    private void loadData() {
        dataList = new ArrayList<>();

        showProgressDialog(true);
        ChatListHandler.setChatListResponseData(response -> {
            showProgressDialog(false);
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
        });
        ChatListHandler.chatResponseData(ChatListActivity.this, Request.Method.POST, AppURL.CHAT_LIST, new JSONObject());

    }

    private void populateData() {

        Utils.showLoger("populateData " + dataList.size());

        GridLayoutManager gridLayoutManager = new GridLayoutManager(ChatListActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
         adapter = new ChatUserListAdapter(dataList, ChatListActivity.this);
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


        Channel channel = pusher.subscribe("chat_list");
        channel.bind("ChatList", new SubscriptionEventListener() {
            @Override
            public void onEvent(PusherEvent event) {
//                JSONObject reader = new JSONObject();

                Utils.showLoger("ChatListActivity Pusher Received event with data toString: " + event.toString());
                Utils.showLoger("ChatListActivity Pusher Received event with data: " + event.getData().toString());
                try {
                    JSONObject obj = new JSONObject(event.getData().toString());

                    Utils.showLoger("obj "+obj);
                    int messageUnreadCount =obj.getInt("MessageUnreadCount");
                    int chat_id =obj.getInt("chat_id");
                    JSONObject new_message = new JSONObject(obj.get("new_message").toString());
                    String message =new_message.getString("message");
Utils.showLoger("MessageUnreadCount.................... "+messageUnreadCount);


                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            for (int i =0; i<dataList.size();i++){
                                if (dataList.get(i).getId()==chat_id){
                                    dataList.get(i).setMessageUnreadCount(messageUnreadCount);
                                    dataList.get(i).setIs_read(0);
                                    if ( dataList.get(i).getLast_message()!=null && message!=null){
                                        dataList.get(i).getLast_message().setMessage(message);
                                    }

                                }
                            }
                            if (adapter!=null){
                                adapter.notifyDataSetChanged();
                                recyclerView.smoothScrollToPosition(dataList.size() - 1);
                            }else {
                                populateData();
                            }

                        }
                    });

//                    int reciver_id =obj.getInt("reciver_id");
//
//
//
//                    if (myId == reciver_id) {
//                        String messageString = obj.getString("new_message");
//                        JSONObject objMessage = new JSONObject(messageString);
//
//                        ChatListResponseData teMessageModel = new ChatListResponseData();
//                        teMessageModel.setId(chat_id);
//
//                        LastMessage lastMessage = new LastMessage();
//                        lastMessage.setMessage(objMessage.getString("message"));
//                        teMessageModel.setLast_message(lastMessage);
//
//
//
//
//
//                        dataList.add(teMessageModel);
//                        runOnUiThread(() ->
//                                adapter.notifyDataSetChanged()
//                        );
//                        recyclerView.smoothScrollToPosition(dataList.size() - 1);
//                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                    Utils.showLoger("JSONException "+e.getMessage());
                }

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
    protected void onResume() {
        super.onResume();
        loadData();
    }
}
