package com.cybexo.socialapp.adapter.search;

import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.tags.Tags;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;

import okhttp3.internal.Util;


public class HashTagsVideosResponseAdapter extends RecyclerView.Adapter<HashTagsVideosResponseAdapter.MyViewHolder> {
    CommonTwoValueListener commonTwoValueListener;
    private ArrayList<Tags> dataList;
    public FragmentActivity mActivity;


    public HashTagsVideosResponseAdapter(ArrayList<Tags> dataList, FragmentActivity mActivity) {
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
        holder.txtHashTag.setText(dataList.get(position).getName());

    }

    private void populateData(int position, RecyclerView recyclerView) {
        Utils.showLoger("dataList size before "+dataList.size());
//        VideoModel temVideo = new VideoModel();
//        dataList.get(position).getVideos().add(temVideo);
        Utils.showLoger("dataList size after "+dataList.size());
        HashTagsVideosListAdapter adapter = new HashTagsVideosListAdapter(dataList.get(position).getVideos(), mActivity,dataList.get(position).getName(),dataList.get(position).getId());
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
        TextView moreContentView;
        ImageView imgVideoThumb;
        RelativeLayout videosContent;
        LinearLayout tags_layout;
        View mView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.txtHashTag = mView.findViewById(R.id.txtHashTag);
            this.recyclerView = mView.findViewById(R.id.recyclerView);
            this.imgVideoThumb = mView.findViewById(R.id.imgVideoThumb);
//            this.mGifView = mView.findViewById(R.id.main_activity_gif_vie);
            this.moreContentView = mView.findViewById(R.id.moreContentView);
            this.videosContent = mView.findViewById(R.id.videosContent);
            this.tags_layout = mView.findViewById(R.id.tags_layout);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

