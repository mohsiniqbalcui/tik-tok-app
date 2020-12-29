package com.cybexo.socialapp.activity.search;

import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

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
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.common.BannerModel;
import com.cybexo.socialapp.utils.Utils;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;

public class SoundSearchActivity extends BaseActivity implements View.OnClickListener, SearchSavingAdapter.AdapterCallback {
    RecyclerView recyclerView, recyclerViewSearch;
    ArrayList<BannerModel> bannerDataList;
    ArrayList<String> saveSearchHistoryList;
    SearchSavingAdapter searchSavingAdapter;
    LinearLayout favAndDiscoveryLayout;
    TextView btnDiscover, btnFavorite;
    ArrayList<MusicCategory> dataList;
    private ImageSlider imageSlider;
    ImageView imgBack;
    RelativeLayout imgSearch;
    private boolean isFavApiCall;
    SoundCategoryAdapter adapter;
    private boolean isDiscover;
    private boolean isSearch;
    TextView txtMySound;
    EditText edSearchView;
    MediaPlayer mPlayer;
    String search;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sound_search);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI();
    }


    private void intiUI() {
        Utils.showLoger("SoundSearchActivity..");
        intiView();
        clickListener();
        initSlider();
        initClickListener();
        searchHistorySaved();
        setDiscoveryButtonProperty();
        loadData(edSearchView.getText().toString(), isSearch);
        if (!Utils.isUserLogin(this)) {
            favAndDiscoveryLayout.setVisibility(View.GONE);
        }


    }


    private void intiView() {
        imgBack = findViewById(R.id.imgBack);
        imgSearch = findViewById(R.id.imgSearch);
        txtMySound = findViewById(R.id.txtMySound);
        btnDiscover = findViewById(R.id.btnDiscover);
        imageSlider = findViewById(R.id.image_slider);
        btnFavorite = findViewById(R.id.btnFavorite);
        edSearchView = findViewById(R.id.edSearchView);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerViewSearch = findViewById(R.id.recyclerViewSearch);
        favAndDiscoveryLayout = findViewById(R.id.favAndDiscoveryLayout);
        mPlayer = new MediaPlayer();
    }

    private void searchHistorySaved() {
        saveSearchHistoryList = new ArrayList<>();
        edSearchView.setOnFocusChangeListener((view, b) -> {

            imageSlider.setVisibility(View.GONE);
            favAndDiscoveryLayout.setVisibility(View.GONE);
            recyclerView.setVisibility(View.GONE);
            loadDataSearchSaved();


        });
        edSearchView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

                recyclerViewSearch.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);

            }
        });


    }

    private void initClickListener() {
        edSearchView.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                Utils.showLoger("SearchTabsActivity intiClickListener ");
                updateSearchView(true);
                Utils.hideKeyboardFrom(this);
                if (!edSearchView.getText().toString().isEmpty()) {
                    loadData(edSearchView.getText().toString(), isSearch);
                    insertItem(edSearchView.getText().toString());
                }


                return true;
            }
            return false;
        });
    }

    private void loadDataSearchSaved() {
        Utils.showLoger("loadDataSearchSaved  ");
        SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("search_list", null);
        Type type = new TypeToken<ArrayList<String>>() {
        }.getType();
        saveSearchHistoryList = gson.fromJson(json, type);
        if (saveSearchHistoryList == null) {
            saveSearchHistoryList = new ArrayList<>();
        }
        populateSearchHistoryData();
    }


    private void populateSearchHistoryData() {
        recyclerViewSearch.setHasFixedSize(true);
        GridLayoutManager mLayoutManager = new GridLayoutManager(SoundSearchActivity.this, 1);
        searchSavingAdapter = new SearchSavingAdapter(saveSearchHistoryList, SoundSearchActivity.this);
        recyclerViewSearch.setLayoutManager(mLayoutManager);
        HashSet<String> hashSet = new HashSet<>();
        hashSet.addAll(saveSearchHistoryList);
        saveSearchHistoryList.clear();
        saveSearchHistoryList.addAll(hashSet);
        // Collections.reverse(saveSearchHistoryList);
        recyclerViewSearch.setAdapter(searchSavingAdapter);
    }

    private void insertItem(String searchData) {
        saveSearchHistoryList.add((searchData));
        saveSearchHistoryList.size();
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
                if (response.getData() != null) {
                    bannerDataList = response.getData();
                    if (bannerDataList != null) {
                        ArrayList<SlideModel> imageList = new ArrayList<>();
                        for (int i = 0; i < bannerDataList.size(); i++) {
                            imageList.add(new SlideModel(AppURL.STORAGE_BASEURL + bannerDataList.get(i).getImage_url(), "", true));
                        }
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
    }

    private void loadData(String searchKeyWord, boolean isSearch) {
        dataList = new ArrayList<>();
        showProgressDialog(true);
        btnDiscover.setEnabled(false);
        btnFavorite.setEnabled(false);
        MusicApiHandler.setSoundMainCategoryData(response -> {
            showProgressDialog(false);
            btnDiscover.setEnabled(true);
            btnFavorite.setEnabled(true);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                    dataList = response.getData();
                    if (this.isSearch) {
                        populateData(dataList);
                        recyclerView.setVisibility(View.VISIBLE);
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
            isFavApiCall = false;
            if (this.isSearch) {  // for search api for music
                apiUrl = AppURL.SEARCH_SONGS;
                jsonObject.put("keyword", searchKeyWord);
                jsonObject.put("page_no", 0);
            } else {
                if (isDiscover) {
                    // for discover  api for music
                    if (Utils.isUserLogin(this)) {
                        apiUrl = AppURL.TREND_LIST_WITH_AUTH;
                    } else {
                        apiUrl = AppURL.TREND_LIST_WITH_MUSIC;
                    }
                } else {//for fav api for music
                    isFavApiCall = true;
                    apiUrl = AppURL.LIST_MUSIC_FAVORITE_SONGS;
                }
            }

            MusicApiHandler.soundMainCategoryData(SoundSearchActivity.this, Request.Method.POST, apiUrl, jsonObject);
            Utils.showLoger("soundMainCategoryData MusicApiHandler " + apiUrl);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }


    }


    private void prepareData(ArrayList<MusicCategory> dataList) {
        ArrayList<MusicCategory> preparedDataList = new ArrayList<>();

        for (int i = 0; i < dataList.size(); i++) {
            // preparing Category header
            MusicCategory musicCategoryObj = new MusicCategory();
            musicCategoryObj.setCategory(true);
            musicCategoryObj.setId(dataList.get(i).getId());
            musicCategoryObj.setName(dataList.get(i).getName());
            musicCategoryObj.setStatus(dataList.get(i).getStatus());

            preparedDataList.add(musicCategoryObj);
            if (dataList.get(i).getSongs_list() != null) {
                for (int j = 0; j < dataList.get(i).getSongs_list().size(); j++) {
                    MusicCategory musicCategorySongObj = new MusicCategory();
                    musicCategorySongObj.setCategory(false);
                    musicCategorySongObj.setCategory_id(dataList.get(i).getSongs_list().get(j).getCategory_id());
                    musicCategorySongObj.setId(dataList.get(i).getSongs_list().get(j).getId());
                    musicCategorySongObj.setName(dataList.get(i).getSongs_list().get(j).getName());
                    musicCategorySongObj.setArtist(dataList.get(i).getSongs_list().get(j).getArtist());
                    musicCategorySongObj.setSong_url(dataList.get(i).getSongs_list().get(j).getSong_url());
                    musicCategorySongObj.setPath(dataList.get(i).getSongs_list().get(j).getPath());
                    musicCategorySongObj.setThumbnail_url(dataList.get(i).getSongs_list().get(j).getThumbnail_url());
                    musicCategorySongObj.setPlaySound(dataList.get(i).getSongs_list().get(j).isPlaySound());
                    musicCategorySongObj.setSong_is_favorite(dataList.get(i).getSongs_list().get(j).getSong_is_favorite());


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
        adapter = new SoundCategoryAdapter(isFavApiCall, preparedDataList, SoundSearchActivity.this, new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String key, String value) {

                Utils.showLoger("key " + key);
                Utils.showLoger("value " + value);

                Intent intent = new Intent();
                intent.putExtra(Constants.ARG_PARAM1, value);
                intent.putExtra(Constants.ARG_PARAM2, key);
                Constants.SONG_PATH = value;
                Constants.SONG_NAME = key;
                setResult(1, intent);
                finish();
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
                loadData(edSearchView.getText().toString(), isSearch);
                Utils.showLoger("setDiscoveryButtonProperty Calling");
                break;
            case R.id.btnFavorite:
                setFavoriteButtonProperty();
                loadData(edSearchView.getText().toString(), isSearch);
                Utils.showLoger("setFavoriteButtonProperty Calling");
                break;
            case R.id.edSearchView:
                break;
            case R.id.imgSearch:
                updateSearchView(true);
                Utils.hideKeyboardFrom(this);
                if (!edSearchView.getText().toString().isEmpty()) {
                    loadData(edSearchView.getText().toString(), isSearch);
                    insertItem(edSearchView.getText().toString());
                }

                break;
        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 202) {
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtra(Constants.ARG_PARAM1, data.getStringExtra(Constants.ARG_PARAM1));
                Constants.SONG_PATH = data.getStringExtra(Constants.ARG_PARAM1);
                Constants.SONG_NAME = data.getStringExtra(Constants.ARG_PARAM2);
                setResult(1, intent);
                finish();
            }
        }
    }

    @Override
    public void onMethodCallback(String s) {
        // get your value here
        Utils.showLoger("Search Value in activity " + s);
        search = s;
        edSearchView.setText(s);

        updateSearchView(true);
        Utils.hideKeyboardFrom(this);
        loadData(search, isSearch);
        insertItem(search);


    }

    private void setDiscoveryButtonProperty() {
        isDiscover = true;
        updateSearchView(false);
        btnDiscover.setBackgroundResource(R.drawable.left_round__darker_bg);
        btnFavorite.setBackgroundResource(R.drawable.email_inactive_round_bg);
        btnDiscover.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnFavorite.setTextColor(Utils.getColor(this, R.color.colorBlack));


    }

    private void setFavoriteButtonProperty() {
        isDiscover = false;
        updateSearchView(false);
        btnFavorite.setBackgroundResource(R.drawable.right_round_darker_bg);
        btnDiscover.setBackgroundResource(R.drawable.left_round_white_bg);
        btnFavorite.setTextColor(Utils.getColor(this, R.color.colorWhite));
        btnDiscover.setTextColor(Utils.getColor(this, R.color.colorBlack));
    }

    private void updateSearchView(boolean isSearch) {
        this.isSearch = isSearch;
        if (isSearch) {
            imageSlider.setVisibility(View.GONE);
            favAndDiscoveryLayout.setVisibility(View.GONE);
            recyclerView.setVisibility(View.GONE);
            recyclerViewSearch.setVisibility(View.GONE);
        } else {
            imageSlider.setVisibility(View.VISIBLE);
            favAndDiscoveryLayout.setVisibility(View.VISIBLE);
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
        Utils.showLoger("onPause..............................................................");
        if (adapter != null)
            adapter.stopMusic();
    }

}