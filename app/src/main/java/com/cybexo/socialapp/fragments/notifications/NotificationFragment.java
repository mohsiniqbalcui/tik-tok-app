package com.cybexo.socialapp.fragments.notifications;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.chat.DirectMessageActivity;
import com.cybexo.socialapp.adapter.NotificationListAdapter;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.utils.Utils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;

import java.util.ArrayList;


public class NotificationFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " NotificationFragment ";
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ImageView imgDirect;
    String userToken;
    ArrayList<TemModel> dataList;
    private int userID;

    public NotificationFragment() {
    }


    public static NotificationFragment newInstance() {

        return new NotificationFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notification, container, false);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        Utils.showLoger(TAG);
        mActivity = getActivity();
        intiView(view);
        initClickListener();
        userID = Integer.parseInt(Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID));


        FirebaseInstanceId.getInstance().getInstanceId()
                .addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
                    @Override
                    public void onComplete(@NonNull Task<InstanceIdResult> task) {

                        if (task.isSuccessful()){
                            String token=task.getResult().getToken();
                            Utils.showLoger("onComplete: Token: "+token);
                        }else{
                            Utils.showLoger("Token generation failed");
                        }
                        }


                });


    }


    private void intiView(View view) {
        recyclerView = view.findViewById(R.id.recyclerView);
        imgDirect = view.findViewById(R.id.imgDirect);
    }

    @Override
    protected void loadData() {
        dataList = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            TemModel temModel = new TemModel();
            dataList.add(temModel);
        }
        populateData();
    }

    private void initClickListener() {
        imgDirect.setOnClickListener(this);

    }

    @Override
    protected void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        NotificationListAdapter adapter = new NotificationListAdapter(dataList, mActivity, userID);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void fragmentBackPressed() {

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgDirect:
                mActivity.startActivity(new Intent(mActivity, DirectMessageActivity.class));
                break;
        }
    }
}