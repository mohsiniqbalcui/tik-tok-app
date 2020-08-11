package com.cybexo.socialapp.adapter.profile;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;

import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;


public class ShareProfileToUserAdapter extends RecyclerView.Adapter<ShareProfileToUserAdapter.MyViewHolder> {
    private ArrayList<TemModel> dataList;
    public Context mActivity;


    public ShareProfileToUserAdapter(ArrayList<TemModel> dataList, Context mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.search_live_streamer_view, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        holder.txtUserName.setTextColor(Utils.getColor(mActivity, R.color.white));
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
        TextView txtUserName;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.txtUserName = view.findViewById(R.id.txtUserName);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

}

