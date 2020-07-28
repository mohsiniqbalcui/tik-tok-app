package com.cybexo.socialapp.activity.search;

import android.graphics.Color;
import android.os.Bundle;

import com.cybexo.socialapp.R;
import com.google.android.material.tabs.TabLayout;

import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.socialapp.adapter.viewPagerAdapter.SearchActivityViewPagerAdapter;

public class SearchTabsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_tabs);
        SearchActivityViewPagerAdapter sectionsPagerAdapter = new SearchActivityViewPagerAdapter(this, getSupportFragmentManager());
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
}