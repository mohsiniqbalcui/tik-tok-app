package com.cybexo.socialapp.adapter.sound;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SpecificCategoryMusicListActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;


public class SoundCategoryAdapter extends RecyclerView.Adapter<SoundCategoryAdapter.MyViewHolder> {
    private ArrayList<MusicCategory> dataList;
    public FragmentActivity mActivity;
    CommonTwoValueListener commonTwoValueListener;
    MediaPlayer mPlayer;
    int prePosition = -1;
    Uri myUri1;
    String path;
    boolean isUserLogin, isFavApiCall;
    File cacheDir;
    boolean songFound;

    public SoundCategoryAdapter(boolean isFavApiCall, ArrayList<MusicCategory> dataList, FragmentActivity mActivity, CommonTwoValueListener commonTwoValueListener) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.isFavApiCall = isFavApiCall;
        this.commonTwoValueListener = commonTwoValueListener;
        mPlayer = new MediaPlayer();
        if (Utils.isUserLogin(mActivity)) {
            isUserLogin = true;
        }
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
//        populateData(position, holder.recyclerView);
        if (!isUserLogin) {
            holder.btn_Fav.setVisibility(View.GONE);
        }
        if (dataList.get(position).isCategory()) {
            holder.category_Layout.setVisibility(View.VISIBLE);
            holder.music_layout.setVisibility(View.GONE);

            holder.txtSoundCategoryType.setText(dataList.get(position).getName());

        } else {
            holder.category_Layout.setVisibility(View.GONE);
            holder.music_layout.setVisibility(View.VISIBLE);

            holder.txtSoundName.setText(dataList.get(position).getName());
            //holder.txtSoundAlbumb.setText(dataList.get(position).getArtist());
            holder.txtSoundAlbumb.setText(dataList.get(position).getAlbum_name());
            //   holder.txtSoundTime.setText(dataList.get(position).());

        }


        holder.txtSoundCategoryAll.setOnClickListener(v -> {
            Intent intent = new Intent(mActivity, SpecificCategoryMusicListActivity.class);
            mPlayer.stop();
            intent.putExtra(Constants.ARG_PARAM1, dataList.get(position).getName());
            intent.putExtra(Constants.ARG_PARAM2, dataList.get(position).getId());
            mActivity.startActivity(intent);
        });

