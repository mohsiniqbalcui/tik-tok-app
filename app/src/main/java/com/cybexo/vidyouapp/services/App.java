package com.cybexo.vidyouapp.services;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

import com.cybexo.vidyouapp.utils.Utils;

public class App extends Application implements LifecycleObserver {

    public static final String FCM_CHANNEL_ID = "FCM_CHANNEL_ID";
    private static int pendingNotificationsCount = 0;



    @Override
    public void onCreate() {
        super.onCreate();
        Utils.showLoger("onCreate Application ");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            NotificationChannel fcmChannel = new NotificationChannel(
                    FCM_CHANNEL_ID,"FCM_Channel", NotificationManager.IMPORTANCE_HIGH);

            NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

            notificationManager.createNotificationChannel(fcmChannel);
        }


    }


    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppBackgrounded() {
        Utils.showLoger("onAppBackgrounded");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onAppForegrounded() {
        Utils.showLoger("onAppForegrounded");
    }

    public static int getPendingNotificationsCount() {
        return pendingNotificationsCount;
    }
    
    public static void setPendingNotificationsCount(int pendingNotifications) {
        pendingNotificationsCount = pendingNotifications;
    }
}
