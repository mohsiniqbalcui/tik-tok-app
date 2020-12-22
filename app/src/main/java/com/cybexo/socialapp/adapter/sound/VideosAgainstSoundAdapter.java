package com.cybexo.socialapp.adapter.sound;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SpecificCategoryMusicListActivity;
import com.cybexo.socialapp.activity.videos.VideoPlayActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.VideoAgainstSoundModel;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.response.VideoListResponse;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;

public class VideosAgainstSoundAdapter extends RecyclerView.Adapter<VideosAgainstSoundAdapter.MyViewHolder> {
    private ArrayList<VideoModel> dataList;
    public FragmentActivity mActivity;


    public VideosAgainstSoundAdapter(ArrayList<VideoModel> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public VideosAgainstSoundAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tags_videos_item, parent, false);
        return new VideosAgainstSoundAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        Utils.showLoger("onBindViewHolder " + position);
        holder.moreContentView.setVisibility(View.GONE);

        if (dataList.get(position).getVideo_thumbnail() != null) {
           // Utils.loadVideoThumb(mActivity, dataList.get(position).getVideo_thumbnail(), holder.imgVideoThumb);
        }

        holder.mView.setOnClickListener(v -> mActivity.startActivity(new Intent(mActivity, VideoPlayActivity.class).putExtra(Constants.ARG_PARAM1, dataList).putExtra(Constants.ARG_PARAM2, position)));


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
        ImageView music_thumb,imgVideoThumb;
        TextView musicCategoryName, moreContentView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.music_thumb = mView.findViewById(R.id.music_thumb);
            this.musicCategoryName = mView.findViewById(R.id.musicCategoryName);
            this.moreContentView = mView.findViewById(R.id.moreContentView);
            this.imgVideoThumb = mView.findViewById(R.id.imgVideoThumb);

        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}
