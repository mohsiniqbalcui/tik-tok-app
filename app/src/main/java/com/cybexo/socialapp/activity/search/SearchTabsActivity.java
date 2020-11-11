package com.cybexo.socialapp.activity.search;

import android.app.Fragment;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.viewPagerAdapter.SearchActivityViewPagerAdapter;
import com.cybexo.socialapp.fragments.search.SoundsSearchFragment;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.utils.Utils;
import com.google.android.material.tabs.TabLayout;

public class SearchTabsActivity extends AppCompatActivity implements View.OnClickListener {

    ImageView imgSearch;
    public static EditText edSearchView;
    String passString;
    String searchKeyword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_tabs);

        searchKeyword = getIntent().getStringExtra("searchData");
        Utils.showLoger("searchKeyword "+ searchKeyword);

        initUI();
        initView();
        SearchActivityViewPagerAdapter sectionsPagerAdapter = new SearchActivityViewPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(sectionsPagerAdapter);
        viewPager.setBackgroundColor(Color.WHITE);
        TabLayout tabs = findViewById(R.id.tabs);
        tabs.setupWithViewPager(viewPager);

        viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });


    }

    private void initUI() {
        imgSearch = findViewById(R.id.imgSearch);
        edSearchView = findViewById(R.id.edSearchView);
    }

    private void initView() {
        imgSearch.setOnClickListener(this);
        passString = edSearchView.getText().toString();
        edSearchView.setText(searchKeyword);

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.imgSearch) {
            Utils.showToast(this, "Search items Click");


        }
    }

}