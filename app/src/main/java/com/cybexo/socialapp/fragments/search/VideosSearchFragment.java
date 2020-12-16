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
import com.cybexo.socialapp.adapter.profile.VideosAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.VideoApiHandler;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;


public class VideosSearchFragment extends BaseFragment {

    ArrayList<VideoModel> dataList;
    FragmentActivity mActivity;
    RecyclerView recyclerView;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.common_recyclerview_layout, container, false);
        intitUi(view);
        return view;
    }

    private void intitUi(View view) {
        //mActivity = getActivity();
        mActivity = (FragmentActivity) view.getContext();
        recyclerView = view.findViewById(R.id.recyclerView);


    }

    public static VideosSearchFragment newInstance() {
        return new VideosSearchFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }


    @Override
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);

        if (visible) {
            loadVideoSearchData();
            intiClickListener();

        }
    }

    private void intiClickListener() {
//        SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {
//            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
//                loadVideoSearchData();
//                return true;
//            }
//            return false;
//        });

        SearchTabsActivity.imgSearch.setOnClickListener(v -> {
            loadVideoSearchData();
        });

    }

    private void loadVideoSearchData() {
        dataList = new ArrayList<>();
        showProgressDialog(true);
        VideoApiHandler.setVideoListData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    populateVideoSearchData();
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
            VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.SEARCH_VIDEOS_LIST, jsonObject);
        } catch (Exception e) {
            Utils.showLoger("Exception      ............."+e.getMessage());
        }
    }

    private void populateVideoSearchData() {
        Utils.showLoger("populateVideoSearchData  ");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void loadData() {
    }

    @Override
    protected void fragmentBackPressed() {
        mActivity.finish();
    }

    @Override
    protected void populateData() {

//        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 3);
//        recyclerView.setLayoutManager(gridLayoutManager);
//        VideosAdapter adapter = new VideosAdapter(dataList, mActivity);
//        recyclerView.setAdapter(adapter);



    }


}