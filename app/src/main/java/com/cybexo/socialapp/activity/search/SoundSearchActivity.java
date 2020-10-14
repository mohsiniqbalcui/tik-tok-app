package com.cybexo.socialapp.activity.search;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.adapter.sound.SoundCategoryAdapter;
import com.cybexo.socialapp.adapter.viewPagerAdapter.SearchActivityViewPagerAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.downloadMusic.MainActivity;
import com.cybexo.socialapp.handler.BannerHandler;
import com.cybexo.socialapp.handler.MusicApiHandler;
import com.cybexo.socialapp.interfaces.BannerResponseListener;
import com.cybexo.socialapp.interfaces.SoundMainCategoryResponseListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.SoundMainCategoryResponse;
import com.cybexo.socialapp.model.common.BannerModel;
import com.cybexo.socialapp.model.common.BannerResponse;
import com.cybexo.socialapp.utils.Utils;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.android.material.tabs.TabLayout;

import org.json.JSONObject;

import java.util.ArrayList;

public class SoundSearchActivity extends BaseActivity implements View.OnClickListener {
    RecyclerView recyclerView;
    ArrayList<MusicCategory> dataList;
    ArrayList<SlideModel> bannerDataList;
    ImageView imgBack;
    private ImageSlider imageSlider;
    TextView txtMySound;
    TabLayout tabs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sound_search);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI();
      /*  SearchActivityViewPagerAdapter sectionsPagerAdapter = new SearchActivityViewPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(sectionsPagerAdapter);
        viewPager.setBackgroundColor(Color.WHITE);*/
        tabs = findViewById(R.id.tabsMusic);
        tabs.getTabAt(0).setText("Discover");
        tabs.getTabAt(1).setText("Favorite");
       // tabs.selectTab();
        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if(tabs.getSelectedTabPosition() == 0){
                    Toast.makeText(SoundSearchActivity.this, "Discover " + tabs.getSelectedTabPosition(), Toast.LENGTH_LONG).show();
                }else if(tabs.getSelectedTabPosition() == 1){
                    Toast.makeText(SoundSearchActivity.this, "Favorite " + tabs.getSelectedTabPosition(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

    }


    private void intiUI() {
        Utils.showLoger("SoundSearchActivity..");
        imgBack = findViewById(R.id.imgBack);
        recyclerView = findViewById(R.id.recyclerView);
        imageSlider = findViewById(R.id.image_slider);
        txtMySound = findViewById(R.id.txtMySound);
        clickListener();
        initSlider();
        loadData();
    }

    private void initSlider() {

        BannerHandler.setBannerResponseData(response -> {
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
        showProgressDialog(true);
        MusicApiHandler.setSoundMainCategoryData(response -> {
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
        });
        MusicApiHandler.soundMainCategoryData(SoundSearchActivity.this, Request.Method.POST, AppURL.CATEGORY_LIST_WITH_Sounds, new JSONObject());

    }

    private void populateData() {
        Utils.showLoger("SoundSearchActivity populateData  ");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(SoundSearchActivity.this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        SoundCategoryAdapter adapter = new SoundCategoryAdapter(dataList, SoundSearchActivity.this);
        recyclerView.setAdapter(adapter);

    }

    private void clickListener() {
        imgBack.setOnClickListener(this);
        txtMySound.setOnClickListener(this);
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
        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Utils.showLoger("SoundSearchActivity requestCode " + requestCode);
        Utils.showLoger("SoundSearchActivity resultCode " + resultCode);
        if (requestCode==202){
            if(data!=null){
                Utils.showLoger("SoundSearchActivity data recived "+data.getStringExtra(Constants.ARG_PARAM1));

                Intent intent = new Intent();
                intent.putExtra(Constants.ARG_PARAM1, data.getStringExtra(Constants.ARG_PARAM1));
                Constants.TEST=data.getStringExtra(Constants.ARG_PARAM1);
                setResult(1, intent);
                finish();
            }

        }
    }
}