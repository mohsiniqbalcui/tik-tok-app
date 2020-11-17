package com.cybexo.socialapp.fragments.chat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.adapter.search.UserListAdapter;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.model.common.TemModel;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;

import java.util.ArrayList;


public class DirectMessageFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " DirectMessageFragment ";
    FragmentActivity mActivity;
    ImageView imgBack, imgNewChat, imgSearch;
    TextView txtPageTitle;
    EditText edSearchView;
    RecyclerView recyclerView;
    ArrayList<User> dataList;


    public DirectMessageFragment() {
        // Required empty public constructor
    }


    public static DirectMessageFragment newInstance() {
        return new DirectMessageFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_direct_message, container, false);
        initUI(view);
        return view;
    }

    private void initUI(View view) {
        Utils.showLoger(TAG);
        mActivity = getActivity();
        intiVIew(view);
        initClickListener();

    }

    private void initClickListener() {
        imgBack.setOnClickListener(this);
        imgNewChat.setOnClickListener(this);
        imgSearch.setOnClickListener(this);
    }

    private void intiVIew(View view) {
        imgBack = view.findViewById(R.id.imgBack);
        imgNewChat = view.findViewById(R.id.imgNewChat);
        imgSearch = view.findViewById(R.id.imgSearch);
        recyclerView = view.findViewById(R.id.recyclerView);
        edSearchView = view.findViewById(R.id.edSearchView);
        txtPageTitle = view.findViewById(R.id.txtPageTitle);

    }


    @Override
    protected void loadData() {
        dataList = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            User temModel = new User();
            dataList.add(temModel);
        }
        populateData();
    }

    @Override
    protected void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        UserListAdapter adapter = new UserListAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);

    }

    @Override
    protected void fragmentBackPressed() {
        mActivity.finish();
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                break;
            case R.id.imgNewChat:
                break;
            case R.id.imgSearch:
                break;
        }
    }
}