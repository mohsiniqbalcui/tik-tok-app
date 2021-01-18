package com.cybexo.vidyouapp.adapter.sound;

import android.Manifest;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cocosw.bottomsheet.BottomSheet;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.home.HomeActivity;
import com.cybexo.vidyouapp.activity.search.SpecificCategoryMusicListActivity;
import com.cybexo.vidyouapp.activity.search.VideoAgainstSoundActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.handler.CommonApiHandler;
import com.cybexo.vidyouapp.interfaces.CommonTwoValueListener;
import com.cybexo.vidyouapp.model.MusicCategory;
import com.cybexo.vidyouapp.utils.Utils;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;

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
import java.util.concurrent.TimeUnit;


public class SoundCategoryAdapter extends RecyclerView.Adapter<SoundCategoryAdapter.MyViewHolder> {
    CommonTwoValueListener commonTwoValueListener;
    private ArrayList<MusicCategory> dataList;
    boolean isUserLogin, isFavApiCall;
    public FragmentActivity mActivity;
    private RecyclerView mRecyclerView;
    int prePosition = -1;
    MediaPlayer mPlayer;
    boolean songFound;
    File cacheDir;
    File fileSound;
    String path;
    Uri myUri1;
    //pagination
    private boolean isLoaderVisible = false;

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

        switch (viewType) {
            case Constants.VIEW_TYPE_NORMAL:
                return new MyViewHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.sound_category_iteam, parent, false)) {
                    @Override
                    protected void clear() {

                    }
                };
            case Constants.VIEW_TYPE_LOADING:
                return new ProgressHolder(
                        LayoutInflater.from(parent.getContext()).inflate(R.layout.progressbar_layout, parent, false));
            default:
                return null;
        }
    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        mRecyclerView = recyclerView;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        Utils.showLoger("onBindViewHolder");
