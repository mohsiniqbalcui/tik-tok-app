package com.cybexo.socialapp.fragments.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.search.SoundListAdapter;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.model.common.TemModel;

import java.util.ArrayList;


public class SoundsSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<TemModel> dataList;

    public SoundsSearchFragment() {
        // Required empty public constructor
    }

    public static SoundsSearchFragment newInstance(String param1) {
        return new SoundsSearchFragment();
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
        View view = inflater.inflate(R.layout.common_recyclerview_layout, container, false);
        initUI(view);
        return view;
    }

    private void initUI(View view) {
        mActivity = getActivity();
        recyclerView = view.findViewById(R.id.recyclerView);
    }
    @Override
    protected void loadData() {
        dataList = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            TemModel temModel = new TemModel();
            dataList.add(temModel);
        }
        populateData();

    }
    @Override
    protected void populateData() {
//        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
//        recyclerView.setLayoutManager(gridLayoutManager);
//        SoundListAdapter adapter = new SoundListAdapter(dataList, mActivity);
//        recyclerView.setAdapter(adapter);
    }


}