package com.m.mytailorshop.Home;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;

import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.User.UserDashboard;


public class SplashActivity extends AppCompatActivity {

    private static int SPLASH_TIME_OUT = 3000;
    public static final String MyPREFERENCES = "MyPrefs";
    public SharedPreferences sharedPreferences;
    boolean checkCredentials, isTailer, isUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        sharedPreferences = getSharedPreferences(MyPREFERENCES, MODE_PRIVATE);
        checkCredentials = sharedPreferences.getBoolean("hasLogin", false);
        isTailer = sharedPreferences.getBoolean("tailer", false);
        isUser = sharedPreferences.getBoolean("user", false);
        Log.e("sp_tailor", "" + isTailer + checkCredentials);
        Log.e("sp_user", "" + isUser);
        setContentView(R.layout.activity_splash);
        new Handler().postDelayed(new Runnable() {

            @Override
            public void run() {
                if (isTailer && checkCredentials) {
                    Intent skipLoginActivity = new Intent(SplashActivity.this, HomeMain.class);
                    startActivity(skipLoginActivity);
                    finish();
                    Log.e("tailer", "" + checkCredentials + isTailer);
                } else if (isUser) {
                    Intent gotoPublic = new Intent(SplashActivity.this, UserDashboard.class);
                    startActivity(gotoPublic);
                    finish();
                    Log.e("user", "" + "user");
                } else {
                    Intent gotoPublic = new Intent(SplashActivity.this, UserLogin.class);
                    startActivity(gotoPublic);
                    finish();
                    Log.e("login", "" + "Login");
                }
            }
        }, SPLASH_TIME_OUT);
    }
}
