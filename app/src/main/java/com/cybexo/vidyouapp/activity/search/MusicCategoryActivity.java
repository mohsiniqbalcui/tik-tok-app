package com.cybexo.vidyouapp.activity.search;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.adapter.sound.SoundCategoryListAdapter;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.handler.MusicApiHandler;
import com.cybexo.vidyouapp.interfaces.MusicCategoryListResponseListener;
import com.cybexo.vidyouapp.model.MusicCategory;
import com.cybexo.vidyouapp.model.response.MusicCategoryResponse;
import com.cybexo.vidyouapp.utils.Utils;

import java.util.ArrayList;

public class MusicCategoryActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = " MusicCategoryActivity ";
    RecyclerView recyclerView;
    ImageView imgBack;
    TextView txtPageTitle;
    ArrayList<MusicCategory> dataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_category);
        intiUI();
    }

    private void intiUI() {
        intiView();

    }

    private void intiView() {

        imgBack = findViewById(R.id.imgBack);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        recyclerView = findViewById(R.id.recyclerView);
        txtPageTitle.setText("Play List");
        loadData();
        intiClickLIstener();
    }

    private void intiClickLIstener() {
        imgBack.setOnClickListener(this);
    }

    private void loadData() {
        showProgressDialog(true);
        MusicApiHandler.setMusicCategoryListData(new MusicCategoryListResponseListener() {
            @Override
            public void onMusicCategoryListResponseListener(MusicCategoryResponse response) {
                showProgressDialog(false);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getData() != null) {
                        dataList = response.getData();
                        if (dataList != null){
                            populateData(dataList);
                        }
                    }
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(MusicCategoryActivity.this, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(MusicCategoryActivity.this, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });
        MusicApiHandler.MusicCategoryListData(MusicCategoryActivity.this, Request.Method.POST, AppURL.CATEGORY_LIST);

    }

    private void populateData(ArrayList<MusicCategory> dataList) {
        Utils.showLoger("populateData "+dataList.size());

        GridLayoutManager gridLayoutManager = new GridLayoutManager(MusicCategoryActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        SoundCategoryListAdapter adapter = new SoundCategoryListAdapter(dataList, MusicCategoryActivity.this);
        recyclerView.setAdapter(adapter);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:

                break;
        }
    }
}