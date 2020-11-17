package com.cybexo.socialapp.adapter.profile;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
<<<<<<< HEAD
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.common.VideoModel;
=======
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;
>>>>>>> feature/OtherUserProfile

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

        int int_random = rand.nextInt(10);
//        if (int_random % 3 == 0) {
//            holder.video_thumb.setImageResource(R.drawable.video_placeholder_one);
//        } else {
////            holder.video_thumb.setGifResource("url:https://66.media.tumblr.com/00ba49bb9e8a0f00c66e70322fae3c41/tumblr_pa5rk4M9Y71qhu3vxo2_r2_1280.gifv");
//            holder.video_thumb.setImageResource(R.drawable.video_placeholder_two);
//        }
//        holder.mGifView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                mActivity.startActivity(new Intent(mActivity, VideoPlayActivity.class));
//                MxVideoPlayerWidget.startFullscreen(mActivity, MxVideoPlayerWidget.class, mActivity.getString(R.string.test_videoUrl), "video name");
//            }
//        });

        if (dataList.get(position).getVideo_thumbnail() != null) {
            Utils.loadVideoThumb(mActivity, dataList.get(position).getVideo_thumbnail(), holder.video_thumb);
        }
        holder.txtLikedVideo.setText(""+dataList.get(position).getTotal_likes());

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
        View mView;
        ImageView video_thumb;
        TextView txtLikedVideo;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.video_thumb = mView.findViewById(R.id.video_thumb);
            this.txtLikedVideo = mView.findViewById(R.id.txtLikedVideo);

        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

