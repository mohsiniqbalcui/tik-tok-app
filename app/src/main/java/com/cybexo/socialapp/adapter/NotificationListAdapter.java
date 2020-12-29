package com.cybexo.socialapp.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.activity.videos.VideoPlayFromNotificationActivity;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.model.notification.NotificationModel;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Random;

import static com.cybexo.socialapp.constants.Constants.TYPE_COMMENT_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_COMMENT_NOTIFICATION_DATA;
import static com.cybexo.socialapp.constants.Constants.TYPE_FOLLOW_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_FOLLOW_NOTIFICATION_DATA;
import static com.cybexo.socialapp.constants.Constants.TYPE_LIKE_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_LIKE_NOTIFICATION_DATA;
import static com.cybexo.socialapp.constants.Constants.TYPE_TAG_COMMENT_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_TAG_COMMENT_NOTIFICATION_DATA;
import static com.cybexo.socialapp.constants.Constants.TYPE_TIKTOK_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_TIKTOK_NOTIFICATION_DATA;


public class NotificationListAdapter extends RecyclerView.Adapter<NotificationListAdapter.MyViewHolder> {
    private ArrayList<NotificationModel> dataList;
    public FragmentActivity mActivity;
    //pagination
    private boolean isLoaderVisible = false;

    private int userId;
    int follower = 1;

    // for Follow  = 1
    // for Message Sending = 2
    // Commented on Videos = 3
    // Like Videos = 4
    // tags you in a comment = 5
    // vidYou team = 6

    public NotificationListAdapter(ArrayList<NotificationModel> dataList, FragmentActivity mActivity, int userId) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.userId = userId;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case Constants.VIEW_TYPE_NORMAL:
                return new MyViewHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_item, parent, false)) {
                    @Override
                    protected void clear() {

                    }
                };
            case Constants.VIEW_TYPE_LOADING:
                return new ProgressHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.progressbar_layout, parent, false));
            default:
                return null;
        }
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        holder.onBind(position);
        if (dataList.get(position).getType_id() == TYPE_FOLLOW_NOTIFICATION_DATA) {
            holder.btnFollowBack.setVisibility(View.VISIBLE);
            holder.btnMessage.setVisibility(View.GONE);
            holder.imgVideoThumb.setVisibility(View.GONE);
            holder.startFollowing.setText(dataList.get(position).getNotification_Type_Data().getMessage());
            holder.senderName.setText(dataList.get(position).getSender().getName());
            holder.btnFollowBack.setOnClickListener(v -> {
                holder.btnFollowBack.setVisibility(View.GONE);
                holder.btnMessage.setVisibility(View.VISIBLE);
                followAndUnFollowUser(1);
            });

            holder.otherUserProfile.setOnClickListener(v -> {
                Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, String.valueOf(dataList.get(position).getSender_id()));
                mActivity.startActivity(intent);
                mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
            });

            holder.btnMessage.setOnClickListener(v -> {
                Utils.showToast(mActivity, "Send Message to this User");

            });
        } else if (dataList.get(position).getType_id() == TYPE_COMMENT_NOTIFICATION_DATA
                || dataList.get(position).getType_id() == TYPE_LIKE_NOTIFICATION_DATA) {
            holder.startFollowing.setText(dataList.get(position).getNotification_Type_Data().getMessage());
            holder.senderName.setText(dataList.get(position).getSender().getName());
            holder.imgVideoThumb.setVisibility(View.VISIBLE);
            holder.btnFollowBack.setVisibility(View.GONE);
            holder.notificationList.setOnClickListener(v -> {
                Intent intent = new Intent(mActivity, VideoPlayFromNotificationActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, String.valueOf(dataList.get(position).getVideo_id()));
                mActivity.startActivity(intent);
                mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
            });


        } else if (dataList.get(position).getType_id() == TYPE_TAG_COMMENT_NOTIFICATION_DATA) {
            Utils.showLoger("Notification type TAG Videos");

        } else if (dataList.get(position).getType_id() == TYPE_TIKTOK_NOTIFICATION_DATA) {
            Utils.showLoger("Notification type VidyOU Team");
        } else {
            Utils.showLoger("Notification else ");

        }


    }

    private void followAndUnFollowUser(int status) {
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
    public int getItemViewType(int position) {
        if (isLoaderVisible) {
            return position == dataList.size() - 1 ? Constants.VIEW_TYPE_LOADING : Constants.VIEW_TYPE_NORMAL;
        } else {
            return Constants.VIEW_TYPE_NORMAL;
        }
    }

    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public void clear() {
        dataList.clear();
        notifyDataSetChanged();
    }

    public abstract class MyViewHolder extends RecyclerView.ViewHolder {
        View mView;
        Button btnFollowBack, btnMessage;
        TextView startFollowing, senderName;
        ImageView imgVideoThumb;
        LinearLayout otherUserProfile, notificationList;
        private int mCurrentPosition;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            btnFollowBack = mView.findViewById(R.id.btnFollowBack);
            btnMessage = mView.findViewById(R.id.btnMessage);
            imgVideoThumb = mView.findViewById(R.id.imgVideoThumb);
            otherUserProfile = mView.findViewById(R.id.otherUserProfile);
            notificationList = mView.findViewById(R.id.notificationList);
            startFollowing = mView.findViewById(R.id.startFollowing);
            senderName = mView.findViewById(R.id.senderName);
        }

        protected abstract void clear();

        public void onBind(int position) {
            mCurrentPosition = position;
            clear();
        }
    }


    public class ProgressHolder extends MyViewHolder {
        ProgressHolder(View itemView) {
            super(itemView);
        }

        @Override
        protected void clear() {
        }
    }
}

