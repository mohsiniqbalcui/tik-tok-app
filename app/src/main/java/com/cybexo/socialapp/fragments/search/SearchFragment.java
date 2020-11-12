package com.cybexo.socialapp.fragments.search;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.adapter.search.HashTagsVideosResponseAdapter;
import com.cybexo.socialapp.adapter.search.SearchLiveStreamerAdapter;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;


public class SearchFragment extends BaseFragment {

    private String TAG = " SearchFragment ";
    private FragmentActivity mActivity;
    ArrayList<TemModel> liveStreamerDataList, tagListData;
    RecyclerView liveStreamRecyclerView, tagsRecyclerView;
    EditText edSearchView;
    ImageView imgSearch;
    String searchData;

    public SearchFragment() {

    }


    public static SearchFragment newInstance() {
        SearchFragment fragment = new SearchFragment();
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
        View view = inflater.inflate(R.layout.fragment_search, container, false);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        mActivity = getActivity();
        Utils.showLoger(TAG);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiView(view);
        clickListener();
        loadData();


    }

    private void clickListener() {


        imgSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               // mActivity.startActivity(new Intent(mActivity, SearchTabsActivity.class));
                searchData = edSearchView.getText().toString().trim();
                Intent intent = new Intent(getActivity(), SearchTabsActivity.class);
                intent.putExtra("searchData",searchData);
                mActivity.startActivity(intent);
            }
        });

    }

    private void intiView(View view) {
        imgSearch = view.findViewById(R.id.imgSearch);
        liveStreamRecyclerView = view.findViewById(R.id.liveStreamRecyclerView);
        tagsRecyclerView = view.findViewById(R.id.tagsRecyclerView);
        edSearchView = view.findViewById(R.id.edSearchView);
        searchData = edSearchView.getText().toString().trim();

        edSearchView.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                searchData = edSearchView.getText().toString().trim();
                Intent intent = new Intent(getActivity(), SearchTabsActivity.class);
                intent.putExtra("searchData",searchData);
                mActivity.startActivity(intent);
                Utils.showLoger("Press search option ");
                return true;
            }
            return false;
        });

    }

    @Override
    protected void loadData() {
        liveStreamerDataList = new ArrayList<>();
        tagListData = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            TemModel temModel = new TemModel();
            liveStreamerDataList.add(temModel);
            tagListData.add(temModel);
        }
        populateData();

    }

    @Override
    protected void populateData() {
        populateLiveStremerData();
        populateTagsListData();
    }

    private void populateTagsListData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        tagsRecyclerView.setLayoutManager(gridLayoutManager);
        HashTagsVideosResponseAdapter adapter = new HashTagsVideosResponseAdapter(liveStreamerDataList, mActivity);
        tagsRecyclerView.setAdapter(adapter);

    }

    private void populateLiveStremerData() {
        SearchLiveStreamerAdapter adapter = new SearchLiveStreamerAdapter(liveStreamerDataList, mActivity);
        LinearLayoutManager horizontalLayoutManagaer
                = new LinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false);
        liveStreamRecyclerView.setLayoutManager(horizontalLayoutManagaer);
        liveStreamRecyclerView.setAdapter(adapter);
    }


    @Override
    protected void fragmentBackPressed() {
mActivity.onBackPressed();
    }


}