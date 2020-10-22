package com.cybexo.socialapp.activity.search;

import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.adapter.search.SearchSavingAdapter;
import com.cybexo.socialapp.adapter.sound.SoundCategoryAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.BannerHandler;
import com.cybexo.socialapp.handler.MusicApiHandler;
import com.cybexo.socialapp.interfaces.BannerResponseListener;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.common.BannerModel;
import com.cybexo.socialapp.model.common.BannerResponse;
import com.cybexo.socialapp.utils.Utils;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONObject;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class SoundSearchActivity extends BaseActivity implements View.OnClickListener {
    RecyclerView recyclerView, recyclerViewSearch;
    ArrayList<MusicCategory> dataList;
    ArrayList<BannerModel> bannerDataList;
    ArrayList<String> saveSearchHistoryList;
    SearchSavingAdapter searchSavingAdapter;
    ImageView imgBack, imgSearch;
    private ImageSlider imageSlider;
    TextView btnDiscover, btnFavorite;
    TextView txtMySound;
    TabLayout tabs;
    private boolean isDiscover;
    private boolean isSearch;
    MediaPlayer mPlayer;
    EditText edSearchView;
    LinearLayout switchButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sound_search);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI();
    }


    private void intiUI() {
        Utils.showLoger("SoundSearchActivity..");
        imgBack = findViewById(R.id.imgBack);
        recyclerView = findViewById(R.id.recyclerView);
        imageSlider = findViewById(R.id.image_slider);
        txtMySound = findViewById(R.id.txtMySound);
        btnDiscover = findViewById(R.id.btnDiscover);
        btnFavorite = findViewById(R.id.btnFavorite);
        edSearchView = findViewById(R.id.edSearchView);
        imgSearch = findViewById(R.id.imgSearch);
        switchButton = findViewById(R.id.switchButton);
        recyclerViewSearch = findViewById(R.id.recyclerViewSearch);
        setDiscoveryButtonProperty();
        clickListener();
        initSlider();
        loadData("", isSearch);
        searchHistorySaved();



    }

    private void searchHistorySaved() {
        saveSearchHistoryList = new ArrayList<>();
        edSearchView.setOnFocusChangeListener((view, b) -> {
            imageSlider.setVisibility(View.GONE);
            switchButton.setVisibility(View.GONE);
            recyclerView.setVisibility(View.GONE);
            loadDataSearchSaved();

        });

    }


    private void loadDataSearchSaved() {
        Utils.showLoger("loadDataSearchSaved Calling ");
        SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("search_list", null);
        Type type = new TypeToken<ArrayList<String>>() {
        }.getType();
        saveSearchHistoryList = gson.fromJson(json, type);
        if (saveSearchHistoryList == null) {
            saveSearchHistoryList = new ArrayList<>();
            Utils.showLoger("saveSearchHistoryList Calling "+saveSearchHistoryList.size() );
        }
        populateSearchHistoryData();
    }


    private void populateSearchHistoryData() {
        recyclerViewSearch.setHasFixedSize(true);
        GridLayoutManager mLayoutManager = new GridLayoutManager(SoundSearchActivity.this, 1);
        searchSavingAdapter = new SearchSavingAdapter(saveSearchHistoryList, SoundSearchActivity.this);
        recyclerViewSearch.setLayoutManager(mLayoutManager);
        recyclerViewSearch.setAdapter(searchSavingAdapter);
        Utils.showLoger("buildRecyclerView Calling " +  searchSavingAdapter);
    }



    private void insertItem(String searchData) {
        saveSearchHistoryList.add((searchData));
        saveSearchHistoryList.size();
        Utils.showLoger("setInsertData Calling data "+ saveSearchHistoryList.size());
        SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(saveSearchHistoryList);
        editor.putString("search_list", json);
        editor.apply();
        editor.commit();

    }

    private void initSlider() {

        BannerHandler.setBannerResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                    bannerDataList = response.getData();
                    Utils.showLoger("response.getData() != null");
                    if (bannerDataList != null) {
                        Utils.showLoger("bannerDataList size "+bannerDataList.size());

                        //todo uncomment when real data recivied
//                            imageSlider.setImageList(bannerDataList, true);
                        ArrayList<SlideModel> imageList = new ArrayList<>();

                        for (int i =0;i< bannerDataList.size();i++){
                            Utils.showLoger("AppURL.STORAGE_BASEURL+bannerDataList.get(i).getImageUrl() "+AppURL.STORAGE_BASEURL+bannerDataList.get(i).getImage_url());
                            imageList.add(new SlideModel(AppURL.STORAGE_BASEURL+bannerDataList.get(i).getImage_url(), "", true));
                        }

//                        imageList.add(new SlideModel("https://1.bp.blogspot.com/-GUZsgr8my50/XJUWOhyHyaI/AAAAAAAABUo/bljp3LCS3SUtj-judzlntiETt7G294WcgCLcBGAs/s1600/fox.jpg", "", true));
//                        imageList.add(new SlideModel("https://2.bp.blogspot.com/-CyLH9NnPoAo/XJUWK2UHiMI/AAAAAAAABUk/D8XMUIGhDbwEhC29dQb-7gfYb16GysaQgCLcBGAs/s1600/tiger.jpg"));
//                        imageList.add(new SlideModel("https://3.bp.blogspot.com/-uJtCbNrBzEc/XJUWQPOSrfI/AAAAAAAABUs/ZlReSwpfI3Ack60629Rv0N8hSrPFHb3TACLcBGAs/s1600/elephant.jpg", ""));
//                        imageList.add(new SlideModel("https://1.bp.blogspot.com/-GUZsgr8my50/XJUWOhyHyaI/AAAAAAAABUo/bljp3LCS3SUtj-judzlntiETt7G294WcgCLcBGAs/s1600/fox.jpg", "", true));
                        imageSlider.setImageList(imageList, true);


                    }

                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(SoundSearchActivity.this, "Error " + response.getMessage());
                } else {
                    Utils.showToast(SoundSearchActivity.this, "Error " + Constants.Connection_Error);
                }
            }
        });
        BannerHandler.bannerResponseData(SoundSearchActivity.this, Request.Method.POST, AppURL.BANNER_LIST);


