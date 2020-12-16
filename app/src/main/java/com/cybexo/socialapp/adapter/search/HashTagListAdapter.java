package com.cybexo.socialapp.adapter.search;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.activity.search.VideoAgainstSoundActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.common.VideoAgainstSoundResponse;
import com.cybexo.socialapp.model.tags.Tags;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;
import java.util.Random;


public class HashTagListAdapter extends RecyclerView.Adapter<HashTagListAdapter.MyViewHolder> {
    private ArrayList<Tags> dataList;
    public FragmentActivity mActivity;
    Random rand = new Random();

    private static final int VIEW_TYPE_LOADING = 0;
    private static final int VIEW_TYPE_NORMAL = 1;
    private boolean isLoaderVisible = false;

    public HashTagListAdapter(ArrayList<Tags> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(parent.getContext())
//                .inflate(R.layout.hashtag_list_iteam, parent, false);
//        return new MyViewHolder(view);

        switch (viewType) {
            case VIEW_TYPE_NORMAL:
                return new HashTagListAdapter.MyViewHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.hashtag_list_iteam, parent, false));
            case VIEW_TYPE_LOADING:
                return new HashTagListAdapter.ProgressHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.progressbar_layout, parent, false));
            default:
                return null;
        }
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {

        holder.tagsName.setText("#" +dataList.get(position).getName());
        holder.txtTagsCount.setText(dataList.get(position).getTags_videos_count() + " views");
        holder.mView.setOnClickListener(v -> {

            Intent intent = new Intent(mActivity, VideoAgainstSoundActivity.class);
            intent.putExtra(Constants.ARG_PARAM1, dataList.get(position).getId());
            intent.putExtra(Constants.ARG_PARAM2, dataList.get(position).getName());
            intent.putExtra(Constants.ARG_PARAM3, dataList.get(position).getTags_videos_count()+" Videos");
            Utils.showLoger("ARG_PARAM3 "+dataList.get(position).getTags_videos_count() );

            intent.putExtra(Constants.ARG_PARAM4, false);

            mActivity.startActivity(intent);
            mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
        });



    }

    @Override
    public int getItemViewType(int position) {
        // return position;
        if (isLoaderVisible) {
            return position == dataList.size() - 1 ? VIEW_TYPE_LOADING : VIEW_TYPE_NORMAL;
        } else {
            return VIEW_TYPE_NORMAL;
        }
    }


    @Override
    public int getItemCount() {
//        if (dataList != null) {
//            return dataList.size();
//        }
//        return 0;
        return dataList == null ? 0 : dataList.size();
    }

    public void addItems(ArrayList<Tags> dataList) {
        dataList.addAll(dataList);
        notifyDataSetChanged();
    }

    public void addLoading() {
        isLoaderVisible = true;
        dataList.add(new Tags());
        notifyItemInserted(dataList.size() - 1);
    }

    public void removeLoading() {
        isLoaderVisible = false;
        int position = dataList.size() - 1;
        Tags item = getItem(position);
        if (item != null) {
            dataList.remove(position);
            notifyItemRemoved(position);
        }
    }

    public void clear() {
        dataList.clear();
        notifyDataSetChanged();
    }

    Tags getItem(int position) {
        return dataList.get(position);
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        View mView;
        TextView tagsName, txtTagsCount;
        private int mCurrentPosition;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            tagsName = view.findViewById(R.id.tagsName);
            txtTagsCount = view.findViewById(R.id.txtTagsCount);
        }

        protected void clear() {

        }

        public void onBind(int position) {
            mCurrentPosition = position;
            clear();
        }

        public int getCurrentPosition() {
            return mCurrentPosition;
        }
    }

//    @Override
//    public int getItemViewType(int position) {
//        return position;
//    }


    public class ProgressHolder extends HashTagListAdapter.MyViewHolder {
        ProgressHolder(View itemView) {
            super(itemView);
//            ButterKnife.bind(this, itemView);
        }

        @Override
        protected void clear() {
        }
    }

}

