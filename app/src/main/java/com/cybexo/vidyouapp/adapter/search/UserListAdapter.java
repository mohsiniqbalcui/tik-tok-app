package com.cybexo.vidyouapp.adapter.search;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.OtherUserProfileActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.model.user.User;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;


public class UserListAdapter extends RecyclerView.Adapter<UserListAdapter.MyViewHolder> {
    private ArrayList<User> dataList;
    public FragmentActivity mActivity;
    //pagination
    private boolean isLoaderVisible = false;

    public UserListAdapter(ArrayList<User> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        switch (viewType) {
            case Constants.VIEW_TYPE_NORMAL:
                return new MyViewHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.search_user_item, parent, false)) {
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
        holder.name.setText(dataList.get(position).getName());
        holder.userName.setText("@" + dataList.get(position).getUsername());
        holder.followersCount.setText(dataList.get(position).getFollower_count() + " Followers .");
        holder.videosCount.setText(dataList.get(position).getVideo_count() + " Videos");

        holder.userName.setText(dataList.get(position).getUsername());
        holder.mView.setOnClickListener(v -> {
            Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
            intent.putExtra(Constants.ARG_PARAM1, String.valueOf(dataList.get(position).getId()));
            mActivity.startActivity(intent);
            mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
        });
        if (dataList.get(position).getProfile_image() != null) {
            Glide
                    .with(mActivity)
                    .load(AppURL.STORAGE_BASEURL + dataList.get(position).getProfile_image())
                    .centerCrop()
                    .placeholder(R.drawable.ic_user_profile_orange)
                    .into(holder.profileImage);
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
        TextView name, followersCount, videosCount;
        TextView userName;
        private CircleImageView profileImage;


        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            name = view.findViewById(R.id.name);
            userName = view.findViewById(R.id.userName);
            videosCount = view.findViewById(R.id.videosCount);
            profileImage = view.findViewById(R.id.profileImage);
            followersCount = view.findViewById(R.id.followersCount);

        }

        protected abstract void clear();

        public void onBind(int position) {
//            mCurrentPosition = position;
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

