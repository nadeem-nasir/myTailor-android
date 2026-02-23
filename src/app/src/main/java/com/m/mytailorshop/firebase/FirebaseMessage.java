package com.m.mytailorshop.firebase;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.net.Uri;
import android.support.v4.app.NotificationCompat;
import android.util.Log;


import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.m.mytailorshop.R;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * Created by Mubashir a on 5/30/2018.
 */

public class FirebaseMessage extends FirebaseMessagingService {
    public FirebaseMessage() {
        super();
    }

    String token;
    public static final String MyPREFERENCES = "MyPrefs";
    SharedPreferences sharedPreferences;


    @Override
    public void onNewToken(String mToken) {
        super.onNewToken(mToken);
        Log.e("APPTOKEN", mToken);


//        token = FirebaseInstanceId.getInstance().getToken();
        sharedPreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor AppTOken = sharedPreferences.edit();
        AppTOken.putString("AppId", mToken);
        AppTOken.apply();
//        Log.e("MyRefreshedToken", token);

    }

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {


        if (remoteMessage.getData().size() > 0) {
            Log.e("Remote Message", "Message data payload: " + remoteMessage.getData().toString());
            JSONObject data = new JSONObject(remoteMessage.getData());
            try {
                String JsonMessae = data.getString("extra_inforamtion");
            } catch (JSONException e) {
                e.printStackTrace();
            }


        }
        if (remoteMessage.getNotification().getBody() != null) {
            Log.e("notifications", "Message Notification Body: " + remoteMessage.getNotification().getBody());

            String title = remoteMessage.getNotification().getTitle();
            String messageBody = remoteMessage.getNotification().getBody();
            String clickAction = remoteMessage.getNotification().getClickAction();

            Log.e("title", "" + title);
            Log.e("body", "" + messageBody);
            Log.e("clickAction", "" + clickAction);
            if (title != null || messageBody != null || clickAction != null) {


                sendNotification(title, messageBody, clickAction);
            }
        }
    }

    private void sendNotification(String title, String messagebody, String clickAction) {
//        Intent intent = null;
        String NOTIFICATION_CHANNEL_ID = "my_channel_id_01";
//        if (clickAction.equals("Test")) {
//            intent = new Intent(this, Test.class);
//            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//        }
//        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent,
//                PendingIntent.FLAG_ONE_SHOT);
//        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);


//        RemoteMessage.Notification notification = remoteMessage.getNotification();
//        Intent intent = new Intent(this, MainDashboardIcon.class);
//        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent,
//                PendingIntent.FLAG_ONE_SHOT);

        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID).
                setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher_round))
                .setSmallIcon(R.mipmap.ic_launcher_round)
                .setContentTitle(title)
                .setContentText(messagebody)
                .setAutoCancel(true)
                .setSound(defaultSoundUri);
//                .setContentIntent(pendingIntent);

        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        notificationManager.notify(0, notificationBuilder.build());
    }

    @Override
    public void onDeletedMessages() {
        super.onDeletedMessages();
    }


}
