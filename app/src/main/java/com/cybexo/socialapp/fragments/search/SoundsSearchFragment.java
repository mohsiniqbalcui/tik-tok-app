package com.cybexo.socialapp.fragments.search;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.adapter.sound.SoundCategoryAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.MusicApiHandler;
import com.cybexo.socialapp.interfaces.PaginationListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

import static com.cybexo.socialapp.interfaces.PaginationListener.PAGE_START;


public class SoundsSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<MusicCategory> dataList;
    private int currentPage = PAGE_START;
    private int totalPages = 1;
    private boolean isLoading = false;

    public SoundsSearchFragment() {
        // Required empty public constructor
    }

    public static SoundsSearchFragment newInstance() {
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
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);
        if (visible) {
            loadMusicSearchData();
            initClickListener();
        }

    }

    private void initClickListener() {
        SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                Utils.showLoger("SearchTabsActivity intiClickListener ");
                loadMusicSearchData();

                return true;
            }
            return false;
        });

        SearchTabsActivity.imgSearch.setOnClickListener(v -> {
            Utils.showLoger("SearchTabsActivity loadMusicSearchData ");
            loadMusicSearchData();
        });
    }


    private void loadMusicSearchData() {

        dataList = new ArrayList<>();
        showProgressDialog(true);
        MusicApiHandler.setSoundMainCategoryData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    totalPages= response.getTotal_pages();
                    populateMusicSearchData();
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
            jsonObject.put("keyword", SearchTabsActivity.edSearchView.getText().toString());
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, 0);

            MusicApiHandler.soundMainCategoryData(mActivity, Request.Method.POST, AppURL.SEARCH_SONGS, jsonObject);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateMusicSearchData() {

        GridLayoutManager linearLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(linearLayoutManager);
        SoundCategoryAdapter adapter = new SoundCategoryAdapter(false, dataList, mActivity, (key, value) -> {
            Utils.showLoger("key " + key);
            Utils.showLoger("value " + value);

            Intent intent = new Intent();
            intent.putExtra(Constants.ARG_PARAM1, value);
            intent.putExtra(Constants.ARG_PARAM2, key);
            Constants.SONG_PATH = value;
            Constants.SONG_NAME = key;
            mActivity.setResult(1, intent);
            mActivity.finish();
        });

        recyclerView.addOnScrollListener(new PaginationListener(linearLayoutManager) {
            @Override
            protected void loadMoreItems() {
                //    isLoading = true;
                currentPage++;

            }

            @Override
            public boolean isLastPage() {

                if (currentPage == totalPages){
                    return true;
                }else {
                    return false;
                }

            }

            @Override
            public boolean isLoading() {
                return isLoading;
            }
        });
        recyclerView.setAdapter(adapter);

    }

    protected void loadData() {
    }

    @Override
    protected void populateData() {

    }


}