package com.cybexo.socialapp.adapter.sound;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.common.AudioModel;
import com.cybexo.socialapp.utils.Utils;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;


public class MyPhoneSoundListAdapter extends RecyclerView.Adapter<MyPhoneSoundListAdapter.MyViewHolder> {

    private ArrayList<AudioModel> dataList;
    public FragmentActivity mActivity;
    CommonTwoValueListener commonTwoValueListener;
    Random rand = new Random();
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
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        Utils.showLoger("MyPhoneSoundListAdapter ");


//        holder.toggle_audio.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//                if (isChecked) {
//                    new DownloadTask(mActivity, holder.loader, com.cybexo.socialapp.downloadMusic.Utils.downloadMp3Url);
//                    if (prePosition != -1) {
//                        dataList.get(prePosition).setPlaySound(false);
//                        prePosition = position;
//                        dataList.get(position).setPlaySound(true);
//
//                    }
//                    prePosition = position;
//                    if (isLocalMusic) {
//                        Utils.showLoger("in adapter " + dataList.get(position).getPath());
//                        commonTwoValueListener.onCommonTwoValueListener("musicStart", dataList.get(position).getPath());
//                    } else {
//                        // todo send music url
//                        commonTwoValueListener.onCommonTwoValueListener("musicStart", "https://www.hrupin.com/wp-content/uploads/mp3/testsong_20_sec.mp3");
//                    }
//                    notifyDataSetChanged();
//
//                } else {
//                    holder.btn_Done.setVisibility(View.GONE);
//                    if (isLocalMusic) {
//                        Utils.showLoger("in adapter " + dataList.get(position).getPath());
//                        commonTwoValueListener.onCommonTwoValueListener("musicStop", dataList.get(position).getPath());
//                    } else {
//                        // todo send music url
//                        commonTwoValueListener.onCommonTwoValueListener("musicStop", "https://www.hrupin.com/wp-content/uploads/mp3/testsong_20_sec.mp3");
//                    }
//                }
//
//            }
//
//        });

        holder.toggle_audio.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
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
                if (prePosition != -1) {
                    notifyItemChanged(prePosition);
                }
                prePosition = position;
            }


        });
        holder.toggle_audio.setChecked(dataList.get(position).isPlaySound());
        holder.btn_Done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mPlayer.stop();
                commonTwoValueListener.onCommonTwoValueListener("Done", dataList.get(position).getPath());
            }
        });

        holder.txtSoundName.setText(dataList.get(position).getAlbum_name());
        holder.txtSoundAlbumb.setText(dataList.get(position).getArtist());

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
        ToggleButton toggle_audio;
        TextView txtSoundAlbumb, txtSoundName, txtSoundTime;
        Button btn_Done;
        ProgressBar loader;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.loader = view.findViewById(R.id.loader);
            this.btn_Done = view.findViewById(R.id.btn_Done);
            this.toggle_audio = view.findViewById(R.id.toggle_audio);
            this.txtSoundTime = view.findViewById(R.id.txtSoundTime);
            this.txtSoundName = view.findViewById(R.id.txtSoundName);
            this.txtSoundAlbumb = view.findViewById(R.id.txtSoundAlbumb);
        }
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }
}

