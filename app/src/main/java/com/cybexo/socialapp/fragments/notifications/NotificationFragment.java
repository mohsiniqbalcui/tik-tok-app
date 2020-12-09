package com.cybexo.socialapp.fragments.notifications;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.chat.ChatListActivity;
import com.cybexo.socialapp.activity.SplashActivity;
import com.cybexo.socialapp.activity.chat.DirectMessageActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.adapter.NotificationListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.handler.NotificationHandler;
import com.cybexo.socialapp.model.notification.NotificationModel;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;


public class NotificationFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " NotificationFragment ";
    ArrayList<NotificationModel> dataList;
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    ImageView imgDirect;
    TextView txtMessageCount;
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
        unReadMessageCount();
    }


    private void intiView(View view) {
        userID = Integer.parseInt(Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID));
        txtMessageCount = view.findViewById(R.id.txtMessageCount);
        recyclerView = view.findViewById(R.id.recyclerView);
        imgDirect = view.findViewById(R.id.imgDirect);
        txtMessageCount.setVisibility(View.GONE);

    }

    private void initClickListener() {
        imgDirect.setOnClickListener(this);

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
                    notificationReadAll();
                }
            } else {
                if (response.getMessage() != null) {
                    Utils.showToast(mActivity, "Error " + response.getMessage());
                } else {
                    Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                }
            }
        });

        NotificationHandler.notificationResponseData(mActivity, Request.Method.POST, AppURL.NOTIFICATION_LIST, new JSONObject());

    }

    protected void notificationReadAll() {

        CommonApiHandler.setCommonResponse(response -> {
        });

        CommonApiHandler.commonResponse(mActivity, new
                JSONObject(), AppURL.NOTIFICATION_READ_ALL, Request.Method.POST);

    //    HomeActivity.textNotificationCount.setText("");
        HomeActivity.textNotificationCount.setVisibility(View.GONE);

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
                mActivity.startActivity(new Intent(mActivity, ChatListActivity.class));
                break;
        }
    }

    private void unReadMessageCount() {
        CommonApiHandler.setCommonResponse(response -> {
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getChatsUnreadCount() == 0) {
                    txtMessageCount.setVisibility(View.VISIBLE);
                    txtMessageCount.setText(response.getChatsUnreadCount() + "");

                } else {
                    txtMessageCount.setVisibility(View.GONE);

                }
            }
        });
        CommonApiHandler.commonResponse(mActivity, new JSONObject(), AppURL.UNREAD_MESSAGE_COUNT, Request.Method.POST);
    }
}