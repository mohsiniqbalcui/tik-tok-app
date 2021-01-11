package com.cybexo.vidyouapp.adapter.home;

import android.content.DialogInterface;
import android.content.Intent;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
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
import com.bumptech.glide.Glide;
import com.cocosw.bottomsheet.BottomSheet;
import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.OtherUserProfileActivity;
import com.cybexo.vidyouapp.activity.home.HomeActivity;
import com.cybexo.vidyouapp.constants.AppURL;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.dialog.VideoCommentsDialog;
import com.cybexo.vidyouapp.fragments.home.HomeFragment;
import com.cybexo.vidyouapp.fragments.home.VideoStoryFragment;
import com.cybexo.vidyouapp.handler.CommonApiHandler;
import com.cybexo.vidyouapp.model.common.VideoModel;
import com.cybexo.vidyouapp.utils.Utils;
import com.like.LikeButton;
import com.like.OnLikeListener;
import com.potyvideo.library.AndExoPlayerView;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

import de.hdodenhof.circleimageview.CircleImageView;
import fm.jiecao.jcvideoplayer_lib.JCVideoPlayer;
import fm.jiecao.jcvideoplayer_lib.JCVideoPlayerStandard;
import hb.xvideoplayer.MxVideoPlayer;
import hb.xvideoplayer.MxVideoPlayerWidget;


public class HomeVideoListAdapter extends RecyclerView.Adapter<HomeVideoListAdapter.MyViewHolder> {
    private ArrayList<VideoModel> dataList;
    public FragmentActivity mActivity;
    public static int dataPosition = 0;
    MyViewHolder myViewHolder;
    boolean isPostionSet = false;
    public String myId = "";
    int prePosition =-1;

    public HomeVideoListAdapter(ArrayList<VideoModel> dataList, int i, FragmentActivity mActivity) {
        this.dataList = dataList;
        this.mActivity = mActivity;
        dataPosition = i;
        if (Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID) != null) {
            myId = Utils.retrieveValuesFromSharedPreferences(mActivity, Constants.USERID);

        }
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.home_videos_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        myViewHolder = holder;
        if (!isPostionSet) {
            position = dataPosition;
            isPostionSet = true;
        }

//        stopmusic();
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
                txtLikesCount, txtCommentCount, txtShareCount;
        MxVideoPlayerWidget videoPlayerWidget;
        CircleImageView userProfileImage;
        ImageView imgShare, imgComment, imgFollowStatus, imgSong, mx_start;
        LikeButton btnLike;
        View topLayer;
        View mView;
        AndExoPlayerView andExoPlayerView;

        JCVideoPlayerStandard videoplayer;
        MyViewHolder(View view) {
            super(view);
            this.mView = view;
            this.imgSong = mView.findViewById(R.id.imgSong);
            this.txtTags = mView.findViewById(R.id.txtTags);
            this.btnLike = mView.findViewById(R.id.btnLike);
            this.songName = mView.findViewById(R.id.songName);
            this.imgShare = mView.findViewById(R.id.imgShare);
            this.topLayer = mView.findViewById(R.id.topLayer);
            this.mx_start = mView.findViewById(R.id.mx_start);
            this.imgComment = mView.findViewById(R.id.imgComment);
            this.txtShareCount = mView.findViewById(R.id.txtShareCount);
            this.txtUserName = mView.findViewById(R.id.txtUserName);
            this.txtLikesCount = mView.findViewById(R.id.txtLikesCount);
            this.imgFollowStatus = mView.findViewById(R.id.imgFollowStatus);
            this.txtCommentCount = mView.findViewById(R.id.txtCommentCount);
            this.userProfileImage = mView.findViewById(R.id.userProfileImage);
            this.videoPlayerWidget = mView.findViewById(R.id.videoPlayerWidget);
            this.txtVideoDescription = mView.findViewById(R.id.txtVideoDescription);

            this.andExoPlayerView = mView.findViewById(R.id.andExoPlayerView);
            this.videoplayer = mView.findViewById(R.id.videoplayer);
        }
    }
//
//    @Override
//    public int getItemViewType(int position) {
//        return position;
//    }


    private void clickListener(MyViewHolder holder, int position) {
        holder.imgShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new BottomSheet.Builder(mActivity).title("You Can ").sheet(R.menu.video_bottom_sheet_menu).listener(new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        switch (which) {
                            case R.id.share:
                                shareVideo(dataList.get(position));
                                break;
                            case R.id.report:
                                showReportMenu(dataList.get(position));

                                break;
                            case R.id.save:
                                saveVideo(dataList.get(position));
                                break;
                            case R.id.cancel:
                                dialog.dismiss();
                                break;
                        }
                    }
                }).show();
            }
        });
