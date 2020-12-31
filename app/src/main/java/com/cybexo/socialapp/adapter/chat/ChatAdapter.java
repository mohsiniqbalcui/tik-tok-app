package com.cybexo.socialapp.adapter.chat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.response.MessageListResponseData;
import com.cybexo.socialapp.utils.Utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import de.hdodenhof.circleimageview.CircleImageView;


public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.MyViewHolder> {
    private ArrayList<MessageListResponseData> dataList;
    public FragmentActivity mActivity;
    String myId;

    public ChatAdapter(ArrayList<MessageListResponseData> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        if (Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID) != null) {
            myId = Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID);
        }
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.chat_item, parent, false);
        return new MyViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        String senderId = String.valueOf(dataList.get(position).getUser_id());
        if (senderId.equals(myId)) {
            holder.friendLayout.setVisibility(View.GONE);
            holder.myMessageLayout.setVisibility(View.VISIBLE);
            setMessageData(position, holder.txtMyMessage, holder.txtMyMessageTime);
        } else {
            holder.myMessageLayout.setVisibility(View.GONE);
            holder.friendLayout.setVisibility(View.VISIBLE);
            setMessageData(position, holder.txtFriendMessage, holder.txtFriendMessageTime);
        }
    }

    private void setMessageData(int position, TextView txtMessage, TextView txtMessageTime) {
        if (dataList.get(position)!=null){
            txtMessage.setText(dataList.get(position).getMessage());
            txtMessageTime.setText(dataList.get(position).getCreated_at());

//
//
            if (dataList.get(position).getCreated_at()!=null){
                            String time = dataList.get(position).getCreated_at().replaceAll(".000000Z", "");
                SimpleDateFormat input = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
                SimpleDateFormat output = new SimpleDateFormat("HH:mm d MMM yyyy", Locale.getDefault());

                Date d = null;
                try
                {
                    d = input.parse(time);
                }
                catch (ParseException e)
                {
                    e.printStackTrace();
                }
                String formatted = output.format(d);
                Utils.showLoger("DATE ...................................... "+ formatted);

                txtMessageTime.setText(formatted);
            }else {
                SimpleDateFormat sdf = new SimpleDateFormat("HH:mm d MMM yyyy", Locale.getDefault());
                String currentDateandTime = sdf.format(new Date());
                txtMessageTime.setText(currentDateandTime+"");
            }

        }

    }

    @Override
    public int getItemCount() {
        return dataList == null ? 0 : dataList.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        View mView;
        CircleImageView userImage;
        TextView txtFriendMessage, txtFriendMessageTime,
                txtMyMessageTime, txtMyMessage;
        LinearLayout friendLayout, myMessageLayout;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            userImage = view.findViewById(R.id.userImage);
            txtMyMessage = view.findViewById(R.id.txtMyMessage);
            friendLayout = view.findViewById(R.id.friendLayout);
            txtFriendMessage = view.findViewById(R.id.txtFriendMessage);
            myMessageLayout = view.findViewById(R.id.myMessageLayout);
            txtMyMessageTime = view.findViewById(R.id.txtMyMessageTime);
            txtFriendMessageTime = view.findViewById(R.id.txtFriendMessageTime);
        }
    }


}