        holder.toggle_audio.setOnCheckedChangeListener((buttonView, isChecked) -> {
             songFound = false;
            String path = Environment.getExternalStorageDirectory().toString() + "/EXOSocialFolder";
        Utils.showLoger( "Path: " + path);
            File directory = new File(path);
            File[] files = directory.listFiles();
            for (File file : files) {
                Utils.showLoger("FileName:" + file.getName());
                Utils.showLoger("server FileName:" + dataList.get(position).getName() + ".mp3");
                if (file.getName().equals(dataList.get(position).getName() + ".mp3")) {
                    songFound = true;
                    holder.btn_Done.setVisibility(View.VISIBLE);
                    break;
                } else {
                    songFound = false;
                }
            }

            Utils.showLoger("  songFound "+songFound+"    "+dataList.get(position).getName());

            if (songFound) {
                myUri1 = Uri.parse(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
                Utils.showLoger("cacheDir Song name" + cacheDir);
                Utils.showLoger("cacheDir Song URI " + myUri1);
                if (isChecked) {
                    dataList.get(position).setPlaySound(true);
                    try {

                        mPlayer.reset();
                        Utils.showLoger("song url " + AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
                        myUri1 = Uri.parse(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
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
                    //    holder.btn_Done.setVisibility(View.VISIBLE);
              /*  YoYo.with(Techniques.BounceInRight)
                        .duration(500)
                        .repeat(0)
                        .playOn(holder.btn_Done);*/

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

            } else {
                holder.loader.setVisibility(View.VISIBLE);
                new DownloadTask(mActivity, holder.loader, String.valueOf(myUri1), dataList.get(position).getName(), holder.btn_Done);
                if (isChecked) {
                    dataList.get(position).setPlaySound(true);
                    try {

                        mPlayer.reset();
                        Utils.showLoger("song url " + AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
                        myUri1 = Uri.parse(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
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
                    //    holder.btn_Done.setVisibility(View.VISIBLE);
              /*  YoYo.with(Techniques.BounceInRight)
                        .duration(500)
                        .repeat(0)
                        .playOn(holder.btn_Done);*/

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
            }


            if (prePosition == position) {
                notifyDataSetChanged();
            } else {
                notifyItemChanged(prePosition);
            }
            prePosition = position;
        });

        holder.toggle_audio.setChecked(dataList.get(position).isPlaySound());

        holder.btn_Done.setOnClickListener(view -> {
            if (mPlayer != null && mPlayer.isPlaying()) {
                mPlayer.stop();
            }
            if (songFound) {
                commonTwoValueListener.onCommonTwoValueListener(dataList.get(position).getAlbum_name(), String.valueOf(Uri.parse(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url())));
                Utils.showToast(view.getContext(), "Path" + path);
            }else {
                commonTwoValueListener.onCommonTwoValueListener(dataList.get(position).getAlbum_name(), Uri.parse(path).toString());
                Utils.showToast(view.getContext(), "Path" + path);
            }



        });

        if (dataList.get(position).getSong_is_favorite() == 1) {
            holder.btn_Fav.setChecked(true);
        } else {
            if (isFavApiCall) {
                holder.btn_Fav.setChecked(true);
            } else {
                holder.btn_Fav.setChecked(false);
            }
        }

        holder.btn_Fav.setOnCheckedChangeListener((compoundButton, isChecked) -> {
            if (isChecked) {
                if (Utils.isUserLogin(mActivity)) {
                    favoriteSongs(dataList.get(position).getId(), 1);
                } else {
                    Utils.showAuthDialog(mActivity, false);
                }
            } else {
                favoriteSongs(dataList.get(position).getId(), 0);
            }

        });

    }

    public static String getFileName(Uri uri) {
        try {
            String path = uri.getLastPathSegment();
            assert path != null;
            String songName = path.substring(path.lastIndexOf("/") + 1);
            Utils.showLoger("song_name " + songName);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "unknown";
    }

    private void favoriteSongs(String song_id, int status) {
        try {
            CommonApiHandler.setCommonResponse(response -> {
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("is_favorite", status);
            object.put("song_id", song_id);
            CommonApiHandler.commonResponse(mActivity, object, AppURL.MUSIC_FAVORITE_SONGS, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        LinearLayout category_Layout, music_layout;
        ToggleButton toggle_audio;
        TextView txtSoundCategoryType, txtSoundCategoryAll;
        TextView txtSoundAlbumb, txtSoundName, txtSoundTime;
        View mView;
        Button btn_Done;
        ToggleButton btn_Fav;
        ProgressBar loader;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            // view for category header
            this.category_Layout = view.findViewById(R.id.category_Layout);
            this.txtSoundCategoryAll = mView.findViewById(R.id.txtSoundCategoryAll);
            this.txtSoundCategoryType = mView.findViewById(R.id.txtSoundCategoryType);

            // view for music

            this.loader = view.findViewById(R.id.loader);
            this.btn_Fav = view.findViewById(R.id.btn_Fav);
            this.btn_Done = view.findViewById(R.id.btn_Done);
            this.music_layout = view.findViewById(R.id.music_layout);
            this.toggle_audio = view.findViewById(R.id.toggle_audio);
            this.txtSoundTime = mView.findViewById(R.id.txtSoundTime);
            this.txtSoundName = mView.findViewById(R.id.txtSoundName);
            this.txtSoundAlbumb = mView.findViewById(R.id.txtSoundAlbumb);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    public class DownloadTask {

        private static final String TAG = "Download Task";
        private Context context;
        private ProgressBar buttonProgressBar;
        private String downloadUrl = "", downloadFileName = "";
        private String soundName;
        private Button btn_done;

        public DownloadTask(Context context, ProgressBar buttonProgressBar, String downloadUrl, String soundName, Button btn_Done) {
            this.context = context;
            this.buttonProgressBar = buttonProgressBar;
            this.downloadUrl = downloadUrl;
            this.soundName = soundName;
            this.btn_done = btn_Done;

            //Start Downloading Task
            new SoundCategoryAdapter.DownloadTask.DownloadFileAsync().execute(downloadUrl);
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

                    cacheDir = new File(android.os.Environment.getExternalStorageDirectory(), "EXOSocialFolder");
                    if (!cacheDir.exists())
                        cacheDir.mkdirs();

                    long time = System.currentTimeMillis();
                    File f = new File(cacheDir, "" + "" + soundName + ".mp3");
                    path = String.valueOf(f);
                    Utils.showLoger("Path of file :" + path);
                    Utils.showLoger("Uri of file : " + Uri.fromFile(new File(path)));

                    URL url = new URL(String.valueOf(myUri1));
                    Utils.showLoger("url of file" + url);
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
                btn_done.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

}