//        holder.imgShare.setOnClickListener(v -> shareVideo(dataList.get(position)));
        holder.imgFollowStatus.setOnClickListener(v -> {
            if (dataList.get(position).getUser().getIs_follow() != null && dataList.get(position).getUser().getIs_follow() == 0) {
                followAndUnfollowUser(1, dataList.get(position).getUser().getId(), position);
                holder.imgFollowStatus.setImageResource(R.drawable.ic_tick_circle);
            } else {
                followAndUnfollowUser(0, dataList.get(position).getUser().getId(), position);
                holder.imgFollowStatus.setImageResource(R.drawable.ic_add_circle);
            }

        });


        holder.btnLike.setOnLikeListener(new OnLikeListener() {
            @Override
            public void liked(LikeButton likeButton) {
                likeAndUnlikeVideo(dataList.get(position).getId(), 1);
                dataList.get(position).setIs_like_by_user(1);
                dataList.get(position).setTotal_likes(dataList.get(position).getTotal_likes() + 1);
                holder.txtLikesCount.setText(dataList.get(position).getTotal_likes() + "");
            }

            @Override
            public void unLiked(LikeButton likeButton) {
                likeAndUnlikeVideo(dataList.get(position).getId(), 0);
                dataList.get(position).setIs_like_by_user(0);
                if (dataList.get(position).getTotal_likes() != 0)
                    dataList.get(position).setTotal_likes(dataList.get(position).getTotal_likes() - 1);
                holder.txtLikesCount.setText(dataList.get(position).getTotal_likes() + "");
            }
        });
        if (dataList.get(position).getIs_like_by_user() == 0) {

        } else {

        }

        if (dataList.get(position).getUser() != null) {
            Glide
                    .with(mActivity)
                    .load(AppURL.STORAGE_BASEURL + dataList.get(position).getUser().getProfile_image())
                    .centerCrop()
                    .placeholder(R.drawable.ic_user_profile_white)
                    .into(holder.userProfileImage);
        }

//        holder.topLayer.setOnTouchListener(new View.OnTouchListener() {
//            private GestureDetector gestureDetector = new GestureDetector(mActivity, new GestureDetector.SimpleOnGestureListener() {
//                @Override
//                public boolean onDoubleTap(MotionEvent e) {
//                    if (dataList.get(position).getIs_like() == 0) {
//                        likeAndUnlikeVideo(dataList.get(position).getId(), 1);
//                        dataList.get(position).setIs_like(1);
//                    } else {
//                        likeAndUnlikeVideo(dataList.get(position).getId(), 0);
//                        holder.btnLike.setLiked(false);
//                        dataList.get(position).setIs_like(0);
//                    }
//                    return super.onDoubleTap(e);
//                }
//
//            });
//
//            @Override
//            public boolean onTouch(View v, MotionEvent event) {
//                gestureDetector.onTouchEvent(event);
//                return true;
//            }
//        });

        holder.imgComment.setOnClickListener(v -> {
            if (dataList.get(position).getAllow_comments() == 1) {
                if (Utils.isUserLogin(mActivity)) {
                    showVideoCommentsDialog(dataList.get(position).getId());
                } else {
                    Utils.showAuthDialog(mActivity, false);
                }
            }

        });


        holder.userProfileImage.setOnClickListener(v -> {
            if (dataList.get(position).getUser() != null) {

                if (Utils.isUserLogin(mActivity)) {
                    Intent intent = new Intent(mActivity, OtherUserProfileActivity.class);
                    intent.putExtra(Constants.ARG_PARAM1, dataList.get(position).getUser().getId() + "");
                    mActivity.startActivity(intent);
                    mActivity.overridePendingTransition(R.anim.dialog_slide_up, R.anim.dialog_slide_bottom);
                } else {
                    Utils.showAuthDialog(mActivity, false);
                    stopmusic();
                }

            }

        });
