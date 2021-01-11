package com.cybexo.vidyouapp.activity.chat;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.bumptech.glide.Glide;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.adapter.chat.ChatAdapter;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.handler.ChatListHandler;
import com.cybexo.vidyouapp.handler.CommonApiHandler;
import com.cybexo.vidyouapp.interfaces.ChatIdResponseListener;
import com.cybexo.vidyouapp.model.ChatIdModel;
import com.cybexo.vidyouapp.model.response.MessageListResponseData;
import com.cybexo.vidyouapp.utils.Utils;
import com.pusher.client.Pusher;
import com.pusher.client.PusherOptions;
import com.pusher.client.channel.Channel;
import com.pusher.client.channel.PusherEvent;
import com.pusher.client.channel.SubscriptionEventListener;
import com.pusher.client.connection.ConnectionEventListener;
import com.pusher.client.connection.ConnectionState;
import com.pusher.client.connection.ConnectionStateChange;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class ChatActivity extends BaseActivity implements View.OnClickListener {
    String userName = "", profileURL = "";
    private String TAG = "ChatActivity";
    ArrayList<MessageListResponseData> dataList;
    CircleImageView imgUserProfile;
    ImageView imgBack, imgSend;
    RecyclerView recyclerView;
    TextView txtPageTitle, txtOnlineStatus;
    EditText edMessage;
    int userID, myId, chatId, online;
    String messageText = "";
    ChatAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        receivingDataFromBundle();
        intiUi();
    }

    private void receivingDataFromBundle() {
        userID = getIntent().getIntExtra(Constants.ARG_PARAM1, 0);
        userName = getIntent().getStringExtra(Constants.ARG_PARAM2);
        profileURL = getIntent().getStringExtra(Constants.ARG_PARAM3);
        chatId = getIntent().getIntExtra(Constants.ARG_PARAM4, 0);
        online = getIntent().getIntExtra(Constants.ARG_PARAM5, 0);
        myId = Integer.parseInt(Utils.retrieveValuesFromSharedPreferences(this, Constants.USERID));

    }

    private void intiUi() {
        dataList = new ArrayList<>();
        imgBack = findViewById(R.id.imgBack);
        imgSend = findViewById(R.id.imgSend);
        edMessage = findViewById(R.id.edMessage);
        recyclerView = findViewById(R.id.recyclerView);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        imgUserProfile = findViewById(R.id.imgUserProfile);
        txtOnlineStatus = findViewById(R.id.txtOnlineStatus);
        if (chatId == 0) {
            getNewChatId();
        } else {
            readMessage();
            loadData();
        }
        intiSocket();

        setChatData();
        intiClickListener();
        Utils.changeUserOnlineStatus(getApplicationContext(), 1);
    }


    private void setChatData() {
        txtPageTitle.setText(userName);
        if (online == 1) {
            txtOnlineStatus.setTextColor(Utils.getColor(this, R.color.green));
            txtOnlineStatus.setText("Online");

        } else {
            txtOnlineStatus.setText("Offline");
            txtOnlineStatus.setTextColor(Utils.getColor(this, R.color.red));
        }
        Glide
                .with(this)
                .load( profileURL)
                .centerCrop()
                .placeholder(R.drawable.ic_user_profile_orange)
                .into(imgUserProfile);

    }

    private void intiClickListener() {
        imgBack.setOnClickListener(this);
        imgSend.setOnClickListener(this);

    }

    private void loadData() {
        dataList=new ArrayList<>();
Utils.showLoger("loadData chatId "+chatId);
        showProgressDialog(true);
        ChatListHandler.setMessageListResponseData(response -> {
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (dataList.size()>0){
                    if (response.getData() != null) {
                        dataList = response.getData();
                        populateData();
                    }
                }else {
                    if (response.getData() != null) {
                        dataList = response.getData();
                        populateData();
                    }
                }

            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(ChatActivity.this, "Error " + response.getMessage());

                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(ChatActivity.this, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(ChatActivity.this, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("chat_id", chatId);
            ChatListHandler.messageResponseData(ChatActivity.this, Request.Method.POST, AppURL.CHAT_WITH_ID, jsonObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    private void populateData() {
        Utils.showLoger("populateData " + dataList.size());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(ChatActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        adapter = new ChatAdapter(dataList, ChatActivity.this);
        recyclerView.setAdapter(adapter);
        recyclerView.smoothScrollToPosition(dataList.size() - 1);
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                finish();
                break;
            case R.id.imgSend:
                if (!edMessage.getText().toString().isEmpty()) {
                    messageText = edMessage.getText().toString();
                    edMessage.setText("");
                    sendMessage();
                } else {
                    Utils.showToast(this, "message required");
                }

                break;
        }
    }

    private void sendMessage() {
        try {
            CommonApiHandler.setCommonResponse(response -> {

//                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
//                } else {
//                    if (response.getMessage() != null) {
//                        Utils.showToast(ChatActivity.this, "Error " + response.getMessage());
//                    } else {
//                        Utils.showToast(ChatActivity.this, "Error " + Constants.Connection_Error);
//                    }
//                }
            });
            JSONObject object = new JSONObject();
            object.put("message", messageText);
            object.put("created_at", System.currentTimeMillis());
            object.put("sender_id", myId);
            object.put("reciver_id", userID);
            object.put("chat_id", chatId);
            object.put("chat_id", chatId);
            CommonApiHandler.commonResponse(ChatActivity.this, object, AppURL.SEND_MESSAGE, Request.Method.POST);
            MessageListResponseData teMessageModel = new MessageListResponseData();
            teMessageModel.setMessage(messageText);
            teMessageModel.setUser_id(myId);
            dataList.add(teMessageModel);
            if (adapter!=null){
                adapter.notifyDataSetChanged();
                recyclerView.smoothScrollToPosition(dataList.size() - 1);
            }else {
                populateData();
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    private void intiSocket() {
        imgBack = findViewById(R.id.imgBack);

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


        Channel channel = pusher.subscribe("sent_message");
        channel.bind("SendMessage", new SubscriptionEventListener() {
            @Override
            public void onEvent(PusherEvent event) {
//                JSONObject reader = new JSONObject();

                Utils.showLoger("Pusher Received event with data: " + event.toString());
                Utils.showLoger("Pusher Received event with data: " + event.getData().toString());
                try {
                    JSONObject obj = new JSONObject(event.getData().toString());
                    MessageListResponseData teMessageModel = new MessageListResponseData();
                    String messageString = obj.getString("new_message");
                    JSONObject objMessage = new JSONObject(messageString);
                    teMessageModel.setMessage(objMessage.getString("message"));
                    teMessageModel.setUser_id(objMessage.getInt("user_id"));
                    teMessageModel.setCreated_at(objMessage.getString("created_at"));
                    if (!teMessageModel.getUser_id().equals(myId)) {
                        dataList.add(teMessageModel);


                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (adapter!=null){
                                    adapter.notifyDataSetChanged();
                                }else {
                                    populateData();
                                }

                            }
                        });

                        recyclerView.smoothScrollToPosition(dataList.size() - 1);
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            CommonApiHandler.setCommonResponse(response -> {
            });
            JSONObject object = new JSONObject();
            object.put("online", 0);
            CommonApiHandler.commonResponse(this, object, AppURL.ONLINE_STATUS_URL, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void readMessage() {
        Utils.showLoger("readMessage");
        try {
            CommonApiHandler.setCommonResponse(response -> {

            });
            JSONObject object = new JSONObject();
            object.put("chat_id", chatId);
            object.put("is_read", 1);
            CommonApiHandler.commonResponse(ChatActivity.this, object, AppURL.READ_CHAT, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void getNewChatId() {
Utils.showLoger("getNewChatId    ,,,,,,,");
        try {
           ChatListHandler.setChatIdResponseData(new ChatIdResponseListener() {
               @Override
               public void onChatIdResponseListener(ChatIdModel response) {
                   if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                       Utils.showLoger("getNewChatId response "+response.toString());
                       Utils.showLoger("getNewChatId response.getChat_id() "+response.getChat_id());
                       Utils.showLoger("getNewChatId response.getResponse_code() "+response.getResponse_code());
                       chatId = response.getChat_id();
                       loadData();
                   } else {
                       if (response.getMessage() != null) {
                           Utils.showToast(ChatActivity.this, "Error " + response.getMessage());
                       } else {
                           Utils.showToast(ChatActivity.this, "Error " + Constants.Connection_Error);
                       }
                   }
               }
           });
            JSONObject object = new JSONObject();

            if (myId>userID){
                object.put("userOne", myId);
                object.put("userTwo", userID);
            }else {
                object.put("userOne", userID);
                object.put("userTwo", myId);
            }

            ChatListHandler.chatIdResponseData(ChatActivity.this,Request.Method.POST, AppURL.CHECK_CHAT_ID, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }

    }
}