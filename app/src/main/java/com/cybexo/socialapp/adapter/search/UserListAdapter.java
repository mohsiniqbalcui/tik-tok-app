package com.cybexo.socialapp.adapter.search;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.UserListData;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;
import java.util.Random;


public class UserListAdapter extends RecyclerView.Adapter<UserListAdapter.MyViewHolder> {
    private ArrayList<User> dataList;
    public FragmentActivity mActivity;
    Random rand = new Random();

    private static final int VIEW_TYPE_LOADING = 0;
    private static final int VIEW_TYPE_NORMAL = 1;
    private boolean isLoaderVisible = false;

    public UserListAdapter(ArrayList<User> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        switch (viewType) {
            case VIEW_TYPE_NORMAL:
                return new MyViewHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.search_user_item, parent, false));
            case VIEW_TYPE_LOADING:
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
        Utils.showLoger("followers "+ dataList.get(position).getFollower_count());
        Utils.showLoger("Videos "+ dataList.get(position).getVideo_count());
        holder.followersCount.setText(dataList.get(position).getFollower_count() + " Followers .");
        holder.videosCount.setText(dataList.get(position).getVideo_count() + " Videos");

        holder.userName.setText(dataList.get(position).getUsername());
        holder.mView.setOnClickListener(v -> {
            Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
            intent.putExtra(Constants.ARG_PARAM1, String.valueOf(dataList.get(position).getId()));
            mActivity.startActivity(intent);
            mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
        });

    }

    @Override
    public int getItemViewType(int position) {
        // return position;
        if (isLoaderVisible) {
            return position == dataList.size() - 1 ? VIEW_TYPE_LOADING : VIEW_TYPE_NORMAL;
        } else {
            return VIEW_TYPE_NORMAL;
        }
    }


    @Override
    public int getItemCount() {
//        if (dataList != null) {
//            return dataList.size();
//        }
//        return 0;
        return dataList == null ? 0 : dataList.size();
    }

    public void addItems(ArrayList<User> dataList) {
        dataList.addAll(dataList);
        notifyDataSetChanged();
    }

    public void addLoading() {
        isLoaderVisible = true;
        dataList.add(new User());
        notifyItemInserted(dataList.size() - 1);
    }

    public void removeLoading() {
        isLoaderVisible = false;
        int position = dataList.size() - 1;
        User item = getItem(position);
        if (item != null) {
            dataList.remove(position);
            notifyItemRemoved(position);
        }
    }

    public void clear() {
        dataList.clear();
        notifyDataSetChanged();
    }

    User getItem(int position) {
        return dataList.get(position);
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        View mView;
        TextView name, followersCount, videosCount;
        TextView userName;
        private int mCurrentPosition;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            name = view.findViewById(R.id.name);
            userName = view.findViewById(R.id.userName);
            followersCount = view.findViewById(R.id.followersCount);
            videosCount = view.findViewById(R.id.videosCount);
        }

        protected void clear() {

        }
        public void onBind(int position) {
            mCurrentPosition = position;
            clear();
        }

        public int getCurrentPosition() {
            return mCurrentPosition;
        }

    }


    public class ProgressHolder extends MyViewHolder {
        ProgressHolder(View itemView) {
            super(itemView);
//            ButterKnife.bind(this, itemView);
        }

        @Override
        protected void clear() {
        }
    }

}

