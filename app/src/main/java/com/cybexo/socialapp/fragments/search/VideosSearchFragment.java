package com.cybexo.socialapp.fragments.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.profile.VideosAdapter;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.common.VideoModel;

import java.util.ArrayList;


public class VideosSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<VideoModel> dataList;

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
    protected void loadData() {
        dataList = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            VideoModel temModel = new VideoModel();
            dataList.add(temModel);
        }
        populateData();
    }
    @Override
    protected void fragmentBackPressed() {
        mActivity.finish();
    }
    @Override
    protected void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 3);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideosAdapter adapter = new VideosAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);

    }



}