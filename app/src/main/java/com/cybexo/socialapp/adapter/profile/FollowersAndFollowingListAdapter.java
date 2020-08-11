package com.cybexo.socialapp.adapter.profile;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.user.FollowerAndFollowing;
import com.cybexo.socialapp.model.user.User;

import java.util.ArrayList;


public class FollowersAndFollowingListAdapter extends RecyclerView.Adapter<FollowersAndFollowingListAdapter.MyViewHolder> {
    private ArrayList<FollowerAndFollowing> dataList;
    public FragmentActivity mActivity;
    public boolean isFollowing;

    public FollowersAndFollowingListAdapter(ArrayList<FollowerAndFollowing> dataList, FragmentActivity mActivity, boolean isFollowing) {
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
        if (isFollowing) {
            holder.btnFollowing.setVisibility(View.VISIBLE);
            holder.btnMessage.setVisibility(View.GONE);
        } else {
            holder.btnFollowing.setVisibility(View.GONE);
            holder.btnMessage.setVisibility(View.VISIBLE);
        }

        holder.mView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openOtherUserActivity(dataList.get(position).getUser().getId());
            }
        });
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
        View mView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.btnMessage = mView.findViewById(R.id.btnMessage);
            this.btnFollowing = mView.findViewById(R.id.btnFollowing);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


    private void openOtherUserActivity(Integer userID) {
        Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
        intent.putExtra(Constants.ARG_PARAM1, userID);
        mActivity.startActivity(intent);
        mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);

    }
}

