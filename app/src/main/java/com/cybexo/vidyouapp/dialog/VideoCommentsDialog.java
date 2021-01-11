package com.cybexo.vidyouapp.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.adapter.home.VideoCommentsAdapter;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.handler.VideoApiHandler;
import com.cybexo.vidyouapp.interfaces.VideoCommentsResponseListener;
import com.cybexo.vidyouapp.model.common.VideoComment;
import com.cybexo.vidyouapp.model.common.VideoCommentResponse;
import com.cybexo.vidyouapp.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;


public class VideoCommentsDialog extends Dialog implements View.OnClickListener {
    public Context mActivity;
    TextView commentCount;
    ImageView imgBack, imgSend;
    RecyclerView recyclerView;
    EditText edComment;
    LinearLayout topLayout;
    ArrayList<VideoComment> dataList;
    int videoId;

    public VideoCommentsDialog(Context activity, int videoID) {
        super(activity, R.style.full_screen_dialog);
        this.mActivity = activity;
        this.videoId = videoID;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_video_comments);
        initUI();
    }

    private void initUI() {
        imgBack = findViewById(R.id.imgBack);
        imgSend = findViewById(R.id.imgSend);
        edComment = findViewById(R.id.edComment);
        topLayout = findViewById(R.id.topLayout);
        recyclerView = findViewById(R.id.recyclerView);
        commentCount = findViewById(R.id.commentCount);
        initClickListeners();
        loadData();
    }

    private void loadData() {
        dataList = new ArrayList<>();
        VideoApiHandler.setVideoCommentsData(new VideoCommentsResponseListener() {
            @Override
            public void onVideoCommentsResponseListener(VideoCommentResponse response) {
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (dataList.size()>0){
                        if (response.getData() != null) {
                            dataList = response.getData();
                            populateData();
                        }
                    }else {
                        if (response.getData() != null) {
                            dataList = response.getData();
                            populateData();
                        }
                    }


                    if (response.getData() != null) {
                        dataList = response.getData();
                        if (dataList != null) {
                            populateData();
                            commentCount.setText(dataList.size() + " comments");
                        }
                    }
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });
        JSONObject object = new JSONObject();
        try {
            object.put("video_id", videoId);
            VideoApiHandler.videoCommentListData(mActivity, Request.Method.POST, AppURL.POST_COMMENT_LIST, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }


    private void populateData() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(mActivity, 1);
        recyclerView.setLayoutManager(gridLayoutManager);
        VideoCommentsAdapter adapter = new VideoCommentsAdapter(dataList, mActivity);
        recyclerView.setAdapter(adapter);
        recyclerView.smoothScrollToPosition(dataList.size() - 1);
    }

    private void initClickListeners() {
        imgSend.setOnClickListener(this);
        imgBack.setOnClickListener(this);

    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.imgSend:
                sendComment();
                break;
            case R.id.imgBack:
                Utils.showLoger("imgBack  preess ");
                dismiss();
                break;
        }
    }

    private void sendComment() {
        String temComment = edComment.getText().toString();
        edComment.setText("");
        VideoApiHandler.setVideoCommentsData(new VideoCommentsResponseListener() {
            @Override
            public void onVideoCommentsResponseListener(VideoCommentResponse response) {
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getData() != null) {
                        dataList = response.getData();
                        if (dataList != null) {
                            populateData();
                            commentCount.setText(dataList.size() + " comments");
                        }
                    }
                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                    }
                }
            }
        });
        JSONObject object = new JSONObject();
        try {
            object.put("video_id", videoId);
            object.put("message", temComment);

            VideoApiHandler.videoCommentListData(mActivity, Request.Method.POST, AppURL.POST_COMMENT, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }


    }
}
