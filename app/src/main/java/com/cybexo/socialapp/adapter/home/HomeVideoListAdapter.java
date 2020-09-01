package com.cybexo.socialapp.adapter.home;

import android.content.Intent;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.activity.videos.VideoGridActivity;
import com.cybexo.socialapp.constants.AppURL;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.dialog.VideoCommentsDialog;
import com.cybexo.socialapp.handler.CommonApiHandler;
import com.cybexo.socialapp.model.common.VideoModel;
import com.cybexo.socialapp.utils.Utils;
import com.like.LikeButton;
import com.like.OnLikeListener;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import hb.xvideoplayer.MxVideoPlayer;
import hb.xvideoplayer.MxVideoPlayerWidget;


public class HomeVideoListAdapter extends RecyclerView.Adapter<HomeVideoListAdapter.MyViewHolder> {
    public static MxVideoPlayerWidget videoPlayerWidget;
    private ArrayList<VideoModel> dataList;
    public FragmentActivity mActivity;
    private boolean isFromProfile;


    public HomeVideoListAdapter(ArrayList<VideoModel> dataList, FragmentActivity mActivity, boolean isFromProfile) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        this.isFromProfile = isFromProfile;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.home_videos_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        holder.btnLike.setLiked(false);
        if (dataList.get(position).getIs_like() == 1) {
            holder.btnLike.setLiked(true);
        } else {
            holder.btnLike.setLiked(false);
        }
        setVideoData(holder, position);
        clickListener(holder, position);
    }

    @Override
    public int getItemCount() {
        if (dataList != null) {
            return dataList.size();
        }
        return 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView songName, txtUserName, txtVideoDescription, txtTags,
                txtComentCount, txtLikesCount, txtShareCount;

        CircleImageView userProfileImage;
        ImageView imgShare, imgComment,imgSong;
        LikeButton btnLike;
        View topLayer;
        View mView;

        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.txtTags = mView.findViewById(R.id.txtTags);
            this.imgSong = mView.findViewById(R.id.imgSong);
            this.btnLike = mView.findViewById(R.id.btnLike);
            this.songName = mView.findViewById(R.id.songName);
            this.imgShare = mView.findViewById(R.id.imgShare);
            this.topLayer = mView.findViewById(R.id.topLayer);
            this.imgComment = mView.findViewById(R.id.imgComment);
            this.txtUserName = mView.findViewById(R.id.txtUserName);
            this.txtShareCount = mView.findViewById(R.id.txtShareCount);
            this.txtLikesCount = mView.findViewById(R.id.txtLikesCount);
            this.txtComentCount = mView.findViewById(R.id.txtComentCount);
            this.userProfileImage = mView.findViewById(R.id.userProfileImage);
            videoPlayerWidget = mView.findViewById(R.id.videoPlayerWidget);
            this.txtVideoDescription = mView.findViewById(R.id.txtVideoDescription);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }


    private void clickListener(MyViewHolder holder, int position) {

        holder.imgShare.setOnClickListener(v -> shareVideo(dataList.get(position)));

        holder.btnLike.setOnLikeListener(new OnLikeListener() {
            @Override
            public void liked(LikeButton likeButton) {
                likeAndUnlikeVideo(dataList.get(position).getId(), 1);
                dataList.get(position).setIs_like(1);
                int likeCount = dataList.get(position).getTotal_likes() + 1;
                dataList.get(position).setTotal_likes(likeCount);
                holder.txtLikesCount.setText(likeCount + "");
            }

            @Override
            public void unLiked(LikeButton likeButton) {
                likeAndUnlikeVideo(dataList.get(position).getId(), 0);
                dataList.get(position).setIs_like(0);
                int likeCount1 = dataList.get(position).getTotal_likes() - 1;
                dataList.get(position).setTotal_likes(likeCount1);
                holder.txtLikesCount.setText(likeCount1 + "");
            }
        });

        holder.topLayer.setOnTouchListener(new View.OnTouchListener() {
            private GestureDetector gestureDetector = new GestureDetector(mActivity, new GestureDetector.SimpleOnGestureListener() {
                @Override
                public boolean onDoubleTap(MotionEvent e) {
                    if (dataList.get(position).getIs_like() == 0) {
                        likeAndUnlikeVideo(dataList.get(position).getId(), 1);
                        holder.btnLike.setLiked(true);
                        dataList.get(position).setIs_like(1);
                    } else {
                        likeAndUnlikeVideo(dataList.get(position).getId(), 0);
                        holder.btnLike.setLiked(false);
                        dataList.get(position).setIs_like(0);
                    }
                    return super.onDoubleTap(e);
                }

            });

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                gestureDetector.onTouchEvent(event);
                return true;
            }
        });

        holder.imgComment.setOnClickListener(v -> {
            if (Utils.isUserLogin(mActivity)) {
                showVideoCommentsDialog(dataList.get(position).getId());
            } else {
                Utils.showAuthDialog(mActivity, false);
            }
        });

        holder.userProfileImage.setOnClickListener(v -> {
            if (dataList.get(position).getUser() != null) {
                if (isFromProfile) {
                    openOtherUserActivity(dataList.get(position).getUser().getId());
                } else {
                    mActivity.finish();
                }
            }
        });
        holder.txtUserName.setOnClickListener(view -> {
            if (isFromProfile) {
                openOtherUserActivity(dataList.get(position).getUser().getId());
            } else {
                mActivity.finish();
            }
        });

