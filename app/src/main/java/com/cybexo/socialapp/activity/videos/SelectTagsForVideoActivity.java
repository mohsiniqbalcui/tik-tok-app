package com.cybexo.socialapp.activity.videos;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.utils.Utils;

public class SelectTagsForVideoActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = "SelectTagsForVideoActivity";
    TextView txtPageTitle;
    EditText edSearchView;
    ImageView imgBack, imgSearch;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_tags_for_video);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG);
        intiView();
        initClickListener();

    }


    private void intiView() {
        txtPageTitle = findViewById(R.id.txtPageTitle);
        edSearchView = findViewById(R.id.edSearchView);
        imgSearch = findViewById(R.id.imgSearch);
        imgBack = findViewById(R.id.imgBack);

    }

    private void initClickListener() {
        imgBack.setOnClickListener(this);
        imgSearch.setOnClickListener(this);


    }
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                break;
                case R.id.imgSearch:
                break;
        }
    }
}