//
//        holder.mx_start.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Utils.showLoger(" holder.mx_start.");
//                holder.videoPlayerWidget.release();
//                holder.videoPlayerWidget.startPlay(AppURL.STORAGE_BASEURL + dataList.get(position).getVideo_url(), MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
//            }
//        });


    }

    private void showReportMenu(VideoModel videoModel) {
        new BottomSheet.Builder(mActivity).title("The content contains:").sheet(R.menu.video_report_option_menu).listener(new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                switch (which) {
                    case R.id.one:
                        reportVideo(videoModel, "Nudity");
                        break;
                    case R.id.two:
                        reportVideo(videoModel, "Violence");
                        break;
                    case R.id.three:
                        reportVideo(videoModel, "Terrorism");
                        break;
                    case R.id.four:
                        reportVideo(videoModel, "Copyrights");
                        break;
                    case R.id.five:
                        reportVideo(videoModel, "Something else");
                        break;
                }
            }
        }).show();
    }

    private void saveVideo(VideoModel videoModel) {
        try {
            CommonApiHandler.setCommonResponse(response -> {
                if (response.getMessage() != null) {
                    Utils.showToast(mActivity, response.getMessage());
                }
            });
            JSONObject object = new JSONObject();
            object.put("video_id", videoModel.getId());
            object.put("user_id", myId);
            object.put("type", 1);
            CommonApiHandler.commonResponse(mActivity, object, AppURL.SAVED_UNSAVED_VIDEO, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    private void reportVideo(VideoModel videoModel, String reportMessage) {
        try {
            CommonApiHandler.setCommonResponse(response -> {
                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, response.getMessage());
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("message", reportMessage);
            object.put("user_id", myId);
            object.put("video_id", videoModel.getId());
            CommonApiHandler.commonResponse(mActivity, object, AppURL.REPORT, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    private void setVideoData(MyViewHolder holder, int position) {

        if (dataList.get(position).getId()!=null){
            animateMusicLogo(holder.imgSong);

            Utils.showLoger(AppURL.STORAGE_BASEURL_S3 + dataList.get(position).getVideo_url());
            Utils.showLoger("http://sample-videos.com/video123/mp4/720/big_buck_bunny_720p_5mb.mp4");

          setVideoPlayerData(holder,position);

//            holder.videoPlayerWidget.setMinimumWidth(mActivity.getWindowManager().getDefaultDisplay().getWidth());
//            holder.videoPlayerWidget.setMinimumHeight(mActivity.getWindowManager().getDefaultDisplay().getHeight());
//            holder.videoPlayerWidget.setTag(holder);
//            Utils.loadVideoThumb(mActivity, AppURL.STORAGE_BASEURL + dataList.get(position).getVideo_thumbnail(), holder.videoPlayerWidget.mThumbImageView);
//
//            String url = AppURL.STORAGE_BASEURL_S3 + dataList.get(position).getVideo_url();
//            String newurl = url.replace(".bin", ".mp4");
//            holder.videoPlayerWidget.autoStartPlay(AppURL.STORAGE_BASEURL_S3 + dataList.get(position).getVideo_url(), MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
//
//            holder.videoPlayerWidget.mBackButton.setVisibility(View.GONE);
////        holder.videoPlayerWidget.isDrawingCacheEnabled();
//            holder.videoPlayerWidget.setDrawingCacheEnabled(true);
//            holder.videoPlayerWidget.mLooping = true;
//>>>>>>> feature/Searching


            if (dataList.get(position).getUser() != null) {
                if (dataList.get(position).getUser().getUsername() != null) {
                    holder.txtUserName.setText("@"+dataList.get(position).getUser().getUsername());
                }
                if (dataList.get(position).getTotal_shares() != null) {
                    holder.txtShareCount.setText(dataList.get(position).getTotal_shares() + "");
                }
                String userId = String.valueOf(dataList.get(position).getUser().getId());
                if (userId.equals(myId)) {
                    holder.imgFollowStatus.setVisibility(View.GONE);
                } else {
                    holder.imgFollowStatus.setVisibility(View.VISIBLE);

                    if (dataList.get(position).getUser().getIs_follow() != null && dataList.get(position).getUser().getIs_follow() == 0) {
                        holder.imgFollowStatus.setImageResource(R.drawable.ic_add_circle);
                    } else {
                        holder.imgFollowStatus.setImageResource(R.drawable.ic_tick_circle);
                    }
                }
            }


            holder.txtVideoDescription.setText(dataList.get(position).getDescription());
            String temTags = "";
            if (dataList.get(position).getTagsOnVideo() != null && dataList.get(position).getTagsOnVideo().size() > 0) {

                for (int i = 0; i < dataList.get(position).getTagsOnVideo().size(); i++) {
                    temTags = temTags + "#" + dataList.get(position).getTagsOnVideo().get(i).getName() + "  ";
                }
            }
            holder.txtTags.setText(temTags);
            holder.songName.setSelected(true);
            holder.songName.setSingleLine(true);
            holder.txtLikesCount.setText(dataList.get(position).getTotal_likes() + "");
            holder.txtCommentCount.setText(dataList.get(position).getTotal_comments() + "");


            holder.btnLike.setLiked(dataList.get(position).getIs_like_by_user() == 1);
        }

    }

    private void setVideoPlayerData(MyViewHolder holder, int position) {
        Utils.showLoger("setVideoPlayerData");

        holder.videoplayer.release();

//        JCVideoPlayerStandard jcVideoPlayerStandard = (JCVideoPlayerStandard) holder.findViewById(R.id.videoplayer);
        holder.videoplayer.setUp(AppURL.STORAGE_BASEURL_S3 + dataList.get(position).getVideo_url()
                , JCVideoPlayerStandard.SCREEN_LAYOUT_NORMAL, "");
        holder.videoplayer.loop = true;
        Utils.loadVideoThumb(mActivity,AppURL.STORAGE_BASEURL + dataList.get(position).getVideo_thumbnail(), holder.videoplayer.thumbImageView);
//        holder.videoplayer.thumbImageView.setImage("http://p.qpic.cn/videoyun/0/2449_43b6f696980311e59ed467f22794e792_1/640");
//        holder.videoplayer.setUp(AppURL.STORAGE_BASEURL_S3 + dataList.get(position).getVideo_url()
//                , JCVideoPlayerStandard.SCREEN_LAYOUT_NORMAL, "");
//


//        holder.videoPlayerWidget.setMinimumWidth(mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        holder.videoPlayerWidget.setMinimumHeight(mActivity.getWindowManager().getDefaultDisplay().getHeight());
//        holder.videoPlayerWidget.setTag(holder);
//        Utils.loadVideoThumb(mActivity, AppURL.STORAGE_BASEURL + dataList.get(position).getVideo_thumbnail(), holder.videoPlayerWidget.mThumbImageView);
//
//            String url =AppURL.STORAGE_BASEURL_S3 + dataList.get(position).getVideo_url();
////        String url ="http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4";
////        String url ="http://exovideosbucket.s3.eu-west-2.amazonaws.com/videos/0AQ4PX28cglf2NbCDRqOlpuUQWm0DSIGiskm0X3M.mp4";
//        String newurl =url.replace(".bin", ".mp4");
//        holder.videoPlayerWidget.autoStartPlay(url, MxVideoPlayer.SCREEN_WINDOW_FULLSCREEN, "");
//
//        holder.videoPlayerWidget.mBackButton.setVisibility(View.GONE);
////        holder.videoPlayerWidget.isDrawingCacheEnabled();
//        holder.videoPlayerWidget.setDrawingCacheEnabled(true);
//        holder.videoPlayerWidget.mLooping = true;



//        HashMap<String , String> extraHeaders = new HashMap<>();
//        extraHeaders.put("foo","bar");
//        holder.andExoPlayerView.setSource(url, extraHeaders);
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
        videoCommentsDialog.getWindow().clearFlags( WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM);
        videoCommentsDialog.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        videoCommentsDialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        videoCommentsDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        videoCommentsDialog.show();

    }


    public void stopmusic() {
        Utils.showLoger("stopmusic call ");
        if (myViewHolder != null && myViewHolder.videoplayer != null){

            myViewHolder.videoplayer.releaseAllVideos();

        }

    }

    private void shareVideo(VideoModel videoModel) {
        try {
            try {
                CommonApiHandler.setCommonResponse(response -> {
                });
                JSONObject object = new JSONObject();
                object.put("video_id", videoModel.getId());
                CommonApiHandler.commonResponse(mActivity, object, AppURL.SHARE_VIDEO, Request.Method.POST);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "VidYou App ");
            String shareMessage = "\n" + videoModel.getDescription() + "\n";

            shareMessage = shareMessage + AppURL.STORAGE_BASEURL_S3 + videoModel.getVideo_url();

            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            mActivity.startActivity(Intent.createChooser(shareIntent, "Choose One"));
        } catch (Exception e) {
            //e.toString();
        }
    }



    private void followAndUnfollowUser(int status, int usID, int position) {

        try {
            CommonApiHandler.setCommonResponse(response -> {

                if (response.getStatus().equals(Constants.SERVER_RESPONSE_CODE_SUCCESS)) {
                    dataList.get(position).getUser().setIs_follow(status);

                } else {
                    if (response.getMessage() != null) {
                        Utils.showToast(mActivity, "Error " + response.getMessage());
                    } else {
                        Utils.showToast(mActivity, "Error " + Constants.Connection_Error);
                    }
                }
            });
            JSONObject object = new JSONObject();
            object.put("status", status);
            object.put("user_id", usID);
            CommonApiHandler.commonResponse(mActivity, object, AppURL.FOLLOW_UNFOLLOW, Request.Method.POST);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void animateMusicLogo(ImageView imgSong) {
//        YoYo.with(Techniques.Swing)
//                .duration(800)
//                .repeat(1000)
//                .playOn(imgSong);
    }


}

