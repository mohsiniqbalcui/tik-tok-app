package com.cybexo.socialapp.activity.search;

import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.adapter.sound.ApiSoundListAdapter;
import com.cybexo.socialapp.adapter.sound.SoundCategoryAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.BannerHandler;
import com.cybexo.socialapp.handler.MusicApiHandler;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.utils.Utils;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.android.material.tabs.TabLayout;

import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;

public class SoundSearchActivity extends BaseActivity implements View.OnClickListener {
    RecyclerView recyclerView;
    ArrayList<MusicCategory> dataList;
    ArrayList<SlideModel> bannerDataList;
    ImageView imgBack;
    private ImageSlider imageSlider;
    TextView btnDiscover, btnFavorite;
    TextView txtMySound;
    TabLayout tabs;
    private boolean isDiscover;
    MediaPlayer mPlayer;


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
        setDiscoveryButtonProperty();
        clickListener();
        initSlider();
        loadData();

    }

    private void initSlider() {

        BannerHandler.setBannerResponseData(new BannerResponseListener() {
            @Override
            public void onBannerResponseListener(BannerResponse response) {
                showProgressDialog(false);
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                    if (response.getData() != null) {
                        bannerDataList = response.getData();
                        Utils.showLoger("response.getData() != null");
                        if (dataList != null) {

                            //todo uncomment when real data recivied
//                            imageSlider.setImageList(bannerDataList, true);
                            ArrayList<SlideModel> imageList = new ArrayList<>();

                            imageList.add(new SlideModel("https://1.bp.blogspot.com/-GUZsgr8my50/XJUWOhyHyaI/AAAAAAAABUo/bljp3LCS3SUtj-judzlntiETt7G294WcgCLcBGAs/s1600/fox.jpg", "", true));
                            imageList.add(new SlideModel("https://2.bp.blogspot.com/-CyLH9NnPoAo/XJUWK2UHiMI/AAAAAAAABUk/D8XMUIGhDbwEhC29dQb-7gfYb16GysaQgCLcBGAs/s1600/tiger.jpg"));
                            imageList.add(new SlideModel("https://3.bp.blogspot.com/-uJtCbNrBzEc/XJUWQPOSrfI/AAAAAAAABUs/ZlReSwpfI3Ack60629Rv0N8hSrPFHb3TACLcBGAs/s1600/elephant.jpg", ""));
                            imageList.add(new SlideModel("https://1.bp.blogspot.com/-GUZsgr8my50/XJUWOhyHyaI/AAAAAAAABUo/bljp3LCS3SUtj-judzlntiETt7G294WcgCLcBGAs/s1600/fox.jpg", "", true));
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
            }
        });
        BannerHandler.bannerResponseData(SoundSearchActivity.this, Request.Method.POST, AppURL.BANNER_LIST);


        ArrayList<SlideModel> imageList = new ArrayList<>();

        imageList.add(new SlideModel("https://1.bp.blogspot.com/-GUZsgr8my50/XJUWOhyHyaI/AAAAAAAABUo/bljp3LCS3SUtj-judzlntiETt7G294WcgCLcBGAs/s1600/fox.jpg", "", true));
        imageList.add(new SlideModel("https://2.bp.blogspot.com/-CyLH9NnPoAo/XJUWK2UHiMI/AAAAAAAABUk/D8XMUIGhDbwEhC29dQb-7gfYb16GysaQgCLcBGAs/s1600/tiger.jpg"));
        imageList.add(new SlideModel("https://3.bp.blogspot.com/-uJtCbNrBzEc/XJUWQPOSrfI/AAAAAAAABUs/ZlReSwpfI3Ack60629Rv0N8hSrPFHb3TACLcBGAs/s1600/elephant.jpg", ""));
        imageList.add(new SlideModel("https://1.bp.blogspot.com/-GUZsgr8my50/XJUWOhyHyaI/AAAAAAAABUo/bljp3LCS3SUtj-judzlntiETt7G294WcgCLcBGAs/s1600/fox.jpg", "", true));
        imageSlider.setImageList(imageList, true);
    }

    private void loadData() {
        dataList = new ArrayList<>();
        showProgressDialog(true);

        MusicApiHandler.setSoundMainCategoryData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                    dataList = response.getData();
                    if (isDiscover) {
                        prepareData(dataList);

                    } else {
                        populateData(dataList);
                    }

                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(SoundSearchActivity.this, "Error " + response.getMessage());
                    MusicApiHandler.setSoundMainCategoryData(new SoundMainCategoryResponseListener() {
                        @Override
                        public void onSoundMainCategoryResponseListener(SoundMainCategoryResponse response) {
                            showProgressDialog(false);
                            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                                if (response.getData() != null) {
                                    dataList = response.getData();
                                    Utils.showLoger("response.getData() != null");
                                    if (dataList != null) {
                                        populateData();
                                    }
                                }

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
                    if (isDiscover) {
                        apiUrl = AppURL.CATEGORY_LIST_WITH_Sounds;
                    } else {
                        apiUrl = AppURL.LIST_MUSIC_FAVORITE_SONGS;

                    }

                    MusicApiHandler.soundMainCategoryData(SoundSearchActivity.this, Request.Method.POST, apiUrl, new JSONObject());
                    Utils.showLoger("soundMainCategoryData MusicApiHandler " + apiUrl);

                }


                private void prepareData (ArrayList < MusicCategory > dataList) {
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
                                musicCategorySongObj.setAlbum_name(dataList.get(i).getSongs_list().get(j).getAlbum_name());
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

                private void populateData (ArrayList < MusicCategory > preparedDataList) {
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
                   /* if (mPlayer.isPlaying()) {
                        mPlayer.stop();
                    }*/
                   /* Intent intent = new Intent();
                    intent.putExtra(Constants.ARG_PARAM1, value);
                    setResult(202, intent);
                    finish();//finishing activity*/
                            }
                        }
                    });
                    recyclerView.setAdapter(adapter);

                }

                private void clickListener () {
                    imgBack.setOnClickListener(this);
                    txtMySound.setOnClickListener(this);
                    btnDiscover.setOnClickListener(this);
                    btnFavorite.setOnClickListener(this);
                }

                @Override
                public void onClick (View view){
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

                    }
                }

                @Override
                protected void onActivityResult ( int requestCode, int resultCode,
                @Nullable Intent data){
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

                private void setDiscoveryButtonProperty () {
                    isDiscover = true;
                    btnDiscover.setBackgroundResource(R.drawable.left_round__darker_bg);
                    btnFavorite.setBackgroundResource(R.drawable.email_inactive_round_bg);
                    btnDiscover.setTextColor(Utils.getColor(this, R.color.colorWhite));
                    btnFavorite.setTextColor(Utils.getColor(this, R.color.colorBlack));
                    loadData();

                }

                private void setFavoriteButtonProperty () {
                    isDiscover = false;
                    btnFavorite.setBackgroundResource(R.drawable.right_round_darker_bg);
                    btnDiscover.setBackgroundResource(R.drawable.left_round_white_bg);
                    btnFavorite.setTextColor(Utils.getColor(this, R.color.colorWhite));
                    btnDiscover.setTextColor(Utils.getColor(this, R.color.colorBlack));
                    loadData();
                }

                @Override
                protected void onResume () {
                    super.onResume();

                }

                @Override
                protected void onPause () {
                    super.onPause();

                }
            }