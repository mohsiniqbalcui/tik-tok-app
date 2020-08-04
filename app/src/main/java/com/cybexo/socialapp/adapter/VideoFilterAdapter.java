package com.cybexo.socialapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.utils.Utils;
import com.cybexo.socialapp.videoEditingModule.filter.FilterType;
import com.cybexo.socialapp.interfaces.VideoFilterValueListener;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;


public class VideoFilterAdapter extends RecyclerView.Adapter<VideoFilterAdapter.MyViewHolder> {
    private List<FilterType> dataList;
    public Context mActivity;
    VideoFilterValueListener filterValueListener;


    public VideoFilterAdapter(List<FilterType> dataList, Context mActivity, VideoFilterValueListener listener) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.filterValueListener = listener;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.video_filter_iteam, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {

        holder.mView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                filterValueListener.onCommonSingleValueListener(position);
            }
        });

        holder.effectImage.setImageResource(Utils.filterImageId(position));
        holder.effectName.setText("E2" +
                " "+position);

    }

    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView effectImage;
        TextView effectName;
        View mView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.effectName = mView.findViewById(R.id.effectName);
            this.effectImage = mView.findViewById(R.id.effectImage);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

