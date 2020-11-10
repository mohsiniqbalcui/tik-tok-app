package com.cybexo.socialapp.fragments.search;

import android.nfc.Tag;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.profile.VideosAdapter;
import com.cybexo.socialapp.adapter.search.HashTagListAdapter;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.tags.Tags;

import java.util.ArrayList;


public class TopSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerViewTags, recyclerViewVideo;
    ArrayList<Tags> hashTagDataList;
    ArrayList<VideoModel> videoDataList;


    public TopSearchFragment() {
    }


    public static TopSearchFragment newInstance(String param1) {
        TopSearchFragment fragment = new TopSearchFragment();

        return fragment;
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
        recyclerViewVideo = view.findViewById(R.id.recyclerViewVideo);
        recyclerViewTags = view.findViewById(R.id.recyclerViewTags);

    }

    @Override
    protected void loadData() {
        hashTagDataList = new ArrayList<>();
        videoDataList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            VideoModel temModel = new VideoModel();
            videoDataList.add(temModel);
        }
        for (int i = 0; i < 5; i++) {
            Tags tags = new Tags();
            hashTagDataList.add(tags);
        }
        populateData();

    }

    @Override
    protected void populateData() {
        populateTagsData();
        populateVideoData();

    }

    private void populateVideoData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 3);
        recyclerViewVideo.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(videoDataList, mActivity);
        recyclerViewVideo.setAdapter(adapter);
    }

    private void populateTagsData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerViewTags.setLayoutManager(gridLayoutManager);
        HashTagListAdapter adapter = new HashTagListAdapter(hashTagDataList, mActivity);
        recyclerViewTags.setAdapter(adapter);

    }


}