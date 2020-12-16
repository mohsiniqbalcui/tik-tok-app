package com.cybexo.socialapp.fragments.search;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.MusicApiHandler;
import com.cybexo.socialapp.handler.TagsListHandler;
import com.cybexo.socialapp.handler.UserListHandler;
import com.cybexo.socialapp.interfaces.PaginationListener;
import com.cybexo.socialapp.model.UserListData;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.daimajia.androidanimations.library.sliders.SlideInUpAnimator;

import org.json.JSONObject;

import java.util.ArrayList;

import static com.cybexo.socialapp.interfaces.PaginationListener.PAGE_START;


public class UserSearchFragment extends BaseFragment implements SwipeRefreshLayout.OnRefreshListener {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<User> dataList;
    String searchKeyWord;
    private UserListAdapter adapter;
    SwipeRefreshLayout swipeRefresh;
    private int currentPage = PAGE_START;
    private boolean isLastPage = false;
    private int totalPages = 9;
    private boolean isLoading = false;
    int itemCount = 0;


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
        dataList = new ArrayList<>();
        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                loadUserSearchData();
                Utils.showLoger("Press search option ");
                return true;
            }
            return false;
        });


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
        if (visible) {
            searchKeyWord = SearchTabsActivity.edSearchView.getText().toString();
            loadUserSearchData();
        }
    }

    private void loadUserSearchData() {

        showProgressDialog(true);
        UserListHandler.setUserResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                    dataList.addAll(response.getData());
                    totalPages= response.getTotal_pages();
                    Utils.showLoger("Current Pages"+ currentPage);
                    if (currentPage==0){
                        populateUserSearchData();

                    }else {
                        adapter.notifyDataSetChanged();
                    }

                    /**
                     //         * manage progress view
                     //         */
                   /* if (currentPage != PAGE_START) adapter.removeLoading();
                    adapter.addItems(dataList);
                    swipeRefresh.setRefreshing(false);

                    // check weather is last page or not
                    if (currentPage < totalPage) {
                        adapter.addLoading();
                    } else {
                        isLastPage = true;
                    }
                    isLoading = false;*/
                }


            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(mActivity, "Error " + response.getMessage());

                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });

        try {
            JSONObject jsonObject = new JSONObject();

            jsonObject.put("keyword", searchKeyWord);
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, currentPage);
            UserListHandler.userResponseData(mActivity, Request.Method.POST, AppURL.SEARCH_USERS_LIST, jsonObject);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateUserSearchData() {
        GridLayoutManager linearLayoutManager = new GridLayoutManager(mActivity,1);
        recyclerView.setLayoutManager(linearLayoutManager);



        /**
         * add scroll listener while user reach in bottom load more will call
         */
        recyclerView.addOnScrollListener(new PaginationListener(linearLayoutManager) {
            @Override
            protected void loadMoreItems() {
                //    isLoading = true;
                currentPage++;
                loadUserSearchData();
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
        adapter = new UserListAdapter(dataList, mActivity);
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
        itemCount = 0;
        currentPage = PAGE_START;
        isLastPage = false;
        adapter.clear();
        loadUserSearchData();
    }


}