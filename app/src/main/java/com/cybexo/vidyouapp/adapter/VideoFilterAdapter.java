package com.cybexo.vidyouapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.interfaces.VideoFilterValueListener;
import com.cybexo.vidyouapp.videoEditingModule.filter.FilterType;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;


public class VideoFilterAdapter extends RecyclerView.Adapter<VideoFilterAdapter.MyViewHolder> {
    private List<FilterType> dataList;
    public Context mActivity;
    VideoFilterValueListener filterValueListener;


    public VideoFilterAdapter(List<FilterType> dataList, Context mActivity, VideoFilterValueListener listener) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.filterValueListener = listener;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.video_filter_iteam, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {

        holder.mView.setOnClickListener(view -> filterValueListener.onCommonSingleValueListener(position));
        holder.effectName.setText("E " + position);
        setImageForFilter(position, holder.effectImage);


    }


    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        CircleImageView effectImage;
        TextView effectName;
        View mView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.effectName = mView.findViewById(R.id.effectName);
            this.effectImage = mView.findViewById(R.id.effectImage);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    private void setImageForFilter(int position, CircleImageView effectImage) {
        switch (position) {
            case 0:
                effectImage.setImageResource(R.drawable.e0);
                break;
            case 1:
                effectImage.setImageResource(R.drawable.e1);
                break;
            case 2:
                effectImage.setImageResource(R.drawable.e2);
                break;
            case 3:
                effectImage.setImageResource(R.drawable.e3);
                break;
            case 4:
                effectImage.setImageResource(R.drawable.e4);
                break;
            case 5:
                effectImage.setImageResource(R.drawable.e5);
                break;

            case 6:
                effectImage.setImageResource(R.drawable.e6);
                break;
            case 7:
                effectImage.setImageResource(R.drawable.e7);
                break;
            case 8:
                effectImage.setImageResource(R.drawable.e8);
                break;
            case 9:
                effectImage.setImageResource(R.drawable.e9);
                break;
            case 10:
                effectImage.setImageResource(R.drawable.e10);
                break;
            case 11:
                effectImage.setImageResource(R.drawable.e11);
                break;
            case 12:
                effectImage.setImageResource(R.drawable.e12);
                break;
            case 13:
                effectImage.setImageResource(R.drawable.e13);
                break;

            case 14:
                effectImage.setImageResource(R.drawable.e14);
                break;
            case 15:
                effectImage.setImageResource(R.drawable.e15);
                break;
            case 16:
                effectImage.setImageResource(R.drawable.e16);
                break;
            case 17:
                effectImage.setImageResource(R.drawable.e17);
                break;
            case 18:
                effectImage.setImageResource(R.drawable.e18);
                break;
            case 19:
                effectImage.setImageResource(R.drawable.e19);
                break;
            case 20:
                effectImage.setImageResource(R.drawable.e20);
                break;
            case 21:
                effectImage.setImageResource(R.drawable.e21);
                break;
            case 22:
                effectImage.setImageResource(R.drawable.e22);
                break;
            case 23:
                effectImage.setImageResource(R.drawable.e23);
                break;
            case 24:
                effectImage.setImageResource(R.drawable.e24);
                break;
            case 25:
                effectImage.setImageResource(R.drawable.e25);
                break;
            case 26:
                effectImage.setImageResource(R.drawable.e26);
                break;
            case 27:
                effectImage.setImageResource(R.drawable.e27);
                break;
            case 28:
                effectImage.setImageResource(R.drawable.e28);
                break;
            case 29:
                effectImage.setImageResource(R.drawable.e29);
                break;
            case 30:
                effectImage.setImageResource(R.drawable.e30);
                break;
            case 31:
                effectImage.setImageResource(R.drawable.e31);
                break;
            case 32:
                effectImage.setImageResource(R.drawable.e32);
                break;
            case 33:
                effectImage.setImageResource(R.drawable.e33);
                break;
            case 34:
                effectImage.setImageResource(R.drawable.e34);
                break;
            case 35:
                effectImage.setImageResource(R.drawable.e35);
                break;
            case 36:
                effectImage.setImageResource(R.drawable.e36);
                break;
            case 37:
                effectImage.setImageResource(R.drawable.e37);
                break;
            case 38:
                effectImage.setImageResource(R.drawable.e38);
                break;
            case 39:
                effectImage.setImageResource(R.drawable.e39);
                break;
            case 40:
                effectImage.setImageResource(R.drawable.e40);
                break;
            case 41:
                effectImage.setImageResource(R.drawable.e41);
                break;


        }

    }

}

