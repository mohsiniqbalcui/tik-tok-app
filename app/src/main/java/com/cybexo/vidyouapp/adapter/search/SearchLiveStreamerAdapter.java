package com.cybexo.vidyouapp.adapter.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.model.common.TemModel;

import java.util.ArrayList;


public class SearchLiveStreamerAdapter extends RecyclerView.Adapter<SearchLiveStreamerAdapter.MyViewHolder> {
    private ArrayList<TemModel> dataList;
    public FragmentActivity mActivity;


    public SearchLiveStreamerAdapter(ArrayList<TemModel> dataList, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.search_live_streamer_view, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {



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

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
//            this.mGifView = mView.findViewById(R.id.main_activity_gif_vie);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


}

