package com.cybexo.socialapp.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.interfaces.CommonTwoValueListener;
import com.cybexo.socialapp.utils.Utils;


public class EditProfileDialog extends Dialog implements View.OnClickListener {
    public Context mActivity;
    CommonTwoValueListener commonTwoValueListener;
    String key, value, title, label;
    TextView dialogTitle, txtLabel;
    EditText valueEditText;
    ImageView btnClose;
    TextView btnDone;

    public EditProfileDialog(Context activity, String key, String value, String title, String label, CommonTwoValueListener listener) {
        super(activity);
        this.mActivity = activity;
        this.commonTwoValueListener = listener;
        this.key = key;
        this.value = value;
        this.title = title;
        this.label = label;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.edit_profile_dialog);
        initUI();
    }

    private void initUI() {
        dialogTitle = findViewById(R.id.dialogTitle);
        valueEditText = findViewById(R.id.valueEditText);
        btnDone = findViewById(R.id.btnDone);
        txtLabel = findViewById(R.id.txtLabel);
        btnClose = findViewById(R.id.btnClose);
        setData();
        clicklistners();
    }

    private void setData() {
        dialogTitle.setText(title);
        txtLabel.setText(label);
        valueEditText.setText(value);
        setDataProperty();
    }

    private void setDataProperty() {
        if (key.equals("name")) {
            valueEditText.setFilters(new InputFilter[] { new InputFilter.LengthFilter(20) });
            valueEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_NORMAL);
            valueEditText.setMaxLines(1);
        } else if (key.equals("email")) {
            valueEditText.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS | InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS);
            valueEditText.setMaxLines(1);
        } else if (key.equals("bio")) {
            valueEditText.setFilters(new InputFilter[] { new InputFilter.LengthFilter(100) });
            valueEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_NORMAL);
        } else if (key.equals("facebook")) {
            valueEditText.setInputType(InputType.TYPE_CLASS_TEXT);
            valueEditText.setMaxLines(5);
        }  else if (key.equals("web")) {
            valueEditText.setInputType(InputType.TYPE_CLASS_TEXT);
            valueEditText.setMaxLines(5);
        }else if (key.equals("Instagram")) {
            valueEditText.setInputType(InputType.TYPE_CLASS_TEXT);
            valueEditText.setMaxLines(5);
        }
    }

    private void clicklistners() {
        btnDone.setOnClickListener(this);
        btnClose.setOnClickListener(this);

    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnDone:
                checkData(key);

                break;
            case R.id.btnClose:
                dismiss();
                break;
        }
    }

    private void checkData(String key) {
        if (key.equals("name")) {
            Utils.showLoger("key    : "+key);
            commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
            dismiss();
        } else if (key.equals("email")) {
            Utils.showLoger("key    : "+key);
            if (Utils.isValidEmail(valueEditText)) {
                commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
                dismiss();
            }else if (!TextUtils.isEmpty(valueEditText.getText().toString().trim())){
                valueEditText.setError("Invalid email format");
                Utils.showToast(mActivity, "Invalid email format");
            }else {
                commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
                dismiss();
            }

        } else if (key.equals("bio")) {
            Utils.showLoger("key    : "+key);
            commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
            dismiss();
        } else if (key.equals("facebook")) {
            Utils.showLoger("key    : "+key);
            Utils.showLoger("valueEditText.getText().toString()    : "+valueEditText.getText().toString());
            if (URLUtil.isValidUrl(valueEditText.getText().toString().trim())) {
                commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
                dismiss();
            }else if (!TextUtils.isEmpty(valueEditText.getText().toString().trim())){
                valueEditText.setError("Invalid facebook link");
                Utils.showToast(mActivity, "Invalid facebook link");
            }else {
                commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
                dismiss();
            }

        } else if (key.equals("Instagram")) {
            Utils.showLoger("key    : "+key);
            if (URLUtil.isValidUrl(valueEditText.getText().toString().trim())) {
                commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
                dismiss();
            }else if (!TextUtils.isEmpty(valueEditText.getText().toString().trim())){
                valueEditText.setError("Invalid Instagram link");
                Utils.showToast(mActivity, "Invalid Instagram link");
            }else {
                commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
                dismiss();
            }
        } else if (key.equals("web")) {
            Utils.showLoger("key    : "+key);
            if (URLUtil.isValidUrl(valueEditText.getText().toString().trim())) {
                commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
                dismiss();
            }else if (!TextUtils.isEmpty(valueEditText.getText().toString().trim())){
                valueEditText.setError("Invalid website link");
                Utils.showToast(mActivity, "Invalid website link");
            }else {
                commonTwoValueListener.onCommonTwoValueListener(key, valueEditText.getText().toString());
                dismiss();
            }

        }
    }
}
