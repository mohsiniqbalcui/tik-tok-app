package com.cybexo.vidyouapp.fragments.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.android.volley.Request;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.adapter.home.HomeVideoListAdapter;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.fragments.BaseFragment;
import com.cybexo.vidyouapp.handler.VideoApiHandler;
import com.cybexo.vidyouapp.model.common.VideoModel;
import com.cybexo.vidyouapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;


public class HomeFragment extends BaseFragment {
    private String TAG = " HomeFragment ";
    private FragmentActivity mActivity;
    ArrayList<VideoModel> dataList;
    HomeVideoListAdapter adapter;
    TextView txtForYou,txtFollowing;
    ViewPager2 view_pager_stories;
    View txtForYouView,txtFollowingView;



    public HomeFragment() {
        // Required empty public constructor
    }


    public static HomeFragment newInstance() {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        Utils.showLoger(TAG);
        mActivity = getActivity();
        initView(view);

    }

    private void initView(View view) {
//        discreteScrollView = view.findViewById(R.id.discreteScrollView);
//        loadData();
        txtForYou= view.findViewById(R.id.txtForYou);
        txtForYouView= view.findViewById(R.id.txtForYouView);
        txtFollowingView= view.findViewById(R.id.txtFollowingView);
        txtFollowing= view.findViewById(R.id.txtFollowing);
        view_pager_stories= view.findViewById(R.id.view_pager_stories);
//        recyclerView= view.findViewById(R.id.recyclerView);


        txtFollowing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadData();
                updateButton(true);
            }
        });
        txtForYou.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadDataForYou();
                updateButton(false);
            }
        });
    }

    private void updateButton(boolean b) {
        if (b){
            txtFollowingView.setVisibility(View.VISIBLE);
            txtForYouView.setVisibility(View.GONE);

        }else {
            txtFollowingView.setVisibility(View.GONE);
            txtForYouView.setVisibility(View.VISIBLE);
        }
    }





    @Override
    protected void loadData() {
        Utils.showLoger(TAG + " loadData");
        showProgressDialog(true);
        VideoApiHandler.setVideoListData(response -> {
            showProgressDialog(false);

            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    if (dataList != null) {
                        populateData();
                    }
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
            if (!Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERTOKEN).isEmpty()
                    && !Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID).isEmpty()) {
                // if user login
                jsonObject.put("follower_type", 0);
                VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.VIDEO_LIST_WITH_AUTH, jsonObject);
            } else {
                // visiting user
                VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.VIDEO_LIST_WITH_OUT_AUTH, jsonObject);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
    protected void loadDataForYou() {
        Utils.showLoger(TAG + " loadData");
showProgressDialog(true);
        VideoApiHandler.setVideoListData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    if (dataList != null) {
                        populateData();
                    }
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
            if (!Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERTOKEN).isEmpty()
                    && !Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID).isEmpty()) {
                // if user login
                jsonObject.put("follower_type", 0);
                VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.FRO_YOU, jsonObject);
            } else {
                // visiting user
                VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.VIDEO_LIST_WITH_OUT_AUTH, jsonObject);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void populateData() {
//         adapter = new HomeVideoListAdapter(dataList, mActivity);
//        discreteScrollView.setAdapter(adapter);

//        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
//        recyclerView.setLayoutManager(gridLayoutManager);
//        view_pager_stories.setOffscreenPageLimit(dataList.size());
         adapter = new HomeVideoListAdapter(dataList, 0, mActivity);
        view_pager_stories.setAdapter(adapter);
        view_pager_stories.setOrientation(ViewPager2.ORIENTATION_VERTICAL);



    }

    @Override
    protected void fragmentBackPressed() {

    }


    @Override
    public void onResume() {
        Utils.showLoger("onResume.......................");
        super.onResume();
    }

    @Override
    public void onPause() {  super.onPause();
        Utils.showLoger("onPause.......................");

        //            adapter.notifyItemChanged(HomeVideoListAdapter.dataPosition);

        if (adapter!=null) adapter.stopmusic();

    }


}