package com.cybexo.vidyouapp.adapter.search;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.OtherUserProfileActivity;
import com.cybexo.vidyouapp.activity.search.VideoAgainstSoundActivity;
import com.cybexo.vidyouapp.activity.videos.VideoPlayActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.model.common.VideoModel;
import com.cybexo.vidyouapp.utils.Utils;
import com.like.LikeButton;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

// inner adapter
public class HashTagsVideosListAdapter extends RecyclerView.Adapter<HashTagsVideosListAdapter.MyViewHolder> {
    private ArrayList<VideoModel> dataList;
    public FragmentActivity mActivity;
   public String hashName;
   int tagId;


    public HashTagsVideosListAdapter(ArrayList<VideoModel> dataList, FragmentActivity mActivity,String hashName,int tag_id) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.hashName = hashName;
        this.tagId = tag_id;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tags_videos_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        if (dataList.get(position)!= null){
            if (dataList.get(position).getVideo_thumbnail() != null) {
                Utils.loadVideoThumb(mActivity, AppURL.STORAGE_BASEURL +dataList.get(position).getVideo_thumbnail(), holder.imgVideoThumb);
            }
            holder.mView.setOnClickListener(v -> mActivity.startActivity(new Intent(mActivity, VideoPlayActivity.class).putExtra(Constants.ARG_PARAM1, dataList).putExtra(Constants.ARG_PARAM2, position)));

            holder.moreContentView.setOnClickListener(v -> {
                Intent intent = new Intent(mActivity, VideoAgainstSoundActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, tagId);
                intent.putExtra(Constants.ARG_PARAM2, hashName);
                intent.putExtra(Constants.ARG_PARAM3, "");
                intent.putExtra(Constants.ARG_PARAM4, false);
                mActivity.startActivity(intent);
                mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
            });
        }

        if (position == dataList.size() -1) {
            holder.moreContentView.setVisibility(View.VISIBLE);
            holder.imgVideoThumb.setVisibility(View.GONE);
            holder.star_button.setVisibility(View.GONE);
            holder.tinyText.setVisibility(View.GONE);
            holder.profileLayout.setVisibility(View.GONE);
        } else {
            holder.moreContentView.setVisibility(View.GONE);
            holder.imgVideoThumb.setVisibility(View.VISIBLE);
            holder.profileLayout.setVisibility(View.VISIBLE);

        }
        if (dataList.get(position).getUser()!=null){
            holder.userNme.setText(dataList.get(position).getUser().getUsername());
        }
        if (dataList.get(position).getUser()!=null){
            holder.userNme.setText(dataList.get(position).getUser().getUsername());
            Glide
                    .with(mActivity)
                    .load(AppURL.STORAGE_BASEURL + dataList.get(position).getUser().getProfile_image())
                    .centerCrop()
                    .placeholder(R.drawable.ic_user_profile_white)
                    .into(holder.userProfileImage);
            holder.profileLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
                    intent.putExtra(Constants.ARG_PARAM1, String.valueOf(dataList.get(position).getUser().getId()));
                    mActivity.startActivity(intent);
                    mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
                }
            });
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
//        GIFView mGifView;
        TextView moreContentView, tinyText,userNme;
        ImageView imgVideoThumb;
        View mView;
        LikeButton star_button;
        CircleImageView userProfileImage;
        LinearLayout profileLayout;
        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.userNme = mView.findViewById(R.id.userNme);
            this.imgVideoThumb = mView.findViewById(R.id.imgVideoThumb);
//            this.mGifView = mView.findViewById(R.id.main_activity_gif_vie);
            this.moreContentView = mView.findViewById(R.id.moreContentView);
            this.star_button = mView.findViewById(R.id.star_button);
            this.tinyText = mView.findViewById(R.id.tinyText);
            userProfileImage = view.findViewById(R.id.userProfileImage);
            profileLayout = view.findViewById(R.id.profileLayout);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

