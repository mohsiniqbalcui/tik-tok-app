package com.cybexo.socialapp.fragments.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.MusicApiHandler;
import com.cybexo.socialapp.model.UserListData;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;


public class UserSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<TemModel> dataList;
    String searchKeyWord;


    public UserSearchFragment() {
    }

    public static UserSearchFragment newInstance(String param1) {
        UserSearchFragment fragment = new UserSearchFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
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
            Utils.showLoger("Fragment is active "+ SearchTabsActivity.edSearchView.getText().toString());
            searchKeyWord= SearchTabsActivity.edSearchView.getText().toString();
        }else{
            Utils.showLoger("Fragment is Inactive");

        }
    }

    @Override
    protected void loadData() {
        dataList = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            TemModel temModel = new TemModel();
            dataList.add(temModel);
        }
        populateData();

        /*dataList = new ArrayList<>();
        showProgressDialog(true);
        MusicApiHandler.setSoundMainCategoryData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                  //  dataList = response.getData();

                    populateData();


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
        String apiUrl = "";
        try {
            JSONObject jsonObject = new JSONObject();

            apiUrl = AppURL.SEARCH_SONGS;
            jsonObject.put("keyword", searchKeyWord);
            jsonObject.put("page_no", 0);


            MusicApiHandler.soundMainCategoryData(mActivity, Request.Method.POST, apiUrl, jsonObject);
            Utils.showLoger("soundMainCategoryData MusicApiHandler " + apiUrl);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }*/

    }

    @Override
    protected void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        UserListAdapter adapter = new UserListAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);
    }

}