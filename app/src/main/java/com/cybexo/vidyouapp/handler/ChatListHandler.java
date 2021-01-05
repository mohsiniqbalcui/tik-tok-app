package com.cybexo.vidyouapp.handler;

import android.content.Context;

import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.interfaces.ChatIdResponseListener;
import com.cybexo.vidyouapp.interfaces.ChatListResponseListener;
import com.cybexo.vidyouapp.interfaces.MessageListResponseListener;
import com.cybexo.vidyouapp.model.ChatIdModel;
import com.cybexo.vidyouapp.model.response.ChatListResponse;
import com.cybexo.vidyouapp.model.response.MessageListResponse;
import com.cybexo.vidyouapp.volley.GetDataFromServerVolley;
import com.cybexo.vidyouapp.volley.VolleyUtils;

import org.json.JSONObject;

public class ChatListHandler {

    private static ChatListResponseListener chatListResponseListener;
    private static ChatIdResponseListener chatIdResponseListener;
    private static MessageListResponseListener messageListResponseListener;

    public static void chatResponseData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            ChatListResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getChatListResponse(thisResponse);
            }
            if (response == null) {
                response = new ChatListResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            chatListResponseListener.onChatListResponseListener(response);
        });
    }

    public static void messageResponseData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            MessageListResponse response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getMessageListResponse(thisResponse);
            }
            if (response == null) {
                response = new MessageListResponse();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            messageListResponseListener.onMessageListResponseListener(response);
        });
    }
    public static void chatIdResponseData(final Context context, int method, String Url, JSONObject object) {
        new GetDataFromServerVolley(context, Url, object, method, (isTimeOutError, isError, msg, thisResponse, volleyError) -> {
            ChatIdModel response = null;
            if (!isError && !isTimeOutError) {
                response = VolleyUtils.getChatIdModelResponse(thisResponse);
            }
            if (response == null) {
                response = new ChatIdModel();
                if (isTimeOutError) {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_TIME_OUT);
                } else {
                    response.setStatus(Constants.SERVER_RESPONSE_CODE_ERROR);
                }
            }
            chatIdResponseListener.onChatIdResponseListener(response);
        });
    }

    public static void setChatListResponseData(ChatListResponseListener chatListResponseData) {
        ChatListHandler.chatListResponseListener = chatListResponseData;
    }
  public static void setChatIdResponseData(ChatIdResponseListener responseData) {
        ChatListHandler.chatIdResponseListener = responseData;
    }

    public static void setMessageListResponseData(MessageListResponseListener messageListResponseData) {
        ChatListHandler.messageListResponseListener = messageListResponseData;
    }
}
