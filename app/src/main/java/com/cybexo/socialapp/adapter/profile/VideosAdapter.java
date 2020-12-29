package com.cybexo.socialapp.adapter.profile;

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
import com.cybexo.socialapp.activity.videos.VideoPlayActivity;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;
import java.util.Random;


public class VideosAdapter extends RecyclerView.Adapter<VideosAdapter.MyViewHolder> {
    private ArrayList<VideoModel> dataList;
    public FragmentActivity mActivity;

    public VideosAdapter(ArrayList<VideoModel> dataList, FragmentActivity mActivity) {
//        todo add isMyVideo key to make commen adapter for videos
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.profile_videos_item, parent, false);
        return new MyViewHolder(view) {
            @Override
            protected void clear() {

            }
        };
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        if (dataList.get(position).getVideo_thumbnail() != null) {
            Utils.loadVideoThumb(mActivity, AppURL.STORAGE_BASEURL +dataList.get(position).getVideo_thumbnail(), holder.imgVideoThumb);
        }
        holder.txtLikedVideo.setText("" + dataList.get(position).getTotal_likes());
        holder.mView.setOnClickListener(v -> mActivity.startActivity(new Intent(mActivity, VideoPlayActivity.class).putExtra(Constants.ARG_PARAM1, dataList).putExtra(Constants.ARG_PARAM2, position)));
        if (dataList.get(position).getUser()!=null){
            holder.userNme.setText(dataList.get(position).getUser().getUsername());
        }
    }

    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }
    public void clear() {
        dataList.clear();
        notifyDataSetChanged();
    }
    public abstract class MyViewHolder extends RecyclerView.ViewHolder {
        //        GIFView mGifView;
        View mView;
        ImageView imgVideoThumb;
        TextView txtLikedVideo,userNme;
        private int mCurrentPosition;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.userNme = mView.findViewById(R.id.userNme);
            this.imgVideoThumb = mView.findViewById(R.id.imgVideoThumb);
            this.txtLikedVideo = mView.findViewById(R.id.txtLikedVideo);

        }

        protected abstract void clear();

        public void onBind(int position) {
            mCurrentPosition = position;
            clear();
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    public class ProgressHolder extends VideosAdapter.MyViewHolder {
        ProgressHolder(View itemView) {
            super(itemView);
        }

        @Override
        protected void clear() {
        }
    }
}

