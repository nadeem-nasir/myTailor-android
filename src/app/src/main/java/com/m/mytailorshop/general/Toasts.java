package com.m.mytailorshop.general;

import android.content.Context;
import android.content.Intent;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;

import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;

/**
 * Created by Mubashir a on 7/29/2018.
 */

public class Toasts {

    int code;

    public static void toast(Context context, String message) {
        android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show();

    }

    public static void successToast(Context context) {
        android.widget.Toast.makeText(context, "Created", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void updateToast(Context context) {
        android.widget.Toast.makeText(context, "Updated", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void deleteToast(Context context) {
        android.widget.Toast.makeText(context, "Deleted", android.widget.Toast.LENGTH_LONG).show();
    }

    public static void failureToast(Context context) {
        android.widget.Toast.makeText(context, "Check internet connection", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void notFound(Context context) {
        android.widget.Toast.makeText(context, "No more record found", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void unAuthorized(Context context) {
        android.widget.Toast.makeText(context, "Please login again", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void serverError(Context context) {
        android.widget.Toast.makeText(context, "Internal server error ", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void defaultError(Context context) {
        android.widget.Toast.makeText(context, "Unknown error", android.widget.Toast.LENGTH_LONG).show();

    }


}
