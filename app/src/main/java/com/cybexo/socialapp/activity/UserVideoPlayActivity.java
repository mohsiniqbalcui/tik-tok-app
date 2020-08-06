package com.cybexo.socialapp.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;

import android.os.Bundle;

import com.cybexo.socialapp.R;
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
        setContentView(R.layout.activity_user_video_play);
        intiUi();
    }

    private void intiUi() {
        Utils.showLoger(TAG);
        intiView();
    }

    private void intiView() {
        discreteScrollView =findViewById(R.id.discreteScrollView);
        discreteScrollView.getCurrentItem(); //returns adapter position of the currently selected item or -1 if adapter is empty.

    }
}