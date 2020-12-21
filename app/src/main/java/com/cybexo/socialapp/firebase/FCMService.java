package com.cybexo.socialapp.firebase;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.activity.videos.VideoPlayFromNotificationActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.utils.Utils;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Map;

import static com.cybexo.socialapp.constants.Constants.TYPE_COMMENT_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_FOLLOW_NOTIFICATION;
import static com.cybexo.socialapp.constants.Constants.TYPE_LIKE_NOTIFICATION;
import static com.cybexo.socialapp.services.App.FCM_CHANNEL_ID;

public class FCMService extends FirebaseMessagingService {


    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        Utils.showLoger("onMessageReceived" );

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
              //  String title = objSender.getString("name");
                String name = objSender.getString("name");
                String video_id = object.getString("video_id");
                Utils.showLoger("video_id "+ video_id);

                switch (typeID) {
                    case TYPE_FOLLOW_NOTIFICATION:
                        String message = name + " started following you";
                        sendNotification("Started Following",message, id);
                        break;
                    case TYPE_COMMENT_NOTIFICATION: {
                        String commentVideo = name + " Commented on your video.";
<<<<<<< HEAD
                        videoLikeCommentNotification(commentVideo,video_id);
                        Utils.showLoger("Comment video");
=======
                        sendNotification("Commented on video", commentVideo,id);
>>>>>>> feature/OtherUserProfile
                        break;
                    }
                    case TYPE_LIKE_NOTIFICATION: {
                        String likeVideo = name + " liked your video";
<<<<<<< HEAD
                        videoLikeCommentNotification(likeVideo, video_id);
                        Utils.showLoger("Like video");
=======
                        sendNotification("Liked video", likeVideo, id);
>>>>>>> feature/OtherUserProfile
                        break;
                    }
                }


            } catch (JSONException e) {
                e.printStackTrace();
            }

        }
    }

    private void sendNotification(String title, String message, String senderID) {
        Utils.showLoger("sendNotification" );
        Intent i = new Intent(this, OtherUserProfileActivity.class);
        i.putExtra(Constants.ARG_PARAM1, senderID);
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

    private void videoLikeCommentNotification(String title,  String video_id){
        Intent i = new Intent(this, VideoPlayFromNotificationActivity.class);
        i.putExtra(Constants.ARG_PARAM1, video_id);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 1, i, PendingIntent.FLAG_ONE_SHOT);

        Notification notification = new NotificationCompat.Builder(this, FCM_CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_message_icon)
                .setContentTitle(title)
                .setContentText("")
                .setColor(Color.BLUE)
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
