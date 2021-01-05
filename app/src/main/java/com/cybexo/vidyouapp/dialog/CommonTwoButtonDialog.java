package com.cybexo.vidyouapp.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.interfaces.CommonTwoValueListener;


public class CommonTwoButtonDialog extends Dialog implements View.OnClickListener {
    public Context mActivity;
    CommonTwoValueListener commonTwoValueListener;
    String title, label;
    TextView dialogTitle, txtLabel;
    Button btn_negative, btn_Positive;

    public CommonTwoButtonDialog(Context activity, String title, String label,String btnPositiveLabel,String btnNegativeLabel, CommonTwoValueListener listener) {
        super(activity);
        this.mActivity = activity;
        this.commonTwoValueListener = listener;
        this.title = title;
        this.label = label;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.common_two_butto_dialog);
        initUI();
    }

    private void initUI() {
        dialogTitle = findViewById(R.id.dialogTitle);
        btn_negative = findViewById(R.id.btn_negative);
        btn_Positive = findViewById(R.id.btn_Positive);
        txtLabel = findViewById(R.id.txtLabel);
        setData();
        clicklistners();
    }

    private void setData() {
        dialogTitle.setText(title);
        txtLabel.setText(label);
    }
    private void clicklistners() {
        btn_negative.setOnClickListener(this);
        btn_Positive.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_Positive:
                commonTwoValueListener.onCommonTwoValueListener("Done", "Done");
                dismiss();
                break;
            case R.id.btn_negative:
                dismiss();
                break;
        }
    }
}
