package com.cybexo.socialapp.adapter.search;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.videos.SelectTagsForVideoActivity;
import com.cybexo.socialapp.model.tags.Tags;

import java.util.ArrayList;


public class SelectTagsListForVideoPostAdapter extends RecyclerView.Adapter<SelectTagsListForVideoPostAdapter.MyViewHolder> {
    private ArrayList<Tags> dataList;
    public Context mActivity;

    public SelectTagsListForVideoPostAdapter(ArrayList<Tags> dataList, Context mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.select_hashtag_iteam, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {

        holder.tagsName.setText(dataList.get(position).getName());
        holder.txtTagsCount.setText(dataList.get(position).getTags_videos_count() + " videos");

        holder.tagsSelectToggle.setChecked(SelectTagsForVideoActivity.selectDataList.contains(dataList.get(position)));

        holder.tagsSelectToggle.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                SelectTagsForVideoActivity.selectDataList.add(dataList.get(position));
            } else {
                SelectTagsForVideoActivity.selectDataList.remove(dataList.get(position));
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
        View mView;
        ToggleButton tagsSelectToggle;
        TextView tagsName, txtTagsCount;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            tagsName = view.findViewById(R.id.tagsName);
            txtTagsCount = view.findViewById(R.id.txtTagsCount);
            tagsSelectToggle = view.findViewById(R.id.tagsSelectToggle);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

