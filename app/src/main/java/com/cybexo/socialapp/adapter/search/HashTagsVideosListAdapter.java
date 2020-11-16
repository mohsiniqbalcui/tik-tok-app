package com.cybexo.socialapp.adapter.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.tags.Tags;

import java.util.ArrayList;
import java.util.Random;

// inner adapter
public class HashTagsVideosListAdapter extends RecyclerView.Adapter<HashTagsVideosListAdapter.MyViewHolder> {
    private ArrayList<Tags> dataList;
    public FragmentActivity mActivity;
    Random rand = new Random();

    public HashTagsVideosListAdapter(ArrayList<Tags> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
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
        if (position == dataList.size()-1) {
            holder.moreContentView.setVisibility(View.VISIBLE);
            holder.imgVideoThumb.setVisibility(View.GONE);
        } else {
            holder.moreContentView.setVisibility(View.GONE);
            holder.imgVideoThumb.setVisibility(View.VISIBLE);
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
        TextView moreContentView;
        ImageView imgVideoThumb;
        View mView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.imgVideoThumb = mView.findViewById(R.id.imgVideoThumb);
//            this.mGifView = mView.findViewById(R.id.main_activity_gif_vie);
            this.moreContentView = mView.findViewById(R.id.moreContentView);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

