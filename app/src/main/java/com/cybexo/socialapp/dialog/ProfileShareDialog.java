package com.cybexo.socialapp.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.auth.SignUpActivity;
import com.cybexo.socialapp.adapter.profile.ShareProfileToUserAdapter;
import com.cybexo.socialapp.model.common.TemModel;

import java.util.ArrayList;

/* this class to link with dialog class ui lining and toch evernt listner */
public class ProfileShareDialog extends Dialog implements View.OnClickListener {

    public Context mActivity;
    ArrayList<TemModel> userProfileDataList;
    //  private FragmentActivity mActivity;
    RecyclerView shareuserprofile;
    LinearLayout layoutReport, layoutNotInterested, layoutSave, layoutDuet;
    Button cancel;
    private String TAG = "ProfileShareDialogue ";

    public ProfileShareDialog(Context activity) {
        super(activity);
        this.mActivity = activity;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_share_profile);
        initUI();
    }

    private void initUI() {
        layoutReport = findViewById(R.id.btnReport);
        layoutDuet = findViewById(R.id.btnDuet);
        layoutSave = findViewById(R.id.btnSave);
        layoutNotInterested = findViewById(R.id.btnNotInterested);
        shareuserprofile = findViewById(R.id.shareUserProfileRecyclerView);
        cancel = findViewById(R.id.btnCancel);
        initClicklisteners();
        loadData();
    }

    private void initClicklisteners() {
        layoutNotInterested.setOnClickListener(this);
        layoutSave.setOnClickListener(this);
        layoutDuet.setOnClickListener(this);
        layoutReport.setOnClickListener(this);
        shareuserprofile.setOnClickListener(this);
        cancel.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnSave:
                break;
                case R.id.btnCancel:
                    dismiss();
                break;
            case R.id.btnDuet:
                break;
            case R.id.btnReport:
                break;
            case R.id.btnNotInterested:
                mActivity.startActivity(new Intent(mActivity, SignUpActivity.class));
                break;
        }
    }


    protected void loadData() {
        userProfileDataList = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            TemModel temModel = new TemModel();
            userProfileDataList.add(temModel);
        }
        populateProfileData();

    }

    private void populateProfileData() {

        ShareProfileToUserAdapter adapter = new ShareProfileToUserAdapter(userProfileDataList, mActivity);
        LinearLayoutManager horizontalLayoutManagaer
                = new LinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false);
        shareuserprofile.setLayoutManager(horizontalLayoutManagaer);
        shareuserprofile.setAdapter(adapter);
    }


}