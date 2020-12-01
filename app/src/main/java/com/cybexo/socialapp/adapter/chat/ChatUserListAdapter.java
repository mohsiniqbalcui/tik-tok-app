package com.cybexo.socialapp.adapter.chat;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.activity.chat.ChatActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.common.LastMessage;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.response.ChatListResponseData;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;
import java.util.Random;

import de.hdodenhof.circleimageview.CircleImageView;


public class ChatUserListAdapter extends RecyclerView.Adapter<ChatUserListAdapter.MyViewHolder> {
    private ArrayList<ChatListResponseData> dataList;
    public FragmentActivity mActivity;
    int myId;

    public ChatUserListAdapter(ArrayList<ChatListResponseData> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        myId= Integer.parseInt(Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID));
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.chat_list_item, parent, false);
        return new MyViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        int friendId ;
        String friendName ="";
        if (dataList.get(position).getReciver().getId()==myId){
            friendId=dataList.get(position).getSender().getId();
            friendName=dataList.get(position).getSender().getUsername();
        }else {
            friendId=dataList.get(position).getReciver().getId();
            friendName=dataList.get(position).getReciver().getUsername();
        }
        String finalFriendName = friendName;
        holder.txtUserName.setText(friendName);
        holder.mView.setOnClickListener(v ->
                mActivity.startActivity(new Intent(mActivity, ChatActivity.class).putExtra(Constants.ARG_PARAM1,friendId)
                .putExtra(Constants.ARG_PARAM2, finalFriendName)
                .putExtra(Constants.ARG_PARAM3,"")
                .putExtra(Constants.ARG_PARAM4,dataList.get(position).getId())));

    }

    @Override
    public int getItemCount() {

        return dataList == null ? 0 : dataList.size();
    }



    public class MyViewHolder extends RecyclerView.ViewHolder {
        View mView;
        CircleImageView userImage;
        TextView txtUserName,txtMessage;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            userImage = view.findViewById(R.id.userImage);
            txtMessage = view.findViewById(R.id.txtMessage);
            txtUserName = view.findViewById(R.id.txtUserName);

        }
    }


}

