package com.cybexo.socialapp.activity.search;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.adapter.search.HashTagListAdapter;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.adapter.sound.VideosAgainstSoundAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.handler.UserListHandler;
import com.cybexo.socialapp.handler.VideoApiHandler;
import com.cybexo.socialapp.model.VideoAgainstSoundModel;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.response.VideoListResponse;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

import static com.cybexo.socialapp.interfaces.PaginationListener.PAGE_START;

public class VideoAgainstSoundActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " VideoAgainstSoundActivity ";
    ArrayList<VideoAgainstSoundModel> dataList;


    private String songName, songAlbumName, song_id;
    TextView txtPageTitle, txtSongName, txtAlbumName;
    private LinearLayout addFavorite;
    RecyclerView recyclerView;
    private ImageView imgBack, musicImageID, hashTagID;
    private boolean isHashTag;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_against_sound);

        Intent mIntent = getIntent();
        song_id = mIntent.getStringExtra(Constants.ARG_PARAM1);
        songName = mIntent.getStringExtra(Constants.ARG_PARAM2);
        songAlbumName = mIntent.getStringExtra(Constants.ARG_PARAM3);
        isHashTag = mIntent.getBooleanExtra(Constants.ARG_PARAM4,true);
        Utils.showLoger("songID " + song_id);
        Utils.showLoger("songName " + songName);
        Utils.showLoger("songAlbumName " + songAlbumName);
        Utils.showLoger("isHashTag " + isHashTag);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG);
        initView();
        loadData();
    }

    private void initView() {
        txtPageTitle = findViewById(R.id.txtPageTitle);
        recyclerView = findViewById(R.id.recyclerView);
        txtSongName = findViewById(R.id.songName);
        txtAlbumName = findViewById(R.id.albumName);
        imgBack = findViewById(R.id.imgBack);
        musicImageID = findViewById(R.id.musicImageID);
        addFavorite = findViewById(R.id.addFavorite);
        hashTagID = findViewById(R.id.hashTagID);
        txtSongName.setText(songName);
        txtAlbumName.setText(songAlbumName);

        if (isHashTag){
            hashTagID.setVisibility(View.GONE);
            musicImageID.setVisibility(View.VISIBLE);
        }else{
            hashTagID.setVisibility(View.VISIBLE);
            musicImageID.setVisibility(View.GONE);
            addFavorite.setVisibility(View.GONE);
        }
        initClickListener();
    }

    private void initClickListener() {
        recyclerView.setHasFixedSize(true);
        imgBack.setOnClickListener(this);
    }

    private void loadData() {

        dataList = new ArrayList<>();
        showProgressDialog(true);
        VideoApiHandler.setVideoAgainstSoundListData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    Utils.showLoger("dataList loadData " + dataList);
                    populateData();
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(this, "Error " + response.getMessage());
                } else {
                    Utils.showToast(this, "Error " + Constants.Connection_Error);
                }
            }
        });
        String apiUrl = "";
        try {
            JSONObject jsonObject = new JSONObject();

            if (isHashTag) {
                apiUrl = AppURL.VIDEOS_AGAINST_SOUNDS;
                jsonObject.put("song_id", song_id);
            } else {
                apiUrl = AppURL.SEARCH_TAG_LIST;
                jsonObject.put("keyword", songName);
                jsonObject.put("page_no", Constants.API_PAGE_NUMBER_KEY);
            }

            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, 0);

            VideoApiHandler.videoAgainstSoundListData(this, Request.Method.POST, apiUrl, jsonObject);
        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAgainstSoundAdapter adapter = new VideosAgainstSoundAdapter(dataList, this);
        recyclerView.setAdapter(adapter);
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