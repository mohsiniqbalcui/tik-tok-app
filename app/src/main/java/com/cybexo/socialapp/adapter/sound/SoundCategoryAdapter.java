package com.cybexo.socialapp.adapter.sound;

import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SpecificCategoryMusicListActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.MusicCategory;

import java.util.ArrayList;


public class SoundCategoryAdapter extends RecyclerView.Adapter<SoundCategoryAdapter.MyViewHolder> {
    private ArrayList<MusicCategory> dataList;
    public FragmentActivity mActivity;

    public SoundCategoryAdapter(ArrayList<MusicCategory> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.sound_category_iteam, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        populateData(position, holder.recyclerView);
        holder.txtSoundCategoryType.setText(dataList.get(position).getName());
        holder.txtSoundCategoryAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mActivity, SpecificCategoryMusicListActivity.class);
                intent.putExtra(Constants.ARG_PARAM1, dataList.get(position).getName());
                intent.putExtra(Constants.ARG_PARAM2, dataList.get(position).getId());
                mActivity.startActivity(intent);
            }
        });
    }

    private void populateData(int position, RecyclerView recyclerView) {
//        Log.d(Constants.DEBUG_KEY, " SoundCategoryAdapter populateData");
//        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
//        recyclerView.setLayoutManager(gridLayoutManager);
//        MyPhoneSoundListAdapter adapter = new MyPhoneSoundListAdapter(false, dataList.get(position).getSongs_list(), mActivity, new CommonTwoValueListener() {
//            @Override
//            public void onCommonTwoValueListener(String valueOne, String valueTwo) {
//            }
//        });
//        recyclerView.setAdapter(adapter);
    }


    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView txtSoundCategoryType, txtSoundCategoryAll;
        RecyclerView recyclerView;
        View mView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.recyclerView = mView.findViewById(R.id.recyclerView);
            this.txtSoundCategoryType = mView.findViewById(R.id.txtSoundCategoryType);
            this.txtSoundCategoryAll = mView.findViewById(R.id.txtSoundCategoryAll);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

