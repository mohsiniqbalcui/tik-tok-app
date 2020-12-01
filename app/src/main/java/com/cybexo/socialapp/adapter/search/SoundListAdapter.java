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
import com.cybexo.socialapp.activity.search.VideoAgainstSoundActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.common.AudioModel;

import java.util.ArrayList;
import java.util.Random;


public class SoundListAdapter extends RecyclerView.Adapter<SoundListAdapter.MyViewHolder> {
    private ArrayList<MusicCategory> dataList;
    public FragmentActivity mActivity;
    Random rand = new Random();

    public SoundListAdapter(ArrayList<MusicCategory> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.sound_list_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
//        todo change image view into audio player
        holder.music_name.setText(dataList.get(position).getName());
        holder.album_name.setText(dataList.get(position).getAlbum_name());

        holder.mView.setOnClickListener(v -> {
            Intent intent = new Intent(mActivity, VideoAgainstSoundActivity.class);
            intent.putExtra(Constants.ARG_PARAM1, Integer.parseInt(dataList.get(position).getId()) );
            intent.putExtra(Constants.ARG_PARAM2, dataList.get(position).getName());
            intent.putExtra(Constants.ARG_PARAM3, dataList.get(position).getAlbum_name());
            intent.putExtra(Constants.ARG_PARAM4, true);
            mActivity.startActivity(intent);
            mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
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
        TextView music_name, album_name;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            music_name = mView.findViewById(R.id.music_name);
            album_name = mView.findViewById(R.id.album_name);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

