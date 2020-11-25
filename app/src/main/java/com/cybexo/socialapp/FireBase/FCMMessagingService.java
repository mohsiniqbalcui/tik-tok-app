package com.cybexo.socialapp.FireBase;

import android.app.Notification;
import android.app.NotificationManager;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.cybexo.socialapp.R;
import com.cybexo.socialapp.utils.Utils;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import static com.cybexo.socialapp.services.App.FCM_CHANNEL_ID;

public class FCMMessagingService extends FirebaseMessagingService {

    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        Utils.showLoger("onMessageReceived Called");

        Utils.showLoger("onMessageReceived: Message received from"+ remoteMessage.getFrom());

        if (remoteMessage.getNotification()!= null){
            String title = remoteMessage.getNotification().getTitle();
            String body = remoteMessage.getNotification().getBody();

            Notification notification = new NotificationCompat.Builder(this,FCM_CHANNEL_ID)
                    .setSmallIcon(R.drawable.ic_message_icon)
                    .setContentTitle(title)
                    .setContentText(body)
                    .build();

            NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            manager.notify(1002, notification);
        }

        if (remoteMessage.getData().size() > 0){
            Utils.showLoger("onMessageReceivedData: Data size: " + remoteMessage.getData().size() );

            for (String key : remoteMessage.getData().keySet()){
                Utils.showLoger("onMessageReceived key: "+ key + " Data: " + remoteMessage.getData().get(key));

            }
            Utils.showLoger("onMessageReceivedData: " + remoteMessage.getData().toString());
        }
    }

    @Override
    public void onDeletedMessages() {
        super.onDeletedMessages();
        Utils.showLoger("onDeletedMessages Called");
    }

    @Override
    public void onNewToken(@NonNull String s) {
        super.onNewToken(s);
        Utils.showLoger("onDeletedMessages Called " + s);
    }
}
