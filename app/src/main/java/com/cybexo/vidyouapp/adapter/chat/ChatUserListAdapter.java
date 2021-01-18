package com.cybexo.vidyouapp.adapter.chat;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.chat.ChatActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.model.response.ChatListResponseData;
import com.cybexo.vidyouapp.utils.Utils;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;


public class ChatUserListAdapter extends RecyclerView.Adapter<ChatUserListAdapter.MyViewHolder> {
    private ArrayList<ChatListResponseData> dataList;
    public FragmentActivity mActivity;
    int myId;

    public ChatUserListAdapter(ArrayList<ChatListResponseData> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        myId = Integer.parseInt(Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID));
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
        int friendId;
        int friendOnlineStatus;
        String friendName = "";
        String profileURL = "";
        if (dataList.get(position).getReciver().getId() == myId) {
            friendId = dataList.get(position).getSender().getId();
            friendName = dataList.get(position).getSender().getUsername();
            friendOnlineStatus = dataList.get(position).getSender().getOnline();
            if (dataList.get(position).getSender().getProfile_image() != null) {
                profileURL=AppURL.STORAGE_BASEURL+dataList.get(position).getSender().getProfile_image();
            }
        } else {
            if (dataList.get(position).getReciver().getProfile_image() != null) {
                profileURL=AppURL.STORAGE_BASEURL+dataList.get(position).getReciver().getProfile_image();
            }
            friendId = dataList.get(position).getReciver().getId();
            friendName = dataList.get(position).getReciver().getUsername();
            friendOnlineStatus = dataList.get(position).getReciver().getOnline();


        }
        if (dataList.get(position).getIs_read()==0){
            holder.messageTopLayout.setBackgroundColor(Utils.getColor(mActivity,R.color.dim_gray));
        }else {
            holder.messageTopLayout.setBackgroundColor(Utils.getColor(mActivity,R.color.app_bg_white));

        }
        holder.txtMessageCount.setText(dataList.get(position).getMessageUnreadCount()+"");
        if (dataList.get(position).getMessageUnreadCount()!=0){
            holder.txtMessageCount.setVisibility(View.VISIBLE);

        }else {
            holder.txtMessageCount.setVisibility(View.GONE);

        }

        Glide
                .with(mActivity)
                .load(profileURL)
                .centerCrop()
                .placeholder(R.drawable.ic_user_profile_orange)
                .into(holder.userImage);

        String finalFriendName = friendName;
        holder.txtUserName.setText(friendName);
        if (dataList.get(position).getLast_message() != null) {
            holder.txtMessage.setText(dataList.get(position).getLast_message().getMessage());

        }
        String finalProfileURL = profileURL;
        holder.mView.setOnClickListener(v ->
                mActivity.startActivity(new Intent(mActivity, ChatActivity.class).putExtra(Constants.ARG_PARAM1, friendId)
                        .putExtra(Constants.ARG_PARAM2, finalFriendName)
                        .putExtra(Constants.ARG_PARAM3, finalProfileURL)
                        .putExtra(Constants.ARG_PARAM4, dataList.get(position).getId())
                        .putExtra(Constants.ARG_PARAM5, friendOnlineStatus)));


//        if (dataList.get(position).get() != null) {
//            Glide
//                    .with(mActivity)
//                    .load(AppURL.STORAGE_BASEURL + dataList.get(position).getUser().getProfile_image())
//                    .centerCrop()
//                    .placeholder(R.drawable.ic_user_profile_white)
//                    .into(holder.userProfileImage);
//        }



    }

    @Override
    public int getItemCount() {

        return dataList == null ? 0 : dataList.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        View mView;
        CircleImageView userImage;
        RelativeLayout messageTopLayout;
        TextView txtUserName, txtMessage,txtMessageCount;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            userImage = view.findViewById(R.id.userImage);
            txtMessage = view.findViewById(R.id.txtMessage);
            txtUserName = view.findViewById(R.id.txtUserName);
            txtMessageCount = view.findViewById(R.id.txtMessageCount);
            messageTopLayout = view.findViewById(R.id.messageTopLayout);
        }
    }




}

