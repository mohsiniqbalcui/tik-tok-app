package com.cybexo.vidyouapp.fragments.search;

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
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.search.SearchTabsActivity;
import com.cybexo.vidyouapp.adapter.search.UserListAdapter;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.fragments.BaseFragment;
import com.cybexo.vidyouapp.handler.UserListHandler;
import com.cybexo.vidyouapp.interfaces.PaginationListener;
import com.cybexo.vidyouapp.model.user.User;
import com.cybexo.vidyouapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

import static com.cybexo.vidyouapp.interfaces.PaginationListener.PAGE_START;


public class UserSearchFragment extends BaseFragment implements SwipeRefreshLayout.OnRefreshListener {

    private UserListAdapter adapter;
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<User> dataList;
    String searchKeyWord;

    // pagination
    SwipeRefreshLayout swipeRefresh;
    private int currentPage = PAGE_START;
    private boolean isLastPage = false;
    private boolean isLoading = false;
    private int totalPages = 1;


    public UserSearchFragment() {
    }


    public static UserSearchFragment newInstance() {
        return new UserSearchFragment();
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
        initPagination();

    }

    private void initPagination() {
//        recyclerView.setHasFixedSize(true);
//        SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {
//            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
//                loadUserSearchData();
//                return true;
//            }
//            return false;
//        });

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
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);
//        if (visible) {
//            searchKeyWord = SearchTabsActivity.edSearchView.getText().toString();
//            loadUserSearchData();
//        }

        if (visible) {
            loadUserSearchData();

            SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {

                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    currentPage = 0;
                    loadUserSearchData();
                    return true;
                }
                return false;
            });

            SearchTabsActivity.imgSearch.setOnClickListener(v -> {
                currentPage = 0;
                loadUserSearchData();


            });
        }
    }

    private void loadUserSearchData() {
        dataList = new ArrayList<>();
        showProgressDialog(true);
        UserListHandler.setUserResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList.addAll(response.getData());
                    totalPages = response.getTotal_pages();
                    if (currentPage == 0) {
                        populateUserSearchData();

                    } else {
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
            jsonObject.put("keyword", searchKeyWord = SearchTabsActivity.edSearchView.getText().toString());
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, currentPage);
            UserListHandler.userResponseData(mActivity, Request.Method.POST, AppURL.SEARCH_USERS_LIST, jsonObject);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateUserSearchData() {
        GridLayoutManager linearLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(linearLayoutManager);
        adapter = new UserListAdapter(dataList, mActivity);

        /**
         * add scroll listener while user reach in bottom load more will call
         */
        recyclerView.addOnScrollListener(new PaginationListener(linearLayoutManager) {
            @Override
            protected void loadMoreItems() {
                isLoading = true;
                currentPage++;
                loadUserSearchData();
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
        loadUserSearchData();
    }


}