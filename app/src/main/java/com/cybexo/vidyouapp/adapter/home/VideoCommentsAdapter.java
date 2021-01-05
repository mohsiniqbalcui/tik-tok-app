package com.cybexo.vidyouapp.adapter.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.model.common.VideoComment;
import com.like.LikeButton;

import java.util.ArrayList;
import java.util.Random;

import de.hdodenhof.circleimageview.CircleImageView;


public class VideoCommentsAdapter extends RecyclerView.Adapter<VideoCommentsAdapter.MyViewHolder> {
    private ArrayList<VideoComment> dataList;
    public Context mActivity;
    Random rand = new Random();

    public VideoCommentsAdapter(ArrayList<VideoComment> dataList, Context mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.video_comments_list_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
//        todo change image view into audio player
        holder.txtSenderName.setText(dataList.get(position).getComment_by().getUsername());
        holder.txtComment.setText(dataList.get(position).getMessage());
        holder.txtComment.setText(dataList.get(position).getMessage());
        holder.commentTime.setText(dataList.get(position).getCreated_at());
        if (dataList.get(position).getComment_by() != null&& dataList.get(position).getComment_by().getProfile_image()!=null) {
            Glide
                    .with(mActivity)
                    .load(AppURL.STORAGE_BASEURL + dataList.get(position).getComment_by().getProfile_image())
                    .centerCrop()
                    .placeholder(R.drawable.ic_user_profile_orange)
                    .into(holder.senderProfile);
        }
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
        CircleImageView senderProfile;
        LikeButton btnLike;
        TextView txtSenderName, txtComment, commentTime;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.btnLike = mView.findViewById(R.id.btnLike);
            this.txtComment = mView.findViewById(R.id.txtComment);
            this.commentTime = mView.findViewById(R.id.commentTime);
            this.txtSenderName = mView.findViewById(R.id.txtSenderName);
            this.senderProfile = mView.findViewById(R.id.senderProfile);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

