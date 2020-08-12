package com.cybexo.socialapp.fragments.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.home.HomeVideoListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.VideoApiHandler;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;
import com.yarolegovich.discretescrollview.DiscreteScrollView;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;


public class HomeFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " HomeFragment ";
    private FragmentActivity mActivity;
    ArrayList<VideoModel> dataList;
    DiscreteScrollView discreteScrollView;
    View followerLineView, followingLineView;
    int follower_type = 1;
    LinearLayout followerLayout, followingLayout;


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
        intiClickListener();

        loadData();
    }


    private void initView(View view) {
        followingLayout = view.findViewById(R.id.followingLayout);
        followerLayout = view.findViewById(R.id.followerLayout);
        followerLineView = view.findViewById(R.id.followerLineView);
        followingLineView = view.findViewById(R.id.followingLineView);
        discreteScrollView = view.findViewById(R.id.discreteScrollView);
        discreteScrollView.getCurrentItem(); //returns adapter position of the currently selected item or -1 if adapter is empty.
        discreteScrollView.scrollToPosition(0); //position becomes selected
        discreteScrollView.smoothScrollToPosition(0); //position becomes selected with animated scroll
        discreteScrollView.addOnItemChangedListener(new DiscreteScrollView.OnItemChangedListener<RecyclerView.ViewHolder>() {
            @Override
            public void onCurrentItemChanged(@Nullable RecyclerView.ViewHolder viewHolder, int i) {
                Utils.showLoger("onCurrentItemChanged " + i);

            }
        });
    }

    private void intiClickListener() {
        discreteScrollView.setOnClickListener(this);
        followerLineView.setOnClickListener(this);
        followingLayout.setOnClickListener(this);
        followerLayout.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.followerLineView:
            case R.id.followerLayout:
                follower_type = 0;
                loadData();
                break;
            case R.id.followingLineView:
            case R.id.followingLayout:
                follower_type = 1;
                loadData();
                break;
        }
    }

    @Override
    protected void loadData() {
        Utils.showLoger(TAG + " loadData");
        VideoApiHandler.setVideoListData(response -> {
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
            JSONObject object = new JSONObject();
            if (Utils.isUserLogin(mActivity)) {

                object.put("follower_type", follower_type);
                VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.VIDEO_LIST_WITH_AUTH, object);
            } else {

                VideoApiHandler.videoListData(mActivity, Request.Method.POST, AppURL.VIDEO_LIST_WITH_OUT_AUTH, new JSONObject());
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }


    }


    @Override
    protected void populateData() {
        HomeVideoListAdapter adapter = new HomeVideoListAdapter(dataList, mActivity, true);
        discreteScrollView.setAdapter(adapter);
    }

    @Override
    protected void fragmentBackPressed() {
    }

    @Override
    public void onResume() {
        super.onResume();
        Utils.showLoger(TAG + " onResume ");
    }

    @Override
    public void onPause() {
        super.onPause();
        Utils.showLoger(TAG + " onPause");
        HomeVideoListAdapter.videoPlayerWidget.releaseAllVideos();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Utils.showLoger(TAG + " onDestroyView");
        HomeVideoListAdapter.videoPlayerWidget.releaseAllVideos();
    }

    @Override
    public void onStop() {
        super.onStop();
        Utils.showLoger(TAG + " onStop");
        HomeVideoListAdapter.videoPlayerWidget.releaseAllVideos();
    }


}