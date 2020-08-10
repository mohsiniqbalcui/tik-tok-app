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
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.activity.UserVideoPlayActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.common.VideoModel;

import java.util.ArrayList;
import java.util.Random;


public class VideosAdapter extends RecyclerView.Adapter<VideosAdapter.MyViewHolder> {
    private ArrayList<VideoModel> dataList;
    public FragmentActivity mActivity;
    Random rand = new Random();

    public VideosAdapter(ArrayList<VideoModel> dataList, FragmentActivity mActivity) {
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
        holder.mView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mActivity, UserVideoPlayActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, dataList);
                mActivity.startActivity(intent);
                mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
            }
        });


        Glide
                .with(mActivity)
                .load(AppURL.STORAGE_BASEURL + dataList.get(position).getVideo_thumbnail())
                .centerCrop()
                .placeholder(R.drawable.placeholder)
                .into(holder.imgVideoThumb);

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

