package com.cybexo.vidyouapp.activity.search;

import android.content.Intent;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.adapter.sound.MyPhoneSoundListAdapter;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.interfaces.CommonTwoValueListener;
import com.cybexo.vidyouapp.model.common.AudioModel;
import com.cybexo.vidyouapp.utils.Utils;

import java.util.ArrayList;

public class MyMusicActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " MyMusicActivity ";
    ImageView imgBack;
    TextView txtPageTitle;
    Cursor cursor;
    RecyclerView recyclerView;
    MediaPlayer mPlayer;
    MyPhoneSoundListAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_music);
        intUi();
    }

    private void intUi() {
        Utils.showLoger(TAG);
        intiView();
        setData();
        intiClickLisetener();
    }

    private void intiView() {
        mPlayer = new MediaPlayer();
        imgBack = findViewById(R.id.imgBack);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        recyclerView = findViewById(R.id.recyclerView);


    }

    private void intiClickLisetener() {
        imgBack.setOnClickListener(this);

    }

    private void setData() {
        txtPageTitle.setText("My Sound");
        loadData();
    }

    private void loadData() {
        getAllAudioFromDevice();
    }

    private void getAllAudioFromDevice() {
        String selection = MediaStore.Audio.Media.IS_MUSIC + " != 0";

        String[] projection = {
                MediaStore.Audio.Media._ID,
                MediaStore.Audio.Media.ARTIST,
                MediaStore.Audio.Media.TITLE,
                MediaStore.Audio.Media.DATA,
                MediaStore.Audio.Media.DISPLAY_NAME,
                MediaStore.Audio.Media.DURATION
        };

        cursor = this.managedQuery(
                MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                projection,
                selection,
                null,
                null);
        ArrayList<AudioModel> songs = new ArrayList<AudioModel>();
        while (cursor.moveToNext()) {
            AudioModel audioModel = new AudioModel();
            String artist = cursor.getString(1);
            String name = cursor.getString(0);
            String album = cursor.getString(2);
            String path = cursor.getString(3);

            audioModel.setName(name);
            audioModel.setAlbum_name(album);
            audioModel.setArtist(artist);
            audioModel.setPath(path);

            songs.add(audioModel);
        }
        if (songs != null) {
            populateData(songs);
        }
    }

    private void populateData(ArrayList<AudioModel> songList) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(MyMusicActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
         adapter = new MyPhoneSoundListAdapter(false, songList, MyMusicActivity.this, new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String key, String value) {

                Intent intent = new Intent();
                intent.putExtra(Constants.ARG_PARAM1, value);
                intent.putExtra(Constants.ARG_PARAM2, key);
                Utils.showLoger("ARG_PARAM1 value "+value);
                Utils.showLoger("ARG_PARAM1 key "+key);
                setResult(202, intent);
                finish();

            }
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(mPlayer!=null && adapter!=null){
            mPlayer.stop();
            adapter.stopmusic();
        }
    }

    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.imgBack) {
            finish();

        }
    }
}