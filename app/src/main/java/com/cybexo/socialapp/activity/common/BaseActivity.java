package com.cybexo.socialapp.activity.common;

import android.os.Bundle;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.utils.Utils;
import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;


public class BaseActivity extends AppCompatActivity {
    private TextView txtErrorMsg;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    protected void showProgressDialog(boolean show) {
        Utils.showLoger("showProgressDialog "+show);
        if (findViewById(R.id.progressBar) != null) {
            if (show){
                findViewById(R.id.progressBar).setVisibility(View.VISIBLE);
                YoYo.with(Techniques.SlideInUp)
                        .duration(500)
                        .repeat(0)
                        .playOn(findViewById(R.id.progressBar));
            }else {
                findViewById(R.id.progressBar).setVisibility(View.GONE);
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        setTitle("");
    }

    protected void hideErrorMsg() {
        if (txtErrorMsg != null)
            txtErrorMsg.setVisibility(View.GONE);
    }

}
