package com.cybexo.socialapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.interfaces.SingleValueListener;
import com.cybexo.socialapp.model.common.TagModel;

import java.util.ArrayList;


public class TagsListAdapter extends RecyclerView.Adapter<TagsListAdapter.MyViewHolder> {

    private ArrayList<TagModel> dataList;
    public FragmentActivity mActivity;
    private SingleValueListener singleValueListener;


    public TagsListAdapter(ArrayList<TagModel> dataList, FragmentActivity mActivity, SingleValueListener valueListener) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.singleValueListener = valueListener;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.simple_text_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
//        todo change image view into audio player
        holder.tagText.setText("#" + dataList.get(position).getName());
        holder.mView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                singleValueListener.onSingleValueListener(dataList.get(position).getName());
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
        TextView tagCount, tagText;

        MyViewHolder(View view) { 
            super(view);
            this.mView = view;
            tagText = mView.findViewById(R.id.tagText);
            tagCount = mView.findViewById(R.id.tagCount);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

