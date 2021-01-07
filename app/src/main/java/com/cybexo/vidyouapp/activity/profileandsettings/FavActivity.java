package com.cybexo.vidyouapp.activity.profileandsettings;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.BaseActivity;
import com.cybexo.vidyouapp.adapter.profile.FavActivitySectionsPagerAdapter;
import com.cybexo.vidyouapp.utils.Utils;
import com.google.android.material.tabs.TabLayout;

public class FavActivity extends BaseActivity implements View.OnClickListener {
    TextView screenTitle;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger("FavActivity");
        intiView();
        intiClickListener();
        intiViewPager();
    }

    private void intiView() {
        imgBack = findViewById(R.id.imgBack);
        screenTitle = findViewById(R.id.screenTitle);
        screenTitle.setText("Favourites");
    }

    private void intiClickListener() {
        imgBack.setOnClickListener(this);

    }

    private void intiViewPager() {
        FavActivitySectionsPagerAdapter sectionsPagerAdapter = new FavActivitySectionsPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(sectionsPagerAdapter);
        viewPager.setBackgroundColor(Color.WHITE);
        TabLayout tabs = findViewById(R.id.tabs);
        tabs.setupWithViewPager(viewPager);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.imgBack:
                finish();
                break;
        }
    }
}