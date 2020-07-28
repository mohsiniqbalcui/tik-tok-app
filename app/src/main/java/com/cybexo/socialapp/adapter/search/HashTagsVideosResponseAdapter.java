package com.cybexo.socialapp.adapter.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.model.common.TemModel;

import java.util.ArrayList;


public class HashTagsVideosResponseAdapter extends RecyclerView.Adapter<HashTagsVideosResponseAdapter.MyViewHolder> {
    private ArrayList<TemModel> dataList;
    public FragmentActivity mActivity;


    public HashTagsVideosResponseAdapter(ArrayList<TemModel> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.hashtag_videos_response_iteam, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        populateData(position,holder.recyclerView);


    }

    private void populateData(int position, RecyclerView recyclerView) {
        HashTagsVideosListAdapter adapter = new HashTagsVideosListAdapter(dataList, mActivity);
        LinearLayoutManager horizontalLayoutManagaer
                = new LinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(horizontalLayoutManagaer);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView txtHashTag;
        RecyclerView recyclerView;
        View mView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.txtHashTag = mView.findViewById(R.id.txtHashTag);
            this.recyclerView = mView.findViewById(R.id.recyclerView);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

