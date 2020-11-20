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
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.VideoAgainstSoundModel;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.response.VideoListResponse;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;

public class VideosAgainstSoundAdapter extends RecyclerView.Adapter<VideosAgainstSoundAdapter.MyViewHolder> {
    private ArrayList<VideoAgainstSoundModel> dataList;
    public FragmentActivity mActivity;


    public VideosAgainstSoundAdapter(ArrayList<VideoAgainstSoundModel> dataList, FragmentActivity mActivity) {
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
    public void onBindViewHolder(@NonNull VideosAgainstSoundAdapter.MyViewHolder holder, final int position) {
        Utils.showLoger("onBindViewHolder " + position);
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
        ImageView music_thumb;
        TextView musicCategoryName;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.music_thumb = mView.findViewById(R.id.music_thumb);
            this.musicCategoryName = mView.findViewById(R.id.musicCategoryName);

        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}
