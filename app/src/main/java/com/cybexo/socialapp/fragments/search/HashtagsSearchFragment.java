package com.cybexo.socialapp.fragments.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.adapter.search.HashTagListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.interfaces.PaginationListener;
import com.cybexo.socialapp.model.tags.Tags;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

import static com.cybexo.socialapp.interfaces.PaginationListener.PAGE_START;


public class HashtagsSearchFragment extends BaseFragment implements SwipeRefreshLayout.OnRefreshListener {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<Tags> dataList;
    HashTagListAdapter adapter;
    String searchKeyWord;

    // pagination
    SwipeRefreshLayout swipeRefresh;
    private int currentPage = PAGE_START;
    private boolean isLastPage = false;
    private boolean isLoading = false;
    private int totalPages = 1;

    public static HashtagsSearchFragment newInstance() {
        return new HashtagsSearchFragment();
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
        intiUi(view);
        return view;
    }

    private void intiUi(View view) {
        mActivity = getActivity();
        recyclerView = view.findViewById(R.id.recyclerView);
        initPagination();
    }

    private void initPagination() {
//        recyclerView.setHasFixedSize(true);
//        SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {
//            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
//                loadHashTagData();
//                return true;
//            }
//            return false;
//        });

    }


    @Override
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);
//        if (visible) {
//            loadHashTagData();
//        }

        if (visible) {
            loadHashTagData();

            SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {

                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    loadHashTagData();
                    return true;
                }
                return false;
            });

            SearchTabsActivity.imgSearch.setOnClickListener(v -> {

                loadHashTagData();


            });
        }

    }

    private void loadHashTagData() {
        dataList = new ArrayList<>();
        showProgressDialog(true);
        TagsListHandler.setTagsResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList.addAll(response.getData());
                    totalPages= response.getTotal_pages();
                    if (currentPage==0){
                        populateHashTagData();

                    }else {
                        adapter.notifyDataSetChanged();
                    }
                    isLoading = false;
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
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, currentPage);
            TagsListHandler.tagsResponseData(mActivity, Request.Method.POST, AppURL.SEARCH_TAG_LIST, jsonObject);
        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateHashTagData() {
        GridLayoutManager linearLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(linearLayoutManager);
        adapter = new HashTagListAdapter(dataList, mActivity);

        /**
         * add scroll listener while user reach in bottom load more will call
         */
        recyclerView.addOnScrollListener(new PaginationListener(linearLayoutManager) {
            @Override
            protected void loadMoreItems() {
                isLoading = true;
                currentPage++;
                loadHashTagData();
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
        swipeRefresh.setRefreshing(false);
    }

    @Override
    protected void loadData() {
    }

    @Override
    protected void populateData() {
    }

    @Override
    public void onRefresh() {
        currentPage = PAGE_START;
        isLastPage = false;
        adapter.clear();
        loadHashTagData();
    }
}