package com.cybexo.socialapp.fragments.search;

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


public class HashtagsSearchFragment extends BaseFragment implements View.OnClickListener {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<Tags> dataList;
    private int currentPage = PAGE_START;
    private boolean isLastPage = false;
    HashTagListAdapter adapter;
    private int totalPages = 6;
    private boolean isLoading = false;


    public HashtagsSearchFragment() {

    }

    public static HashtagsSearchFragment newInstance() {
        return new HashtagsSearchFragment();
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

    private void intiClickListener() {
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

    @Override
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);
        if (visible) {
            loadHashTagData();
            intiClickListener();
        }
    }

    private void loadHashTagData() {

        dataList = new ArrayList<>();
        showProgressDialog(true);
        TagsListHandler.setTagsResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    totalPages = response.getTotal_pages();
                    Utils.showLoger("Current Pages" + currentPage);
                    if (currentPage == 0) {
                        populateHashTagData();

                    } else {
                        adapter.notifyDataSetChanged();

                        /*if (currentPage != PAGE_START) adapter.removeLoading();
                        adapter.addItems(dataList);

                        // check weather is last page or not
                        if (currentPage < totalPages) {
                            adapter.addLoading();
                        } else {
                            isLastPage = true;
                        }
                        isLoading = false;*/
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
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("keyword", SearchTabsActivity.edSearchView.getText().toString());
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, currentPage);
            TagsListHandler.tagsResponseData(mActivity, Request.Method.POST, AppURL.SEARCH_TAG_LIST, jsonObject);
        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateHashTagData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(gridLayoutManager);

        /**
         * add scroll listener while user reach in bottom load more will call
         */
        recyclerView.addOnScrollListener(new PaginationListener(gridLayoutManager) {
            @Override
            protected void loadMoreItems() {
                isLoading = true;
                currentPage++;
                loadHashTagData();
            }

            @Override
            public boolean isLastPage() {

                if (currentPage == totalPages) {
                    return true;
                } else {
                    return false;
                }

            }

            @Override
            public boolean isLoading() {
                return isLoading;
            }
        });
        adapter = new HashTagListAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void loadData() {
    }

    @Override
    protected void populateData() {
    }


    @Override
    public void onClick(View v) {

    }
}