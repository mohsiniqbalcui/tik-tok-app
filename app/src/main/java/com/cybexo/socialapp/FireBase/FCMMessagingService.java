package com.cybexo.socialapp.FireBase;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Color;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.activity.OtherUserProfileActivity;
import com.cybexo.socialapp.constants.Constants;
import com.cybexo.socialapp.model.user.User;
import com.cybexo.socialapp.utils.Utils;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import static com.cybexo.socialapp.services.App.FCM_CHANNEL_ID;

public class FCMMessagingService extends FirebaseMessagingService {

    String key;
    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        Utils.showLoger("onMessageReceived Called");

        Utils.showLoger("onMessageReceived: Message received from " + remoteMessage.getFrom());

        if (remoteMessage.getNotification() != null) {
            String title = remoteMessage.getNotification().getTitle();
            Utils.showLoger("Message Notification title "+  title);
            String body = remoteMessage.getNotification().getBody();
            Utils.showLoger("Message Notification body "+  body);
            String click_action = remoteMessage.getNotification().getClickAction();
            Utils.showLoger("Message Notification click_action "+  click_action);

          //  sendNotification(title, body, click_action);

        }

        if (remoteMessage.getData().size() > 0) {
            Utils.showLoger("onMessageReceivedData: Data size: " + remoteMessage.getData().size());

            Utils.showLoger("onMessageReceivedData Key values " + remoteMessage.getData().keySet());

            if (remoteMessage.getData().get("type")!= null){
                key = (remoteMessage.getData().get("type"));
                Utils.showLoger("onMessageReceived type: " + key);

                switch (key) {
                    case "Follow":
                        String title = remoteMessage.getNotification().getTitle();
                        String body = remoteMessage.getNotification().getBody();
                        String click_action = remoteMessage.getNotification().getClickAction();
                        sendNotification(title,body, click_action);
                        Utils.showLoger("Follow Notification");
                        break;
                    case "Like":
                        Utils.showLoger("Like Notification");
                        break;
                    case "Comment":
                        Utils.showLoger("Comment Notification");
                        break;
                    default:
                        Utils.showLoger("Other Notification");
                        break;
                }
            }


            Utils.showLoger("onMessageReceivedData: " + remoteMessage.getData().toString());
        }
    }

    private void sendNotification(String title, String body, String click_action) {
        Intent i = new Intent(this, OtherUserProfileActivity.class);
        i.putExtra(Constants.ARG_PARAM1, 3);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 1002, i, PendingIntent.FLAG_ONE_SHOT);

        Notification notification = new NotificationCompat.Builder(this, FCM_CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_message_icon)
                .setContentTitle(title)
                .setContentText(body)
                .setColor(Color.BLUE)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .build();

        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        manager.notify(1002, notification);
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
