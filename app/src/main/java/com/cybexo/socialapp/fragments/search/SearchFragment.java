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

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.activity.search.SoundSearchActivity;
import com.cybexo.socialapp.adapter.search.HashTagsVideosResponseAdapter;
import com.cybexo.socialapp.adapter.search.SearchLiveStreamerAdapter;
import com.cybexo.socialapp.adapter.sound.SoundCategoryAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.handler.TopListHandler;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.TagsListResponse;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.model.tags.Tags;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;


public class SearchFragment extends BaseFragment {

    private String TAG = " SearchFragment ";
    private FragmentActivity mActivity;
    ArrayList<TemModel> liveStreamerDataList;
    ArrayList<Tags> tagListData;
    RecyclerView liveStreamRecyclerView, tagsRecyclerView;
    EditText edSearchView;
    ImageView imgSearch;
    String searchData;
    HashTagsVideosResponseAdapter adapter;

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


        imgSearch.setOnClickListener(v -> {
            searchData = edSearchView.getText().toString().trim();
            Intent intent = new Intent(getActivity(), SearchTabsActivity.class);
            intent.putExtra("searchData", searchData);
            mActivity.startActivity(intent);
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
                intent.putExtra("searchData", searchData);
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
        showProgressDialog(true);
        TagsListHandler.setTagsResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    tagListData = response.getData();
                    Utils.showLoger("tagListData " + tagListData);

                    populateDataVideos();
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
            TagsListHandler.tagsResponseData(mActivity, Request.Method.POST, AppURL.SEARCH_TOP_TEN, new JSONObject());

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }

    }

    @Override
    protected void populateData() {
        //   populateLiveStremerData();
      //  populateTagsListData();
    }


    private void populateDataVideos(){
        populateTagsListData();
    }

    private void populateTagsListData() {

        HashTagsVideosResponseAdapter adapter = new HashTagsVideosResponseAdapter(tagListData, mActivity);
        LinearLayoutManager horizontalLayoutManagaer
                = new LinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false);
        tagsRecyclerView.setLayoutManager(horizontalLayoutManagaer);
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