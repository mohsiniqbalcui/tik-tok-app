package com.cybexo.vidyouapp.adapter.profile;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.OtherUserProfileActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.model.response.FollowerUserList;
import com.cybexo.vidyouapp.utils.Utils;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;


public class FollowersAndFollowingListAdapter extends RecyclerView.Adapter<FollowersAndFollowingListAdapter.MyViewHolder> {
    private ArrayList<FollowerUserList> dataList;
    public FragmentActivity mActivity;
    public boolean isFollowing;

    public FollowersAndFollowingListAdapter(ArrayList<FollowerUserList> dataList, FragmentActivity mActivity, boolean isFollowing) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.isFollowing = isFollowing;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.user_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        String userId = String.valueOf(dataList.get(position).getUser().getId());
//        holder.measurementName.setText(capitalize(dataList.get(position).getMeasurement_item().replace("_", " ")));

        if (isFollowing) {
            holder.btnFollowing.setVisibility(View.VISIBLE);

        } else {

            holder.btnMessage.setVisibility(View.VISIBLE);
        }
        holder.btnMessage.setVisibility(View.GONE);
        holder.btnFollowing.setVisibility(View.GONE);

        if (dataList.get(position).getUser() != null) {

            holder.mView.setOnClickListener(v -> {
                Utils.showLoger("userId " + userId);
                Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, userId);
                mActivity.startActivity(intent);
                mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
            });

            holder.followersCount.setText(dataList.get(position).getFollowersCount() + " Followers ,");
            holder.videosCount.setText(dataList.get(position).getVideosCount() + " Videos");


            holder.txtUserNameDisplay.setText(dataList.get(position).getUser().getName());
            holder.txtUserName.setText("@" + dataList.get(position).getUser().getUsername());
            if (dataList.get(position).getUser() != null && dataList.get(position).getUser().getProfile_image() != null) {
                Glide
                        .with(mActivity)
                        .load(AppURL.STORAGE_BASEURL + dataList.get(position).getUser().getProfile_image())
                        .centerCrop()
                        .placeholder(R.drawable.ic_user_profile_orange)
                        .into(holder.profileImage);
            }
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
        Button btnMessage, btnFollowing;
        TextView txtUserNameDisplay, txtUserName, followersCount, videosCount;
        View mView;
        CircleImageView profileImage;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.btnMessage = mView.findViewById(R.id.btnMessage);
            this.txtUserName = mView.findViewById(R.id.userName);
            this.videosCount = mView.findViewById(R.id.videosCount);
            this.btnFollowing = mView.findViewById(R.id.btnFollowing);
            this.profileImage = mView.findViewById(R.id.profileImage);
            this.followersCount = mView.findViewById(R.id.followersCount);
            this.txtUserNameDisplay = mView.findViewById(R.id.txtUserNameDisplay);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }
}

