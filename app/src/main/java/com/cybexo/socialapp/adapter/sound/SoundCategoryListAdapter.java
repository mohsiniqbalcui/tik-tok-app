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
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;


public class SoundCategoryListAdapter extends RecyclerView.Adapter<SoundCategoryListAdapter.MyViewHolder> {
    private ArrayList<MusicCategory> dataList;
    public FragmentActivity mActivity;


    public SoundCategoryListAdapter(ArrayList<MusicCategory> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.music_category_list_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        Utils.showLoger("onBindViewHolder " + position);
        holder.musicCategoryName.setText(dataList.get(position).getName());
        holder.mView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mActivity, SpecificCategoryMusicListActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, dataList.get(position).getName());
                intent.putExtra(Constants.ARG_PARAM2, dataList.get(position).getId());
                mActivity.startActivity(intent);
            }
        });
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

