package com.cybexo.socialapp.adapter.sound;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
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
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.common.AudioModel;
import com.cybexo.socialapp.utils.Utils;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Random;


public class ApiSoundListAdapter extends RecyclerView.Adapter<ApiSoundListAdapter.MyViewHolder> {

    private ArrayList<AudioModel> dataList;
    public FragmentActivity mActivity;
    CommonTwoValueListener commonTwoValueListener;
    Random rand = new Random();
    int prePosition = -1;
    boolean isLocalMusic;
    MediaPlayer mPlayer;
    Uri myUri1;
    String path;

    public ApiSoundListAdapter(boolean isLocalMusic, ArrayList<AudioModel> dataList, FragmentActivity mActivity, CommonTwoValueListener commonTwoValueListener) {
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

        holder.toggle_audio.setOnCheckedChangeListener((buttonView, isChecked) -> {
            holder.loader.setVisibility(View.VISIBLE);
            new DownloadTask(mActivity,holder.loader, String.valueOf(myUri1));
            if (isChecked) {
                dataList.get(position).setPlaySound(true);
                try {

                    mPlayer.reset();
                    Utils.showLoger("song url " + AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
                    myUri1 = Uri.parse(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
                    URL url = new URL(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
                    mPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                    mPlayer.setDataSource(mActivity, myUri1);
                    dataList.get(position).setPlaySound(true);
                   // mPlayer.prepare();
                    mPlayer.setOnPreparedListener(mp -> mp.start());
                    mPlayer.prepareAsync();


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
        });


        holder.toggle_audio.setChecked(dataList.get(position).isPlaySound());


        holder.btn_Done.setOnClickListener(view -> {
            commonTwoValueListener.onCommonTwoValueListener("Done", dataList.get(position).getPath());
            Utils.showToast(view.getContext(), "Path" + path);
        });



        holder.btn_Done.setOnClickListener(v -> commonTwoValueListener.onCommonTwoValueListener("Done", dataList.get(position).getPath()));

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
    public int getItemViewType(int position) {
        return position;
    }


    /*private void startDownload() {
        new DownloadFileAsync().execute(String.valueOf(myUri1));
    }*/

    public class DownloadTask {

        private static final String TAG = "Download Task";
        private Context context;
        private ProgressBar buttonProgressBar;
        private String downloadUrl = "", downloadFileName = "";

        public DownloadTask(Context context, ProgressBar buttonProgressBar, String downloadUrl) {
            this.context = context;
            this.buttonProgressBar = buttonProgressBar;
            this.downloadUrl = downloadUrl;

            //Start Downloading Task
            new DownloadFileAsync().execute(downloadUrl);
        }

        public class DownloadFileAsync extends AsyncTask<String, String, String> {

            @Override
            protected void onPreExecute() {
                super.onPreExecute();
                Utils.showLoger("onPreExecute.........................................................");
                //  showDialog(DIALOG_DOWNLOAD_PROGRESS);
            }

            @Override
            protected String doInBackground(String... aurl) {
                int count;
                try {

                    File cacheDir = new File(android.os.Environment.getExternalStorageDirectory(), "EXOSocialFolder");
                    if (!cacheDir.exists())
                        cacheDir.mkdirs();

                    long time = System.currentTimeMillis();
                    File f = new File(cacheDir, "exo-Social-" + "" + time + ".mp3");
                    path = String.valueOf(f);
                    Utils.showLoger("Path of file" + path);
                    URL url = new URL(String.valueOf(myUri1));

                    InputStream input = new BufferedInputStream(url.openStream());
                    OutputStream output = new FileOutputStream(f);

                    byte data[] = new byte[1024];
                    long total = 0;
                    while ((count = input.read(data)) != -1) {
                        total++;
                        Log.e("while", "A" + total);

                        output.write(data, 0, count);
                    }

                    output.flush();
                    output.close();
                    input.close();
                } catch (Exception e) {
                    Utils.showLoger("Exception " + e.getMessage());
                }
                return null;
            }

            protected void onProgressUpdate(String... progress) {
                Utils.showLoger("ANDRO_ASYNC " + progress[0]);
                //     mProgressDialog.setProgress(Integer.parseInt(progress[0]));
            }

            @Override
            protected void onPostExecute(String unused) {
                //      dismissDialog(DIALOG_DOWNLOAD_PROGRESS);
                buttonProgressBar.setVisibility(View.GONE);
                Utils.showLoger(" Download Completed " + unused);
            }
        }
    }

}