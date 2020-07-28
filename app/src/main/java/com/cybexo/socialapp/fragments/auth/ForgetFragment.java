package com.cybexo.socialapp.fragments.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.FragmentActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.fragments.BaseFragment;


public class ForgetFragment extends BaseFragment implements View.OnClickListener {
    private String TAG = " ForgetFragment ";
    FragmentActivity mActivity;
    EditText edEmail;
    Button imgDone;

    public ForgetFragment() {
        // Required empty public constructor
    }


    public static ForgetFragment newInstance() {
        ForgetFragment fragment = new ForgetFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_forget, container, false);
        getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        intiUI(view);
        return view;
    }

    private void intiUI(View view) {
        mActivity = getActivity();
        edEmail = view.findViewById(R.id.edEmail);
        imgDone = view.findViewById(R.id.imgDone);
        imgDone.setOnClickListener(this);
    }

    @Override
    protected void loadData() {

    }

    @Override
    protected void populateData() {

    }

    @Override
    protected void fragmentBackPressed() {

    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgDone:
                forgetPassewordWithFirebase();
                break;
        }
    }

    private void forgetPassewordWithFirebase() {

    }


}