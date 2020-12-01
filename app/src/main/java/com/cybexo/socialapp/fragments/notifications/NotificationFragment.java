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

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.chat.DirectMessageActivity;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.adapter.NotificationListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.NotificationHandler;
import com.cybexo.socialapp.handler.VideoApiHandler;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.notification.Notification;
import com.cybexo.socialapp.utils.Utils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Objects;


public class NotificationFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " NotificationFragment ";
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ImageView imgDirect;
    String userToken;
    ArrayList<Notification> dataList;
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
        getFirebaseMessagingToken();


    }

    public void getFirebaseMessagingToken() {
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        Utils.showLoger("Fetching FCM registration token failed" + task.getException());
                        return;
                    }
                    if (null != task.getResult()) {
                        // Get new FCM registration token
                        String firebaseMessagingToken = Objects.requireNonNull(task.getResult());
                        Utils.showLoger("onComplete: FCM Token: " + firebaseMessagingToken);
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
        showProgressDialog(true);
        NotificationHandler.setNotificationResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList = response.getData();
                    populateData();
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
            NotificationHandler.notificationResponseData(mActivity, Request.Method.POST, AppURL.NOTIFICATION_LIST, jsonObject);
        } catch (Exception e) {
            Utils.showLoger("Exception      ............." + e.getMessage());
        }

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