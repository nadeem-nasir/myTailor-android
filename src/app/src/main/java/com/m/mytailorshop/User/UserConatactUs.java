package com.m.mytailorshop.User;

import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.View;

import com.m.mytailorshop.R;

public class UserConatactUs extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_conatact_us);
        Toolbar toolbar = (Toolbar) findViewById(R.id.user_contact_us);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Contact us");


    }

}
