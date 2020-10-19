package com.cybexo.socialapp.fragments.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.fragments.BaseFragment;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;


public class DOBFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " DOBFragment ";
    FragmentActivity mActivity;
    ImageView imgBack;
    Button btnNext;
    DatePicker datePicker;
TextView screenTitle;
    User user;
    boolean isEmail;

    public DOBFragment() {
    }

    @Override
    protected void populateData() {

    }

    @Override
    protected void loadData() {

    }

    public static DOBFragment newInstance(User user, boolean isEmail) {
        DOBFragment fragment = new DOBFragment();
        Bundle args = new Bundle();
        args.putSerializable(Constants.ARG_PARAM1, user);
        args.putBoolean(Constants.ARG_PARAM2, isEmail);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            user = (User) getArguments().getSerializable(Constants.ARG_PARAM1);
            isEmail = getArguments().getBoolean(Constants.ARG_PARAM2);
        }

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_d_o_b, container, false);
        initUI(view);
        return view;
    }

    private void initUI(View view) {
        mActivity = getActivity();
        Utils.showLoger(TAG + "isEmail : " + isEmail);
        intiView(view);
        initClickListener();

    }

    private void initClickListener() {
        btnNext.setOnClickListener(this);
        imgBack.setOnClickListener(this);
    }

    private void intiView(View view) {

        imgBack = view.findViewById(R.id.imgBack);
        screenTitle = view.findViewById(R.id.screenTitle);
        btnNext = view.findViewById(R.id.btnNext);
        datePicker = view.findViewById(R.id.datePicker);
        datePicker.setMaxDate((System.currentTimeMillis()));// one day
        datePicker.setDescendantFocusability(DatePicker.FOCUS_BLOCK_DESCENDANTS);
        screenTitle.setText("Enter your DOB");


    }
    @Override
    protected void fragmentBackPressed() {
        mActivity.onBackPressed();
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                mActivity.onBackPressed();
                break;
            case R.id.btnNext:
                user.setDate_of_birth(datePicker.getYear() + "-" + (datePicker.getMonth()+1) + "-" + datePicker.getDayOfMonth());
                Utils.switchToFragmentUsingAnimation(mActivity, PasswordFragment.newInstance(user, isEmail), true, "", true);

                break;
        }

    }


}