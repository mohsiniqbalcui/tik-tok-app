package com.cybexo.vidyouapp.adapter.sound;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.interfaces.CommonTwoValueListener;
import com.cybexo.vidyouapp.model.common.AudioModel;
import com.cybexo.vidyouapp.utils.Utils;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

import java.io.IOException;
import java.util.ArrayList;


public class MyPhoneSoundListAdapter extends RecyclerView.Adapter<MyPhoneSoundListAdapter.MyViewHolder> {

    private ArrayList<AudioModel> dataList;
    public FragmentActivity mActivity;
    CommonTwoValueListener commonTwoValueListener;
    private RecyclerView mRecyclerView;
    int prePosition = -1;
    boolean isLocalMusic;
    MediaPlayer mPlayer;

    public MyPhoneSoundListAdapter(boolean isLocalMusic, ArrayList<AudioModel> dataList, FragmentActivity mActivity, CommonTwoValueListener commonTwoValueListener) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.commonTwoValueListener = commonTwoValueListener;
        this.isLocalMusic = isLocalMusic;
        mPlayer = new MediaPlayer();
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.my_phone_sound_list_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        mRecyclerView = recyclerView;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        holder.btn_Fav.setVisibility(View.GONE);

        holder.toggle_audio.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                dataList.get(position).setPlaySound(true);
                try {
                    mPlayer.reset();
                    Uri myUri1 = Uri.parse(dataList.get(position).getPath());
                    mPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                    mPlayer.setDataSource(mActivity, myUri1);
                    mPlayer.prepare();
                    dataList.get(position).setPlaySound(true);
                    mPlayer.start();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (prePosition != -1 && prePosition != position) {
                    dataList.get(prePosition).setPlaySound(false);
                    holder.btn_Done.setVisibility(View.GONE);
                }
                holder.btn_Done.setVisibility(View.VISIBLE);
                YoYo.with(Techniques.BounceInRight)
                        .duration(500)
                        .repeat(0)
                        .playOn(holder.btn_Done);
            } else {
                holder.btn_Done.setVisibility(View.GONE);
                if (prePosition == position) {
                    if (mPlayer.isPlaying()) {
                        mPlayer.stop();
                        dataList.get(position).setPlaySound(false);
                    }
                } else {
                    dataList.get(prePosition).setPlaySound(false);
                }
            }
//            if (prePosition != -1) {
//                if (prePosition==position){
//                    notifyDataSetChanged();
//                }else {
//                    notifyItemChanged(prePosition);
//                }
//            }

            if (prePosition != -1) {
                if (prePosition == position) {
                    if (mRecyclerView != null && !mRecyclerView.isComputingLayout()) {
                        notifyDataSetChanged();
                    }

                } else {

                    if (mRecyclerView != null && !mRecyclerView.isComputingLayout()) {
                        notifyItemChanged(prePosition);
                    }
                }
            }
            prePosition = position;


        });
        holder.toggle_audio.setChecked(dataList.get(position).isPlaySound());
        holder.btn_Done.setOnClickListener(v -> {
            mPlayer.stop();
            commonTwoValueListener.onCommonTwoValueListener(dataList.get(position).getAlbum_name(), dataList.get(position).getPath());
        });

        holder.txtSoundName.setText(dataList.get(position).getAlbum_name());
        holder.txtSoundAlbumb.setText(dataList.get(position).getArtist());

    }

    public void stopmusic() {
        Utils.showLoger("stopmusic call ");
        if (mPlayer != null)
            mPlayer.stop();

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
        TextView txtSoundAlbumb, txtSoundName, txtSoundTime;
        ToggleButton toggle_audio;
        ToggleButton btn_Fav;
        ProgressBar loader;
        Button btn_Done;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.loader = view.findViewById(R.id.loader);
            this.btn_Fav = view.findViewById(R.id.btn_Fav);
            this.btn_Done = view.findViewById(R.id.btn_Done);
            this.toggle_audio = view.findViewById(R.id.toggle_audio);
            this.txtSoundTime = view.findViewById(R.id.txtSoundTime);
            this.txtSoundName = view.findViewById(R.id.txtSoundName);
            this.txtSoundAlbumb = view.findViewById(R.id.txtSoundAlbumb);
        }
    }


    @Override
    public int getItemViewType(int position) {
        return position;
    }

}

