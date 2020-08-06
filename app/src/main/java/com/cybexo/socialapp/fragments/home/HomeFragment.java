package com.cybexo.socialapp.fragments.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

import androidx.fragment.app.FragmentActivity;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.SplashActivity;
import com.cybexo.socialapp.adapter.home.HomeVideoListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.VideoApiHandler;
import com.cybexo.socialapp.interfaces.VideoListResponseListener;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.response.VideoListResponse;
import com.cybexo.socialapp.utils.Utils;
import com.yarolegovich.discretescrollview.DiscreteScrollView;

import org.json.JSONObject;

import java.util.ArrayList;


public class HomeFragment extends BaseFragment {
    private String TAG = " HomeFragment ";
    private FragmentActivity mActivity;
    ArrayList<VideoModel> dataList;
    DiscreteScrollView discreteScrollView;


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
        discreteScrollView = view.findViewById(R.id.discreteScrollView);
        discreteScrollView.getCurrentItem(); //returns adapter position of the currently selected item or -1 if adapter is empty.
        loadData();
    }

    @Override
    protected void loadData() {
        Utils.showLoger(TAG + " loadData");

        VideoApiHandler.setVideoListData(new VideoListResponseListener() {
            @Override
            public void onVideoListResponseListener(VideoListResponse response) {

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
            }
        });
        if (!Utils.retrieveValuesFromSharedPreferences(mActivity ,Constants.USERTOKEN).isEmpty()
                && !Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID).isEmpty()) {
            // if user login
            VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.VIDEO_LIST_WITH_AUTH, new JSONObject());
        }else {
            // visiting user
            VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.VIDEO_LIST_WITH_OUT_AUTH, new JSONObject());
        }
    }


    @Override
    protected void populateData() {
        HomeVideoListAdapter adapter = new HomeVideoListAdapter(dataList, mActivity);
        discreteScrollView.setAdapter(adapter);
    }

    @Override
    protected void fragmentBackPressed() {
    }

    @Override
    public void onResume() {
        super.onResume();
        Utils.showLoger(TAG+" onResume ");
    }

    @Override
    public void onPause() {
        super.onPause();
        Utils.showLoger(TAG+" onPause");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Utils.showLoger(TAG+" onDestroyView");
        HomeVideoListAdapter.videoPlayerWidget.releaseAllVideos();
    }

    @Override
    public void onStop() {
        super.onStop();
        Utils.showLoger(TAG+" onStop");
    }

}