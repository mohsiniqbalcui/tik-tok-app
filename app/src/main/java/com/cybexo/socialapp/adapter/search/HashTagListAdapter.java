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
//  pagination
    private boolean isLoaderVisible = false;

    public HashTagListAdapter(ArrayList<Tags> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        switch (viewType) {
            case Constants.VIEW_TYPE_NORMAL:
                return new MyViewHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.hashtag_list_iteam, parent, false)) {
                    @Override
                    protected void clear() {

                    }
                };
            case Constants.VIEW_TYPE_LOADING:
                return new ProgressHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.progressbar_layout, parent, false));
            default:
                return null;
        }
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        holder.onBind(position);
        holder.tagsName.setText("#" + dataList.get(position).getName());
        holder.txtTagsCount.setText(dataList.get(position).getTags_videos_count() + " views");
        holder.mView.setOnClickListener(v -> {

            Intent intent = new Intent(mActivity, VideoAgainstSoundActivity.class);
            intent.putExtra(Constants.ARG_PARAM1, dataList.get(position).getId());
            intent.putExtra(Constants.ARG_PARAM2, dataList.get(position).getName());
            intent.putExtra(Constants.ARG_PARAM3, dataList.get(position).getTags_videos_count() + " Videos");
            Utils.showLoger("ARG_PARAM3 " + dataList.get(position).getTags_videos_count());

            intent.putExtra(Constants.ARG_PARAM4, false);

            mActivity.startActivity(intent);
            mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
        });


    }

    @Override
    public int getItemViewType(int position) {
        if (isLoaderVisible) {
            return position == dataList.size() - 1 ? Constants.VIEW_TYPE_LOADING : Constants.VIEW_TYPE_NORMAL;
        } else {
            return Constants.VIEW_TYPE_NORMAL;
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

    }
    public class ProgressHolder extends HashTagListAdapter.MyViewHolder {
        ProgressHolder(View itemView) {
            super(itemView);
        }

        @Override
        protected void clear() {
        }
    }

}

