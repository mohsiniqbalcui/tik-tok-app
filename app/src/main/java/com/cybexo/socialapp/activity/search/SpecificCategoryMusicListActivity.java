package com.cybexo.socialapp.activity.search;

import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.adapter.sound.ApiSoundListAdapter;
import com.cybexo.socialapp.adapter.sound.MyPhoneSoundListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.MusicApiHandler;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.interfaces.SpecificCategoryMusicListResponseListener;
import com.cybexo.socialapp.model.common.AudioModel;
import com.cybexo.socialapp.model.common.SpecificCategoryResponse;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;

public class SpecificCategoryMusicListActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " SpecificCategoryMusicListActivity ";
    RecyclerView recyclerView;
    ImageView imgBack;
    TextView txtPageTitle;
    ArrayList<AudioModel> dataList;
    String categoryName = " testing";
    String categoryID = "";
    MediaPlayer mPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_specific_category_music_list);
        categoryName = getIntent().getStringExtra(Constants.ARG_PARAM1);
        categoryID = getIntent().getStringExtra(Constants.ARG_PARAM2);
        intiUi();



        
    }

    private void intiUi() {
        initView();

    }

    private void initView() {
        Utils.showLoger(TAG);
        mPlayer = new MediaPlayer();
        imgBack = findViewById(R.id.imgBack);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        recyclerView = findViewById(R.id.recyclerView);
        txtPageTitle.setText(categoryName);
        loadData();
        intiClickListener();
    }

    private void loadData() {
        Utils.showLoger(TAG + " loadData");
        showProgressDialog(true);

        MusicApiHandler.setSpecificCategoryMusicListData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData().getSongs();
                    if (dataList != null) {
                            populateData(dataList);

        MusicApiHandler.setSpecificCategoryMusicListData(new SpecificCategoryMusicListResponseListener() {
            @Override
            public void onMusicCategoryListResponseListener(SpecificCategoryResponse response) {
                showProgressDialog(false);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getData() != null) {
                        dataList = response.getData().getSongs();
                        if (dataList != null) {
//                            populateData(dataList);
                        }

                    }
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(SpecificCategoryMusicListActivity.this, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(SpecificCategoryMusicListActivity.this, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });
        JSONObject object = new JSONObject();

        try {
            object.put("category_id", categoryID);
            object.put("page_no", 0);
            MusicApiHandler.SpecificCategoryMusicListData(SpecificCategoryMusicListActivity.this, Request.Method.POST, AppURL.CATEGORY_LIST_AGAINST_CATEGORY, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }


    }


    private void intiClickListener() {
        imgBack.setOnClickListener(this);
    }

    private void populateData(ArrayList<AudioModel> songList) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(SpecificCategoryMusicListActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        ApiSoundListAdapter adapter = new ApiSoundListAdapter(false, songList, SpecificCategoryMusicListActivity.this, new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String key, String value) {

                Utils.showLoger("key " + key);
                Utils.showLoger("value " + value);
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
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.imgBack:
                mPlayer.stop();
                finish();
                break;
        }
    }

    public void onPause(){
        super.onPause();
        mPlayer.stop();
    }
}