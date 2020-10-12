package com.cybexo.socialapp.activity.search;

import android.content.Intent;
import android.database.Cursor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.common.BaseActivity;
import com.cybexo.socialapp.adapter.sound.MyPhoneSoundListAdapter;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.common.AudioModel;
import com.cybexo.socialapp.utils.Utils;

import java.io.IOException;
import java.util.ArrayList;

public class MyMusicActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " MyMusicActivity ";
    ImageView imgBack;
    TextView txtPageTitle;
    Cursor cursor;
    RecyclerView recyclerView;
    CommonTwoValueListener commonTwoValueListener;
    MediaPlayer mPlayer;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_music);
        intUi();
    }

    private void intUi() {
        Utils.showLoger(TAG);
        intiView();
    }

    private void intiView() {
        mPlayer = new MediaPlayer();
        imgBack = findViewById(R.id.imgBack);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        recyclerView = findViewById(R.id.recyclerView);
        setData();
        intiClickLisetener();
//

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
            Utils.showLoger("c  moveToNext ");
            AudioModel audioModel = new AudioModel();
            String artist = cursor.getString(1);
            String name = cursor.getString(0);
            String album = cursor.getString(2);
            String path = cursor.getString(3);

            audioModel.setName(name);
            audioModel.setAlbum_name(album);
            audioModel.setArtist(artist);
            audioModel.setPath(path);
            Utils.showLoger("Name :" + name + " " + " Album :" + album);
            Utils.showLoger("Path :" + path + " " + " Artist :" + artist);

            songs.add(audioModel);
        }
        if (songs != null) {
            populateData(songs);
        }
        Utils.showLoger("songs size :  " + songs.size());
    }

    private void populateData(ArrayList<AudioModel> songList) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(MyMusicActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        MyPhoneSoundListAdapter adapter = new MyPhoneSoundListAdapter(false, songList, MyMusicActivity.this, new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String key, String value) {

                Utils.showLoger("MyMusicActivity key " + key);
                Utils.showLoger("MyMusicActivity value " + value);
                if (key.equals("musicStart")) {

                    mPlayer.reset();
                    Uri myUri1 = Uri.parse(value);
                    mPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                    try {

                        mPlayer.setDataSource(getApplicationContext(), myUri1);

                    } catch (IllegalArgumentException e) {

                        Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();

                    } catch (SecurityException e) {

                        Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();

                    } catch (IllegalStateException e) {

                        Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();

                    } catch (IOException e) {

                        e.printStackTrace();

                    }

                    try {

                        mPlayer.prepare();

                    } catch (IllegalStateException e) {

                        Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();

                    } catch (IOException e) {

                        Toast.makeText(getApplicationContext(), "You might not set the URI correctly!", Toast.LENGTH_LONG).show();
                    }
                    mPlayer.start();
                } else if (key.equals("musicStop")) {
                    if (mPlayer.isPlaying()) {
                        mPlayer.stop();
                    }
                } else if (key.equals("Done")) {
                    if (mPlayer.isPlaying()) {
                        mPlayer.stop();
                    }

                    Utils.showLoger("MyMusicActivity value "+value);
                    Intent intent = new Intent();
                    intent.putExtra(Constants.ARG_PARAM1, value);
                    setResult(202, intent);
                    finish();//finishing activity

                }

            }
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.imgBack:
                finish();
                break;
        }
    }
}