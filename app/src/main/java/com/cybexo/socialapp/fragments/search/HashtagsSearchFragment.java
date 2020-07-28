package com.cybexo.socialapp.fragments.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.search.HashTagListAdapter;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.model.common.TemModel;

import java.util.ArrayList;


public class HashtagsSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<TemModel> dataList;


    public HashtagsSearchFragment() {

    }

    public static HashtagsSearchFragment newInstance(String param1) {
        HashtagsSearchFragment fragment = new HashtagsSearchFragment();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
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

    @Override
    protected void loadData() {
        dataList = new ArrayList<>();
        for (int i = 0; i < 55; i++) {
            TemModel temModel = new TemModel();
            dataList.add(temModel);
        }
        populateData();
    }

    @Override
    protected void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        HashTagListAdapter adapter = new HashTagListAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);
    }


}