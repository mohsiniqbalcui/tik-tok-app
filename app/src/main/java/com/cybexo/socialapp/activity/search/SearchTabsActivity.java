package com.cybexo.socialapp.activity.search;

import android.app.Fragment;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.viewPagerAdapter.SearchActivityViewPagerAdapter;
import com.cybexo.socialapp.fragments.search.SoundsSearchFragment;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.utils.Utils;
import com.cybexo.socialapp.videoEditingModule.AddVideoRecordingCameraActivity;
import com.google.android.material.tabs.TabLayout;

public class SearchTabsActivity extends AppCompatActivity implements View.OnClickListener, CommonTwoValueListener {
// todo replace public static with interface
    public static RelativeLayout imgSearch;
    public static EditText edSearchView;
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
        if (viewPager !=null){
            viewPager.setAdapter(sectionsPagerAdapter);
            viewPager.setOffscreenPageLimit(5);
            viewPager.setBackgroundColor(Color.WHITE);
            TabLayout tabs = findViewById(R.id.tabs);
            tabs.setupWithViewPager(viewPager);
        }


        // Attach the page change listener inside the activity
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            // This method will be invoked when a new page becomes selected.
            @Override
            public void onPageSelected(int position) {
                Utils.showLoger("Selected page position: " + position);
            }
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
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
        edSearchView.setText(searchKeyword);

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override
    public void onClick(View v) {
//        edSearchView.setOnFocusChangeListener((view, b) -> {
//
//            imageSlider.setVisibility(View.GONE);
//            favAndDiscoveryLayout.setVisibility(View.GONE);
//            recyclerView.setVisibility(View.GONE);
//            loadDataSearchSaved();
//
//
//        });
//        edSearchView.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//
//                recyclerViewSearch.setVisibility(View.VISIBLE);
//                recyclerView.setVisibility(View.GONE);
//
//            }
//        });
    }

    @Override
    public void onCommonTwoValueListener(String key, String value) {
        Utils.showLoger("key Send Data Tab Activity :"+ key + " Value Send Data Tab Activity "+ value);
        Intent i = new Intent(this, AddVideoRecordingCameraActivity.class);
        i.putExtra("key_name", key);
        i.putExtra("value_url", value);
        startActivity(i);


    }
}