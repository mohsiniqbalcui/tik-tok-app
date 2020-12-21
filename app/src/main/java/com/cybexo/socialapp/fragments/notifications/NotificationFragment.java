package com.cybexo.socialapp.fragments.notifications;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.chat.ChatListActivity;
import com.cybexo.socialapp.activity.SplashActivity;
import com.cybexo.socialapp.activity.chat.DirectMessageActivity;
import com.cybexo.socialapp.activity.home.HomeActivity;
import com.cybexo.socialapp.activity.search.SearchTabsActivity;
import com.cybexo.socialapp.adapter.NotificationListAdapter;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.handler.NotificationHandler;
import com.cybexo.socialapp.handler.UserListHandler;
import com.cybexo.socialapp.interfaces.PaginationListener;
import com.cybexo.socialapp.model.notification.NotificationModel;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import org.json.JSONObject;

import java.util.ArrayList;

import static com.cybexo.socialapp.interfaces.PaginationListener.PAGE_START;


public class NotificationFragment extends BaseFragment implements View.OnClickListener, SwipeRefreshLayout.OnRefreshListener {
    private String TAG = " NotificationFragment ";
    private NotificationListAdapter adapter;
    ArrayList<NotificationModel> dataList;
    FragmentActivity mActivity;
    RecyclerView recyclerView;
    TextView txtMessageCount;
    ImageView imgDirect;
    private int userID;

    // pagination
    SwipeRefreshLayout swipeRefresh;
    private int currentPage = PAGE_START;
    private boolean isLastPage = false;
    private boolean isLoading = false;
    private int totalPages = 1;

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
        notificationReadAll();
        unReadMessageCount();
    }


    private void intiView(View view) {
        dataList = new ArrayList<>();
        userID = Integer.parseInt(Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID));
        txtMessageCount = view.findViewById(R.id.txtMessageCount);
        recyclerView = view.findViewById(R.id.recyclerView);
        imgDirect = view.findViewById(R.id.imgDirect);
        txtMessageCount.setVisibility(View.GONE);

    }



    private void initClickListener() {
        recyclerView.setHasFixedSize(true);
        imgDirect.setOnClickListener(this);

    }

    @Override
    public void setMenuVisibility(final boolean visible) {
        super.setMenuVisibility(visible);
        if (visible) {
            loadData();
        }
    }

    @Override
    protected void loadData() {
        showProgressDialog(true);
        NotificationHandler.setNotificationResponseData(response -> {
            showProgressDialog(false);
            if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                if (response.getData() != null) {
                    dataList.addAll(response.getData());
                    totalPages = response.getTotal_pages();
                    notificationReadAll();

                    if (currentPage == 0) {
                        populateData();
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
            jsonObject.put(Constants.API_PAGE_NUMBER_KEY, currentPage);
            NotificationHandler.notificationResponseData(mActivity, Request.Method.POST, AppURL.NOTIFICATION_LIST, jsonObject);

        } catch (Exception e) {
            Utils.showLoger(e.getMessage());
        }


    }

    protected void notificationReadAll() {

        CommonApiHandler.setCommonResponse(response -> {
        });

        CommonApiHandler.commonResponse(mActivity, new
                JSONObject(), AppURL.NOTIFICATION_READ_ALL, Request.Method.POST);
        HomeActivity.textNotificationCount.setVisibility(View.GONE);

    }

    @Override
    protected void populateData() {
        GridLayoutManager linearLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(linearLayoutManager);

        /**
         * add scroll listener while user reach in bottom load more will call
         */
        recyclerView.addOnScrollListener(new PaginationListener(linearLayoutManager) {
            @Override
            protected void loadMoreItems() {
                isLoading = true;
                currentPage++;
                loadData();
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
        adapter = new NotificationListAdapter(dataList, mActivity, userID);
        recyclerView.setAdapter(adapter);
        swipeRefresh.setRefreshing(false);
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

    @Override
    public void onRefresh() {
        currentPage = PAGE_START;
        isLastPage = false;
        adapter.clear();
        loadData();
    }
}