package com.cybexo.socialapp.fragments.search;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.activity.search.SoundSearchActivity;
import com.cybexo.socialapp.adapter.search.SoundListAdapter;
import com.cybexo.socialapp.adapter.sound.SoundCategoryAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.MusicApiHandler;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.interfaces.FragmentCommunicatorListener;
import com.cybexo.socialapp.model.MusicCategory;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

import okhttp3.internal.Util;

import static androidx.fragment.app.FragmentStatePagerAdapter.BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT;


public class SoundsSearchFragment extends BaseFragment {
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ArrayList<MusicCategory> dataList;
    String searchKeyWord;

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
        assert getArguments() != null;
        initUI(view);
        return view;
    }

    private void initUI(View view) {
        mActivity = getActivity();
        recyclerView = view.findViewById(R.id.recyclerView);
    }

  /*  @Override
    protected void loadData() {
        dataList = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            MusicCategory musicCategory = new MusicCategory();
            dataList.add(musicCategory);
        }
        populateData();

    }*/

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

    protected void loadData() {
        dataList = new ArrayList<>();
        showProgressDialog(true);
        MusicApiHandler.setSoundMainCategoryData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                Utils.showLoger("SERVER_RESPONSE_CODE_SUCCESS");
                if (response.getData() != null) {
                    dataList = response.getData();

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
        }


    }

    @Override
    protected void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        SoundCategoryAdapter adapter = new SoundCategoryAdapter(false,dataList, mActivity, new CommonTwoValueListener() {
            @Override
            public void onCommonTwoValueListener(String key, String value) {
                Utils.showLoger("key " + key);
                Utils.showLoger("value " + value);

                Intent intent = new Intent();
                intent.putExtra(Constants.ARG_PARAM1, value);
                intent.putExtra(Constants.ARG_PARAM2, key);
                Constants.TEST = value;
                Constants.SONG_NAME = key;
                mActivity.setResult(1, intent);
                mActivity.finish();
            }
        });
        recyclerView.setAdapter(adapter);
    }



}