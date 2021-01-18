package com.cybexo.vidyouapp.firebase;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.cybexo.vidyouapp.R;
import com.cybexo.vidyouapp.activity.OtherUserProfileActivity;
import com.cybexo.vidyouapp.activity.home.HomeActivity;
import com.cybexo.vidyouapp.activity.videos.VideoPlayFromNotificationActivity;
import com.cybexo.vidyouapp.constants.Constants;
import com.cybexo.vidyouapp.services.App;
import com.cybexo.vidyouapp.utils.Utils;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Map;

import static com.cybexo.vidyouapp.constants.Constants.TYPE_COMMENT_NOTIFICATION;
import static com.cybexo.vidyouapp.constants.Constants.TYPE_FOLLOW_NOTIFICATION;
import static com.cybexo.vidyouapp.constants.Constants.TYPE_LIKE_NOTIFICATION;
import static com.cybexo.vidyouapp.services.App.FCM_CHANNEL_ID;

public class FCMService extends FirebaseMessagingService {

    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        Utils.showLoger("onMessageReceived");

        Utils.showLoger("onMessageReceived: Message received from getData " + remoteMessage.getData().toString());
        Utils.showLoger("onMessageReceived: Message received from getNotification " + remoteMessage.getNotification().toString());

        if (remoteMessage.getData().size() > 0) {
            Utils.showLoger("onMessageReceivedData: Data size: " + remoteMessage.getData().size());
            Utils.showLoger("onMessageReceivedData Key values " + remoteMessage.getData().keySet());

            Map<String, String> params = remoteMessage.getData();
            JSONObject object = new JSONObject(params);
            Utils.showLoger("JSON OBJECT" + object.toString());
            try {
                String sender = object.getString("sender");
                String typeID = object.getString("type_id");
                JSONObject objSender = new JSONObject(sender);
                String id = objSender.getString("id");
                String name = objSender.getString("name");
                Utils.showLoger("typeID Notification " + typeID);

                switch (typeID) {
                    case TYPE_FOLLOW_NOTIFICATION: {
                        String message = name + " started following you";
                        Utils.showLoger("Follow Other User");
                        sendNotification("Started Following", message, id);
                        break;
                    }

                    case TYPE_COMMENT_NOTIFICATION: {
                        String video_id = object.getString("video_id");
                        Utils.showLoger("video_id " + video_id);
                        String commentVideo = name + " Commented on your video.";
                        Utils.showLoger("Comment video");
                        sendNotification("Commented on video", commentVideo, video_id);
                        break;
                    }
                    case TYPE_LIKE_NOTIFICATION: {
                        String video_id = object.getString("video_id");
                        Utils.showLoger("video_id " + video_id);
                        String likeVideo = name + " liked your video";
                        sendNotification("Liked video", likeVideo, video_id);
                        break;
                    }
                }


            } catch (JSONException e) {
                e.printStackTrace();
            }

        }


        setUserNotificationCount();


    }

    private void setUserNotificationCount() {
        int pendingNotificationsCount = App.getPendingNotificationsCount() + 1;
        App.setPendingNotificationsCount(pendingNotificationsCount);
        Utils.showLoger("HomeActivity.mNotificationCount " + HomeActivity.mNotificationCount);
        Utils.showLoger("pendingNotificationsCount " + pendingNotificationsCount);
        HomeActivity.mNotificationCount = pendingNotificationsCount + HomeActivity.mNotificationCount;
        App.setPendingNotificationsCount(0);
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (HomeActivity.textNotificationCount != null) {
                    HomeActivity.textNotificationCount.setVisibility(View.VISIBLE);
                    HomeActivity.textNotificationCount.setText("" + HomeActivity.mNotificationCount);
                }

            }
        });
    }


    private void sendNotification(String title, String message, String actionId) {
        Intent i;
        if (title.equals("Started Following")) {
            i = new Intent(this, OtherUserProfileActivity.class);
        } else {
            i = new Intent(this, VideoPlayFromNotificationActivity.class);
        }

        i.putExtra(Constants.ARG_PARAM1, actionId);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 1, i, PendingIntent.FLAG_ONE_SHOT);


        Notification notification = new NotificationCompat.Builder(this, FCM_CHANNEL_ID)
                .setSmallIcon(R.drawable.app_logo)
                .setContentTitle(title)
                .setContentText(message)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .build();

        NotificationManager manager = getSystemService(NotificationManager.class);
        manager.notify(1, notification);
    }

    @Override
    public void onDeletedMessages() {

        super.onDeletedMessages();
        Utils.showLoger("onDeletedMessages Called");
    }

    @Override
    public void onNewToken(@NonNull String s) {
        super.onNewToken(s);
        Utils.showLoger("onNewToken Called " + s);
    }
}
