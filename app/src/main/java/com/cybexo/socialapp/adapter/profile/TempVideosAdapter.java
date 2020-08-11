package com.cybexo.socialapp.adapter.profile;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.UserVideoPlayActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.common.VideoModel;

import java.util.ArrayList;
import java.util.Random;


public class TempVideosAdapter extends RecyclerView.Adapter<TempVideosAdapter.MyViewHolder> {
    private ArrayList<VideoModel> dataList;
    public FragmentActivity mActivity;
    Random rand = new Random();

    public TempVideosAdapter(ArrayList<VideoModel> dataList, FragmentActivity mActivity) {
//        todo add isMyvideo key to make common adapter for videos
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.profile_videos_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {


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
        ImageView imgVideoThumb;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            imgVideoThumb = mView.findViewById(R.id.imgVideoThumb);
//            this.mGifView = mView.findViewById(R.id.main_activity_gif_vie);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

