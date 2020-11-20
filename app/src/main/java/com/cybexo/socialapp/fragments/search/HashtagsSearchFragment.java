package com.cybexo.socialapp.fragments.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.adapter.search.HashTagListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.model.tags.Tags;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;


public class HashtagsSearchFragment extends BaseFragment implements View.OnClickListener {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<Tags> dataList;


    public HashtagsSearchFragment() {

    }

    public static HashtagsSearchFragment newInstance() {
        return new HashtagsSearchFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    protected void fragmentBackPressed() {
        mActivity.finish();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.common_recyclerview_layout, container, false);
        intiUi(view);
        return view;
    }

    private void intiUi(View view) {
        mActivity = getActivity();
        recyclerView = view.findViewById(R.id.recyclerView);
    }

    private void intiClickListener() {
        SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                loadHashTagDataData();
                return true;
            }
            return false;
        });

        SearchTabsActivity.imgSearch.setOnClickListener(v -> {
            loadHashTagDataData();
        });

    }

    @Override
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);
        if (visible) {
            loadHashTagDataData();
            intiClickListener();
        }
    }

    private void loadHashTagDataData() {

        dataList = new ArrayList<>();
        showProgressDialog(true);
        TagsListHandler.setTagsResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    populateHashTagData();
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(mActivity, "Error " + response.getMessage());
                } else {
                    Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                }
            }
        });

        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("keyword", SearchTabsActivity.edSearchView.getText().toString());
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, 0);
            TagsListHandler.tagsResponseData(mActivity, Request.Method.POST, AppURL.SEARCH_TAG_LIST, jsonObject);
        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateHashTagData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        HashTagListAdapter adapter = new HashTagListAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void loadData() {
    }

    @Override
    protected void populateData() {
    }


    @Override
    public void onClick(View v) {

    }
}