//        ArrayList<SlideModel> imageList = new ArrayList<>();
//
//        imageList.add(new SlideModel("https://1.bp.blogspot.com/-GUZsgr8my50/XJUWOhyHyaI/AAAAAAAABUo/bljp3LCS3SUtj-judzlntiETt7G294WcgCLcBGAs/s1600/fox.jpg", "", true));
//        imageList.add(new SlideModel("https://2.bp.blogspot.com/-CyLH9NnPoAo/XJUWK2UHiMI/AAAAAAAABUk/D8XMUIGhDbwEhC29dQb-7gfYb16GysaQgCLcBGAs/s1600/tiger.jpg"));
//        imageList.add(new SlideModel("https://3.bp.blogspot.com/-uJtCbNrBzEc/XJUWQPOSrfI/AAAAAAAABUs/ZlReSwpfI3Ack60629Rv0N8hSrPFHb3TACLcBGAs/s1600/elephant.jpg", ""));
//        imageList.add(new SlideModel("https://1.bp.blogspot.com/-GUZsgr8my50/XJUWOhyHyaI/AAAAAAAABUo/bljp3LCS3SUtj-judzlntiETt7G294WcgCLcBGAs/s1600/fox.jpg", "", true));
//        imageSlider.setImageList(imageList, true);
    }

    private void loadData(String searchKeyWord, boolean isSearch) {
        dataList = new ArrayList<>();
        showProgressDialog(true);

        MusicApiHandler.setSoundMainCategoryData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                    recyclerView.setVisibility(View.VISIBLE);
                    dataList = response.getData();
                    if (this.isSearch) {
                        populateData(dataList);
                    } else {
                        if (isDiscover) {
                            prepareData(dataList);
                        } else {
                            populateData(dataList);
                        }
                    }
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(SoundSearchActivity.this, "Error " + response.getMessage());

                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(SoundSearchActivity.this, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(SoundSearchActivity.this, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });
        String apiUrl = "";
        try {
            JSONObject jsonObject = new JSONObject();
            if (this.isSearch) {  // for search api for music
                apiUrl = AppURL.SEARCH_SONGS;
                jsonObject.put("keyword", searchKeyWord);
                jsonObject.put("page_no", 0);
            } else {
                if (isDiscover) {  // for discover  api for music
                    apiUrl = AppURL.TREND_LIST_WITH_MUSIC;
                } else {    //for fav api for music
                    apiUrl = AppURL.LIST_MUSIC_FAVORITE_SONGS;
                }
            }


            MusicApiHandler.soundMainCategoryData(SoundSearchActivity.this, Request.Method.POST, apiUrl, jsonObject);
            Utils.showLoger("soundMainCategoryData MusicApiHandler " + apiUrl);
            insertItem(searchKeyWord);


        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }


    }


    private void prepareData(ArrayList<MusicCategory> dataList) {
        ArrayList<MusicCategory> preparedDataList = new ArrayList<>();

        Utils.showLoger("dataList " + dataList.size());


        for (int i = 0; i < dataList.size(); i++) {
            Utils.showLoger("Outer loop " + i);
            // preparing Category header
            MusicCategory musicCategoryObj = new MusicCategory();
            musicCategoryObj.setCategory(true);
            musicCategoryObj.setId(dataList.get(i).getId());
            musicCategoryObj.setName(dataList.get(i).getName());
            musicCategoryObj.setStatus(dataList.get(i).getStatus());

            preparedDataList.add(musicCategoryObj);
            if (dataList.get(i).getSongs_list() != null) {
                for (int j = 0; j < dataList.get(i).getSongs_list().size(); j++) {

                    Utils.showLoger("inner  loop " + j);
                    Utils.showLoger("");
                    MusicCategory musicCategorySongObj = new MusicCategory();
                    musicCategorySongObj.setCategory(false);
                    musicCategorySongObj.setCategory_id(dataList.get(i).getSongs_list().get(j).getCategory_id());
                    musicCategorySongObj.setId(dataList.get(i).getSongs_list().get(j).getId());
                    musicCategorySongObj.setAlbum_name(dataList.get(i).getSongs_list().get(j).getName());
                    musicCategorySongObj.setArtist(dataList.get(i).getSongs_list().get(j).getArtist());
                    musicCategorySongObj.setSong_url(dataList.get(i).getSongs_list().get(j).getSong_url());
                    musicCategorySongObj.setPath(dataList.get(i).getSongs_list().get(j).getPath());
                    musicCategorySongObj.setThumbnail_url(dataList.get(i).getSongs_list().get(j).getThumbnail_url());
                    musicCategorySongObj.setPlaySound(dataList.get(i).getSongs_list().get(j).isPlaySound());
                    musicCategorySongObj.setIs_favourite(dataList.get(i).getSongs_list().get(j).getIs_favourite());

                    preparedDataList.add(musicCategorySongObj);


                }
            }

        }

        populateData(preparedDataList);
        Utils.showLoger("populateData");
    }

    private void populateData(ArrayList<MusicCategory> preparedDataList) {
        Utils.showLoger("SoundSearchActivity populateData  ");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(SoundSearchActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        SoundCategoryAdapter adapter = new SoundCategoryAdapter(preparedDataList, SoundSearchActivity.this, new CommonTwoValueListener() {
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

                   /* Intent intent = new Intent();
                    intent.putExtra(Constants.ARG_PARAM1, value);
                    setResult(202, intent);
                    finish();//finishing activity*/


//                    Utils.showLoger("MyMusicActivity value "+value);
//                    Intent intent = new Intent();
//                    intent.putExtra(Constants.ARG_PARAM1, value);
//                    setResult(202, intent);
//                    finish();//finishing activity


                    Intent intent = new Intent();
                    intent.putExtra(Constants.ARG_PARAM1, value);
                    Constants.TEST = value;
                    setResult(1, intent);
                    finish();
                }
            }
        });
        recyclerView.setAdapter(adapter);

    }

    private void clickListener() {
        imgBack.setOnClickListener(this);
        txtMySound.setOnClickListener(this);
        btnDiscover.setOnClickListener(this);
        btnFavorite.setOnClickListener(this);
        edSearchView.setOnClickListener(this);
        imgSearch.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.imgBack:
                finish();
                break;
            case R.id.txtMySound:
                Intent intentMusicActivity = new Intent(SoundSearchActivity.this, MyMusicActivity.class);
                startActivityForResult(intentMusicActivity, 202);

                break;
            case R.id.btnDiscover:
                setDiscoveryButtonProperty();
                Utils.showLoger("setDiscoveryButtonProperty Calling");
                break;
            case R.id.btnFavorite:
                setFavoriteButtonProperty();
                Utils.showLoger("setFavoriteButtonProperty Calling");
                break;
            case R.id.edSearchView:
                break;
            case R.id.imgSearch:
                updateSearchView(true);
                if (!edSearchView.getText().toString().isEmpty()) {
                    loadData(edSearchView.getText().toString(), isSearch);
                }


                break;

        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Utils.showLoger("SoundSearchActivity requestCode " + requestCode);
        Utils.showLoger("SoundSearchActivity resultCode " + resultCode);
        if (requestCode == 202) {
            if (data != null) {
                Utils.showLoger("SoundSearchActivity data recived " + data.getStringExtra(Constants.ARG_PARAM1));

                Intent intent = new Intent();
                intent.putExtra(Constants.ARG_PARAM1, data.getStringExtra(Constants.ARG_PARAM1));
                Constants.TEST = data.getStringExtra(Constants.ARG_PARAM1);
                setResult(1, intent);
                finish();
            }

        }
    }

    private void setDiscoveryButtonProperty() {
        isDiscover = true;
        updateSearchView(false);
        btnDiscover.setBackgroundResource(R.drawable.left_round__darker_bg);
        btnFavorite.setBackgroundResource(R.drawable.email_inactive_round_bg);
        btnDiscover.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnFavorite.setTextColor(Utils.getColor(this, R.color.colorBlack));
        loadData(edSearchView.getText().toString(), isSearch);

    }

    private void setFavoriteButtonProperty() {
        isDiscover = false;
        updateSearchView(false);
        btnFavorite.setBackgroundResource(R.drawable.right_round_darker_bg);
        btnDiscover.setBackgroundResource(R.drawable.left_round_white_bg);
        btnFavorite.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnDiscover.setTextColor(Utils.getColor(this, R.color.colorBlack));
        loadData(edSearchView.getText().toString(), isSearch);
    }

    private void updateSearchView(boolean isSearch) {
        this.isSearch = isSearch;
        if (isSearch) {

            //insertItem(edSearchView.getText().toString());
            imageSlider.setVisibility(View.GONE);
            switchButton.setVisibility(View.GONE);
            recyclerView.setVisibility(View.GONE);
            recyclerViewSearch.setVisibility(View.GONE);

        } else {
            imageSlider.setVisibility(View.VISIBLE);
            switchButton.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.VISIBLE);

        }

    }


    @Override
    protected void onResume() {
        super.onResume();

    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mPlayer != null && mPlayer.isPlaying()) {
            mPlayer.stop();
        }

    }
}