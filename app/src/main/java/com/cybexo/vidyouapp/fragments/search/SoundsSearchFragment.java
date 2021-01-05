package com.cybexo.vidyouapp.fragments.search;

import android.content.Context;
import android.media.MediaPlayer;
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
import com.cybexo.vidyouapp.adapter.sound.SoundCategoryAdapter;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.fragments.BaseFragment;
import com.cybexo.vidyouapp.handler.MusicApiHandler;
import com.cybexo.vidyouapp.interfaces.CommonTwoValueListener;
import com.cybexo.vidyouapp.interfaces.PaginationListener;
import com.cybexo.vidyouapp.model.MusicCategory;
import com.cybexo.vidyouapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

import static com.cybexo.vidyouapp.interfaces.PaginationListener.PAGE_START;


public class SoundsSearchFragment extends BaseFragment implements SwipeRefreshLayout.OnRefreshListener {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<MusicCategory> dataList;
    private SoundCategoryAdapter adapter;
    private CommonTwoValueListener mCallback;

    // pagination
    SwipeRefreshLayout swipeRefresh;
    private int currentPage = PAGE_START;
    private boolean isLastPage = false;
    private boolean isLoading = false;
    private int totalPages = 1;

    public static SoundsSearchFragment newInstance() {
        return new SoundsSearchFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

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
//        if (visible) {
//            loadMusicSearchData();
//        }

        if (visible) {
            loadMusicSearchData();

            SearchTabsActivity.edSearchView.setOnEditorActionListener((v, actionId, event) -> {

                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    currentPage = 0;

                    loadMusicSearchData();
                    return true;
                }
                return false;
            });

            SearchTabsActivity.imgSearch.setOnClickListener(v -> {
                currentPage = 0;
                loadMusicSearchData();
            });
        }

    }

    private void loadMusicSearchData() {

        dataList = new ArrayList<>();
        showProgressDialog(true);
        MusicApiHandler.setSoundMainCategoryData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList.addAll(response.getData());
                    totalPages = response.getTotal_pages();
                    if (currentPage == 0) {
                        populateMusicSearchData();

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
            jsonObject.put("keyword", SearchTabsActivity.edSearchView.getText().toString());
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, currentPage);

            MusicApiHandler.soundMainCategoryData(mActivity, Request.Method.POST, AppURL.SEARCH_SONGS, jsonObject);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }
    }

    private void populateMusicSearchData() {

        GridLayoutManager linearLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(linearLayoutManager);
        adapter = new SoundCategoryAdapter(false, dataList, mActivity, (key, value) -> {
            Utils.showLoger("key : " + key);
            Utils.showLoger("value : " + value);
            sendData(key, value);
        });

        /**
         * add scroll listener while user reach in bottom load more will call
         */
        recyclerView.addOnScrollListener(new PaginationListener(linearLayoutManager) {
            @Override
            protected void loadMoreItems() {
                isLoading = true;
                currentPage++;
                loadMusicSearchData();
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
    protected void fragmentBackPressed() {
        if (adapter != null) {
            adapter.stopMusic();
            Utils.showLoger("fragmentBackPressed .................");
        }
        mActivity.finish();


    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            mCallback = (CommonTwoValueListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString()
                    + " must implement FragmentToActivity");
        }
    }

    @Override
    public void onDetach() {
        mCallback = null;
        super.onDetach();
    }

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
        loadMusicSearchData();
    }

    private void sendData(String key, String value) {
        mCallback.onCommonTwoValueListener(key, value);
        Utils.showLoger("key sendData :" + key + "Value sendData " + value);

    }
}