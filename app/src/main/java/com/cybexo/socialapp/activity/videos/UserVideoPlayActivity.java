package com.cybexo.socialapp.activity.videos;

import android.os.Bundle;

import androidx.fragment.app.FragmentActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.common.BaseActivity;
import com.cybexo.socialapp.adapter.home.HomeVideoListAdapter;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;
import com.yarolegovich.discretescrollview.DiscreteScrollView;

import java.util.ArrayList;

public class UserVideoPlayActivity extends BaseActivity {
    private String TAG = " UserVideoPlayActivity ";
    private FragmentActivity mActivity;
    ArrayList<VideoModel> dataList;
    DiscreteScrollView discreteScrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        dataList=(ArrayList<VideoModel>) getIntent().getSerializableExtra(Constants.ARG_PARAM1);
        setContentView(R.layout.activity_user_video_play);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG);
        intiView();
    }

    private void intiView() {
        discreteScrollView = findViewById(R.id.discreteScrollView);
        discreteScrollView.getCurrentItem();
        setData();

    }

    private void setData() {
        Utils.showLoger("dataList size "+dataList);
        HomeVideoListAdapter adapter = new HomeVideoListAdapter(dataList, mActivity,false);
        discreteScrollView.setAdapter(adapter);

    }
}