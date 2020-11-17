package com.cybexo.socialapp.adapter.search;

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
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.UserListData;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.user.User;

import java.util.ArrayList;
import java.util.Random;


public class UserListAdapter extends RecyclerView.Adapter<UserListAdapter.MyViewHolder> {
    private ArrayList<User> dataList;
    public FragmentActivity mActivity;
    Random rand = new Random();

    public UserListAdapter(ArrayList<User> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.search_user_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {

        holder.name.setText(dataList.get(position).getName());
        holder.userName.setText(dataList.get(position).getUsername());
        holder.mView.setOnClickListener(v -> {
            Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
            intent.putExtra(Constants.ARG_PARAM1, dataList.get(position).getId());
            mActivity.startActivity(intent);
            mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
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
        View mView;
        TextView name;
        TextView userName;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            name = view.findViewById(R.id.name);
            userName = view.findViewById(R.id.userName);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