//        soundTimeCount();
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
            holder.txtSoundAlbumb.setText(dataList.get(position).getAlbum_name());

        }


        holder.txtSoundCategoryAll.setOnClickListener(v -> {
            Intent intent = new Intent(mActivity, SpecificCategoryMusicListActivity.class);
            mPlayer.stop();
            intent.putExtra(Constants.ARG_PARAM1, dataList.get(position).getName());
            intent.putExtra(Constants.ARG_PARAM2, dataList.get(position).getId());
            mActivity.startActivity(intent);
        });
        holder.toggle_audio.setChecked(dataList.get(position).isPlaySound());


        holder.toggle_audio.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (buttonView.isChecked()) {

                    songFound = false;
                    String path = Environment.getExternalStorageDirectory().toString() + "/EXOSocialFolder";
                    Utils.showLoger("Path: " + path);
                    Utils.showLoger("Position " + position + " prePosition " + prePosition);
                    File directory = new File(path);
                    File[] files = directory.listFiles();

                    if (files != null)
                        for (File file : files) {
                            if (file.getName().equals(dataList.get(position).getName() + ".mp3")) {
                                songFound = true;
                                holder.btn_Done.setVisibility(View.VISIBLE);
                                YoYo.with(Techniques.BounceInRight)
                                        .duration(500)
                                        .repeat(0)
                                        .playOn(holder.btn_Done);
                                break;
                            } else {
                                songFound = false;

                            }
                        }
                    else {
                        Utils.showLoger("Files not found");
                    }


                    if (songFound) {
                        myUri1 = Uri.parse(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
                        if (isChecked) {
                            dataList.get(position).setPlaySound(true);
                            try {
                                mPlayer.reset();
                                myUri1 = Uri.parse(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url());
                                mPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                                mPlayer.setDataSource(mActivity, myUri1);
                                dataList.get(position).setPlaySound(true);
                                mPlayer.setOnPreparedListener(mp -> mp.start());
                                mPlayer.prepareAsync();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            if (prePosition != -1 && prePosition != position) {
                                dataList.get(prePosition).setPlaySound(false);
                                //         holder.btn_Done.setVisibility(View.GONE);
                            }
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
                                mPlayer.setOnPreparedListener(mp -> mp.start());
                                mPlayer.prepareAsync();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            if (prePosition != -1 && prePosition != position) {
                                dataList.get(prePosition).setPlaySound(false);
                                holder.btn_Done.setVisibility(View.GONE);
                            }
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

//            if (prePosition != -1) {
//                if (prePosition == position) {
//                    notifyDataSetChanged();
//                } else {
//                    notifyItemChanged(prePosition);
//                }
//            }


                    if (prePosition != -1) {
                        if (prePosition == position) {
                            Utils.showLoger("notifyDataSetChanged");
                            notifyDataSetChanged();
                        } else {
                            if (mRecyclerView != null && !mRecyclerView.isComputingLayout()) {
                                notifyItemChanged(prePosition);
                                Utils.showLoger("notifyItemChanged");
                            }
                        }


                    }

                    prePosition = position;


                }
                else {
                    if (mPlayer != null && mPlayer.isPlaying()) {
                        holder.btn_Done.setVisibility(View.GONE);
                        mPlayer.stop();
                        prePosition = position;

                    }
                }


            }
        });
        holder.dotMenu.setOnClickListener(v -> showDotMenuBottomSheet(position));

        holder.btn_Done.setOnClickListener(view -> {
            holder.btn_Done.setEnabled(false);

            if (mPlayer != null && mPlayer.isPlaying()) {
                mPlayer.stop();
            }
            if (songFound) {
                commonTwoValueListener.onCommonTwoValueListener(dataList.get(position).getAlbum_name(), String.valueOf(Uri.parse(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url())));
            } else {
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
        if (dataList.get(position).isPlaySound()) {
            holder.btn_Done.setVisibility(View.VISIBLE);
        } else {
            holder.btn_Done.setVisibility(View.GONE);

        }


//        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
//        retriever.setDataSource(AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url(), new HashMap<String, String>());
//        String time = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);


//        long timeInmillisec = Long.parseLong(time);
//        long duration = timeInmillisec / 1000;
//        long hours = duration / 3600;
//        long minutes = (duration - hours * 3600) / 60;
//        long seconds = duration - (hours * 3600 + minutes * 60);

        holder.musicData.setOnClickListener(v -> {
            Intent intent = new Intent(mActivity, VideoAgainstSoundActivity.class);
            intent.putExtra(Constants.ARG_PARAM1, Integer.parseInt(dataList.get(position).getId()));
            intent.putExtra(Constants.ARG_PARAM2, dataList.get(position).getName());
            intent.putExtra(Constants.ARG_PARAM3, dataList.get(position).getAlbum_name());
            intent.putExtra(Constants.ARG_PARAM4, true);
            mActivity.startActivity(intent);
            mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
        });

    }

    private void showDotMenuBottomSheet(int position) {
        new BottomSheet.Builder(mActivity).title("You Can").sheet(R.menu.music_option_menu).listener(new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                switch (which) {
                    case R.id.share:
                        shareMusicUrl(position);
                        break;
                    case R.id.report:
                        break;
                    case R.id.cancel:
                        break;
                }
            }
        }).show();
    }

    private void shareMusicUrl(int position) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "VidYou App ");
        String shareMessage = "\n" + dataList.get(position).getName() + "\n";
        shareMessage = shareMessage + AppURL.STORAGE_BASEURL + dataList.get(position).getSong_url();
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
        mActivity.startActivity(Intent.createChooser(shareIntent, "Choose One"));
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
    public int getItemViewType(int position) {
        if (isLoaderVisible) {
            return position == dataList.size() - 1 ? Constants.VIEW_TYPE_LOADING : Constants.VIEW_TYPE_NORMAL;
        } else {
            return Constants.VIEW_TYPE_NORMAL;
        }
    }

    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public void clear() {
        dataList.clear();
        notifyDataSetChanged();
    }

    public abstract class MyViewHolder extends RecyclerView.ViewHolder {

        TextView txtSoundCategoryType, txtSoundCategoryAll;
        TextView txtSoundAlbumb, txtSoundName, txtSoundTime;
        LinearLayout category_Layout, music_layout, musicData;
        ToggleButton toggle_audio;
        ToggleButton btn_Fav;
        ProgressBar loader;
        Button btn_Done;
        ImageView dotMenu;
        View mView;
        private int mCurrentPosition;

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
            this.dotMenu = view.findViewById(R.id.dotMenu);
            this.btn_Done = view.findViewById(R.id.btn_Done);
            this.music_layout = view.findViewById(R.id.music_layout);
            this.musicData = view.findViewById(R.id.musicData);
            this.toggle_audio = view.findViewById(R.id.toggle_audio);
            this.txtSoundTime = mView.findViewById(R.id.txtSoundTime);
            this.txtSoundName = mView.findViewById(R.id.txtSoundName);
            this.txtSoundAlbumb = mView.findViewById(R.id.txtSoundAlbumb);

        }

        protected abstract void clear();

        public void onBind(int position) {
            mCurrentPosition = position;
            clear();
        }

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
            }

            @Override
            protected String doInBackground(String... aurl) {
                int count;
                try {

                    cacheDir = new File(android.os.Environment.getExternalStorageDirectory(), "EXOSocialFolder");
                    if (!cacheDir.exists())
                        cacheDir.mkdirs();

                    fileSound = new File(cacheDir, "" + "" + soundName + ".mp3");
                    path = String.valueOf(fileSound);
                    URL url = new URL(String.valueOf(myUri1));
                    InputStream input = new BufferedInputStream(url.openStream());
                    OutputStream output = new FileOutputStream(fileSound);

                    byte data[] = new byte[1024];
                    long total = 0;
                    while ((count = input.read(data)) != -1) {
                        total++;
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
            }

            @Override
            protected void onPostExecute(String unused) {
                buttonProgressBar.setVisibility(View.GONE);
                Utils.showLoger(" Download Completed " + unused);
                btn_done.setVisibility(View.VISIBLE);
                mPlayer.isPlaying();
            }

        }
    }

    private void soundTimeCount() {

        MediaMetadataRetriever mmr = new MediaMetadataRetriever();
        mmr.setDataSource(String.valueOf(fileSound));
        String duration = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
        mmr.release();

        long seconds = TimeUnit.MILLISECONDS.toSeconds(Long.parseLong(duration));
        Utils.showLoger("duration of MP3 Songs" + seconds);

    }

    @Override
    public long getItemId(int position) {
        return position;
    }


    public void stopMusic() {
        if (mPlayer.isPlaying()) {
            mPlayer.stop();
        }

    }

    public class ProgressHolder extends SoundCategoryAdapter.MyViewHolder {
        ProgressHolder(View itemView) {
            super(itemView);
        }

        @Override
        protected void clear() {
        }
    }


}

