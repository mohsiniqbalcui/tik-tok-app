package com.cybexo.socialapp.fragments.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;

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
    ImageView imgBack, imgDone;
    DatePicker datePicker;
    EditText txDate;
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
    protected void fragmentBackPressed() {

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
        imgDone.setOnClickListener(this);
        imgBack.setOnClickListener(this);
    }

    private void intiView(View view) {

        imgBack = view.findViewById(R.id.imgBack);
        txDate = view.findViewById(R.id.txDate);
        imgDone = view.findViewById(R.id.imgDone);
        datePicker = view.findViewById(R.id.datePicker);
        datePicker.setMaxDate((System.currentTimeMillis()));// one day
        datePicker.setDescendantFocusability(DatePicker.FOCUS_BLOCK_DESCENDANTS);


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgBack:
                mActivity.finish();
                break;
            case R.id.imgDone:
                if (txDate.getText().toString().isEmpty()) {
                    Utils.showLoger(TAG + "day  " + datePicker.getDayOfMonth());
                    Utils.showLoger(TAG + "month  " + datePicker.getMonth());
                    Utils.showLoger(TAG + "year  " + datePicker.getYear());
                    txDate.setText(datePicker.getYear() + "-" + datePicker.getMonth() + "-" + datePicker.getDayOfMonth());
                    imgDone.setImageResource(R.drawable.ic_tick);
                } else {
                    user.setDate_of_birth(txDate.getText().toString().trim());
                    Utils.switchToFragmentUsingAnimation(mActivity, PasswordFragment.newInstance(user, isEmail), true, "", true);

                }

                break;
        }

    }


}