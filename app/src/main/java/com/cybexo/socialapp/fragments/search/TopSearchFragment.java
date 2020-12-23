package com.cybexo.socialapp.fragments.search;

import android.content.Intent;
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
import com.cybexo.socialapp.adapter.search.SoundListAdapter;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.adapter.sound.SoundCategoryAdapter;
import com.cybexo.socialapp.adapter.viewPagerAdapter.SearchActivityViewPagerAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.TopListHandler;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;


public class TopSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerViewSound, recyclerViewVideo, recyclerViewUser;
    ArrayList<MusicCategory> musicDataList;
    ArrayList<VideoModel> videoDataList;
    ArrayList<User> userDataList;
    String searchKeyWord;
    private CommonTwoValueListener mCallback;


    public TopSearchFragment() {
    }


    public static TopSearchFragment newInstance() {
        return new TopSearchFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    protected void fragmentBackPressed() {
        mActivity.finish();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_top_search, container, false);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        mActivity = getActivity();
        initView(view);
        intiClickListener();
    }

    private void initView(View view) {
        recyclerViewVideo = view.findViewById(R.id.recyclerViewVideo);
        recyclerViewSound = view.findViewById(R.id.recyclerViewSound);
        recyclerViewUser = view.findViewById(R.id.recyclerViewUser);

    }

    private void intiClickListener() {

    }


    @Override
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);
        if (visible) {
            loadTopSearchData();

            SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {

                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    loadTopSearchData();
                    return true;
                }
                return false;
            });

            SearchTabsActivity.imgSearch.setOnClickListener(v -> {

                loadTopSearchData();


            });
        }
    }

    private void loadTopSearchData() {

        musicDataList = new ArrayList<>();
        videoDataList = new ArrayList<>();
        userDataList = new ArrayList<>();
        showProgressDialog(true);
        TopListHandler.setTopResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    if (response.getData().getSongs() != null) {
                        musicDataList = response.getData().getSongs();
                    }
                    if (response.getData().getUsers() != null) {
                        userDataList = response.getData().getUsers();
                    }
                    if (response.getData().getVideos() != null) {
                        videoDataList = response.getData().getVideos();
                    }
                    populateTOpSearchData();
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
            jsonObject.put("keyword", SearchTabsActivity.edSearchView.getText().toString().trim());
            TopListHandler.topResponseData(mActivity, Request.Method.POST, AppURL.SEARCH_LIST, jsonObject);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateTOpSearchData() {
        populateSoundData();
        populateUserData();
        populateVideoData();
    }

    @Override
    protected void loadData() {
        loadTopSearchData();

    }


    @Override
    protected void populateData() {


    }

    private void populateUserData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerViewUser.setLayoutManager(gridLayoutManager);
        UserListAdapter adapter = new UserListAdapter(userDataList, mActivity);
        recyclerViewUser.setAdapter(adapter);

    }

    private void populateVideoData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 3);
        recyclerViewVideo.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(videoDataList, mActivity);
        recyclerViewVideo.setAdapter(adapter);
    }

    private void populateSoundData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerViewSound.setLayoutManager(gridLayoutManager);
        SoundCategoryAdapter adapter = new SoundCategoryAdapter(false,musicDataList, mActivity, (key, value) -> {
            Utils.showLoger("key " + key);
            Utils.showLoger("value " + value);
            sendData(key, value);

        });
        recyclerViewSound.setAdapter(adapter);

    }

    private void sendData(String key, String value) {
        mCallback.onCommonTwoValueListener(key, value);
        Utils.showLoger("key sendData :"+ key + "Value sendData "+ value);

    }


}