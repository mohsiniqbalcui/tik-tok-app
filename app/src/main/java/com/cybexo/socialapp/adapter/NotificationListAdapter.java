package com.cybexo.socialapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.FollowersAndFollowingListActivity;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.handler.UserListHandler;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.notification.Notification;
import com.cybexo.socialapp.model.response.FollowerUserList;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Random;

import okhttp3.internal.Util;


public class NotificationListAdapter extends RecyclerView.Adapter<NotificationListAdapter.MyViewHolder> {
    private ArrayList<Notification> dataList;
    public FragmentActivity mActivity;
    Random rand = new Random();
    private int userId;
    int follower = 1;

    public NotificationListAdapter(ArrayList<Notification> dataList, FragmentActivity mActivity, int userId) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.userId = userId;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.notification_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        holder.btnFollowBack.setOnClickListener(v -> {
            Utils.showToast(mActivity, "User Follow");
            holder.btnFollowBack.setVisibility(View.GONE);
            holder.btnMessage.setVisibility(View.GONE);
            holder.imgVideoThumb.setVisibility(View.VISIBLE);
            followAndUnfollowUser(1);

        });
        holder.btnMessage.setOnClickListener(v -> {
            Utils.showToast(mActivity, "Send Message to this User");

        });


    }

    private void followAndUnfollowUser(int status) {
        try {
            CommonApiHandler.setCommonResponse(response -> {

                if (!response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("status", status);
            object.put("user_id", userId);
            CommonApiHandler.commonResponse(mActivity, object, AppURL.FOLLOW_UNFOLLOW, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        View mView;
        Button btnFollowBack, btnMessage;
        ImageView imgVideoThumb;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            btnFollowBack = mView.findViewById(R.id.btnFollowBack);
            btnMessage = mView.findViewById(R.id.btnMessage);
            imgVideoThumb = mView.findViewById(R.id.imgVideoThumb);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