holder.songName.setOnClickListener(view -> mActivity.startActivity(new Intent(mActivity, VideoGridActivity.class)));
holder.imgSong.setOnClickListener(view -> mActivity.startActivity(new Intent(mActivity, VideoGridActivity.class)));
    }

    private void openOtherUserActivity(Integer userID) {
        Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
        intent.putExtra(Constants.ARG_PARAM1, userID);
        mActivity.startActivity(intent);
        mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);

    }

    private void setVideoData(MyViewHolder holder, int position) {
        Utils.showLoger(AppURL.STORAGE_BASEURL + dataList.get(position).getVideo_url());


        videoPlayerWidget.autoStartPlay(AppURL.STORAGE_BASEURL + dataList.get(position).getVideo_url(), MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
        videoPlayerWidget.mBackButton.setVisibility(View.GONE);

        holder.txtComentCount.setText(dataList.get(position).getTotal_comments() + "");
        holder.txtLikesCount.setText(dataList.get(position).getTotal_likes() + "");
        holder.txtShareCount.setText(dataList.get(position).getTotal_shares() + "");

        if (dataList.get(position).getUser() != null) {
            holder.txtUserName.setText(dataList.get(position).getUser().getUsername());
        }

        holder.txtVideoDescription.setText(dataList.get(position).getDescription());
        Utils.showLoger("txtVideoDescription " + dataList.get(position).getDescription());
        holder.txtTags.setText(dataList.get(position).getTags());
        holder.songName.setSelected(true);
        holder.songName.setSingleLine(true);

    }

    private void likeAndUnlikeVideo(Integer videoID, int isLike) {
        // 1 for like
        // 0 for unlike
        try {
            CommonApiHandler.setCommonResponse(response -> {
            });
            JSONObject object = new JSONObject();
            object.put("video_id", videoID);
            object.put("type", isLike);
            CommonApiHandler.commonResponse(mActivity, object, AppURL.LIKE_UNLIKE_VIDEO, Request.Method.POST);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void shareVideoApi(Integer videoID) {
        // 1 for like
        // 0 for unlike
        try {
            CommonApiHandler.setCommonResponse(response -> {
            });
            JSONObject object = new JSONObject();
            object.put("video_id", videoID);
            CommonApiHandler.commonResponse(mActivity, object, AppURL.SHARE_VIDEO, Request.Method.POST);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void showVideoCommentsDialog(Integer videoId) {

        DisplayMetrics displayMetrics = new DisplayMetrics();
        mActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        VideoCommentsDialog videoCommentsDialog = new VideoCommentsDialog(mActivity, videoId);
        Window window = videoCommentsDialog.getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        videoCommentsDialog.setCanceledOnTouchOutside(false);
        wlp.gravity = Gravity.BOTTOM;
        wlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        wlp.width = displayMetrics.widthPixels;
        window.setAttributes(wlp);
        videoCommentsDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        videoCommentsDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        videoCommentsDialog.show();

    }

    private void shareVideo(VideoModel videoModel) {
        try {
            shareVideoApi(videoModel.getId());
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Exo Social App ");
            String shareMessage = "\n" + videoModel.getDescription() + "\n";
            shareMessage = shareMessage + AppURL.STORAGE_BASEURL + videoModel.getVideo_url();
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            mActivity.startActivity(Intent.createChooser(shareIntent, "Choose One"));
        } catch (Exception e) {
            //e.toString();
        }
    }

}

