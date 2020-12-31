package com.cybexo.socialapp.activity.videos;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.BaseActivity;
import com.cybexo.socialapp.adapter.search.HashTagListAdapter;
import com.cybexo.socialapp.adapter.search.SelectTagsListForVideoPostAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.model.tags.Tags;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

public class SelectTagsForVideoActivity extends BaseActivity implements View.OnClickListener {
    private String TAG = "SelectTagsForVideoActivity";
    public static  ArrayList<Tags> selectDataList;
    TextView txtPageTitle,txtDone;
    ImageView imgBack;
    RecyclerView recyclerView;
    RelativeLayout imgSearch;
    ArrayList<Tags> dataList;
    EditText edSearchView;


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
        loadData();

    }


    private void intiView() {
        selectDataList = new ArrayList<>();
        txtDone = findViewById(R.id.txtDone);
        txtPageTitle = findViewById(R.id.txtPageTitle);
        edSearchView = findViewById(R.id.edSearchView);
        recyclerView = findViewById(R.id.recyclerView);

        imgSearch = findViewById(R.id.imgSearch);
        imgBack = findViewById(R.id.imgBack);
        txtDone.setVisibility(View.VISIBLE);
        txtPageTitle.setText("Select Tags");

    }

    private void initClickListener() {
        txtDone.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        imgSearch.setOnClickListener(this);
        edSearchView.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                loadData();
                return true;
            }
            return false;
        });


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                finish();
                break;
            case R.id.imgSearch:
                loadData();
                break;
                case R.id.txtDone:
                    Utils.showLoger("selectDataList size "+selectDataList.size());
                    Intent intent = new Intent();
                    intent.putExtra(Constants.ARG_PARAM1, selectDataList);
                    setResult(505, intent);
                    finish();
                break;

        }
    }

    protected void loadData() {

        dataList = new ArrayList<>();
        showProgressDialog(true);
        TagsListHandler.setTagsResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                    dataList = response.getData();
                    populateData();
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(this, "Error " + response.getMessage());

                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(this, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(this, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });

        try {
            String url ="";
            JSONObject jsonObject = new JSONObject();
            if (!edSearchView.getText().toString().isEmpty()) {
                jsonObject.put("keyword", edSearchView.getText().toString());
                url=AppURL.SEARCH_TAG_WITH_OBJECT_LIST;
            }else {
                url=AppURL.SEARCH_TAG_LIST;
            }
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, 0);
            TagsListHandler.tagsResponseData(this, Request.Method.POST, url, jsonObject);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        SelectTagsListForVideoPostAdapter adapter = new SelectTagsListForVideoPostAdapter(dataList, this);
        recyclerView.setAdapter(adapter);

    }
}