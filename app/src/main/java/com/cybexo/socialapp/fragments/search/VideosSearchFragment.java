package com.cybexo.socialapp.fragments.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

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
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.handler.VideoApiHandler;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;


public class VideosSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<VideoModel> dataList;
    String searchKeyWord;

    public VideosSearchFragment() {
    }

    public static VideosSearchFragment newInstance(String param1) {
        VideosSearchFragment fragment = new VideosSearchFragment();
        return fragment;
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.common_recyclerview_layout, container, false);
        intitUi(view);
        return view;
    }

    private void intitUi(View view) {
        mActivity = getActivity();
        recyclerView = view.findViewById(R.id.recyclerView);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }


    @Override
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);
        if (visible) {
            Utils.showLoger("Fragment is active "+ SearchTabsActivity.edSearchView.getText().toString());
            searchKeyWord= SearchTabsActivity.edSearchView.getText().toString();
        }else{
            Utils.showLoger("Fragment is Inactive");

        }
    }

    @Override
    protected void loadData() {
//        dataList = new ArrayList<>();
//        for (int i = 0; i < 15; i++) {
//            TemModel temModel = new TemModel();
//            dataList.add(temModel);
//        }
//        populateData();

        dataList = new ArrayList<>();
        showProgressDialog(true);
        VideoApiHandler.setVideoListData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                    dataList = response.getData();

                    populateData();


                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(mActivity, "Error " + response.getMessage());

                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });
        try {
            JSONObject jsonObject = new JSONObject();


            jsonObject.put("keyword", searchKeyWord);
            jsonObject.put("page_no", 0);


            VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.SEARCH_VIDEOS_LIST, jsonObject);
            Utils.showLoger("Video API Hit " + AppURL.SEARCH_VIDEOS_LIST);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }

    }
    @Override
    protected void fragmentBackPressed() {
        mActivity.finish();
    }
    @Override
    protected void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 2);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);

    }



}