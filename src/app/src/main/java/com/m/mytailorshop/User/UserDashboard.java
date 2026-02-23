package com.m.mytailorshop.User;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;

import com.google.gson.JsonObject;
import com.m.mytailorshop.Home.DashboardModel;
import com.m.mytailorshop.Home.MainHomeAdapter;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.firebase.UserDeviceIdModel;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 9/13/2018.
 */

public class UserDashboard extends AppCompatActivity
        implements MainHomeAdapter.ItemClickListener, NavigationView.OnNavigationItemSelectedListener {
    RecyclerView mRecylerView;
    boolean isTailer, isUser;

    public static final String MyPREFERENCES = "MyPrefs";
    public SharedPreferences sharedPreferences;

    List<DashboardModel> userData = new ArrayList<>();

    boolean CheckCredentials;
    String appId, currentDateTime;
    APIService mAPiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.user_dashboard);
        sharedPreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        appId = sharedPreferences.getString("AppId", "");
        SimpleDateFormat currentDate = new SimpleDateFormat("yyyy-MM-dd");
        currentDateTime = currentDate.format(new Date());
        Toolbar toolbar = (Toolbar) findViewById(R.id.user_toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Meradarzi");

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

//user data for dashboard
        userData.add(new DashboardModel(R.drawable.search, "My Search"));
        userData.add(new DashboardModel(R.drawable.profile_icon, "My Profile"));
        userData.add(new DashboardModel(R.drawable.contact_us_icon, "Contact us"));


        mRecylerView = (RecyclerView) findViewById(R.id.rv_user_home);
        int numberOfColumns = 2;
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(UserDashboard.this, numberOfColumns);
        mRecylerView.setLayoutManager(layoutManager);
        mRecylerView.setItemAnimator(new DefaultItemAnimator());
        MainHomeAdapter adapter = new MainHomeAdapter(UserDashboard.this,userData);
        adapter.setClickListener(this);
        mRecylerView.setAdapter(adapter);
        makeDeviceRegisterationRequest();
        makeUserInfoRequest();
    }

    public void makeUserInfoRequest() {
        mAPiService = LoginRetrofit.getClient(UserDashboard.this).create(APIService.class);
        Call<JsonObject> userInfoModelCall = mAPiService.userInformation();
        userInfoModelCall.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                if (response.code() == 200 && response.body() != null & response.isSuccessful()) {
                    isTailer = response.body().getAsJsonObject().get("currentUserIsTailor").getAsBoolean();
                    isUser = response.body().getAsJsonObject().get("currentUserIsUser").getAsBoolean();
                    Log.e("tailor", "" + isTailer + isUser + response.code());
                    SharedPreferences.Editor userDetails = sharedPreferences.edit();
                    userDetails.putBoolean("tailer", isTailer);
                    userDetails.putBoolean("user", isUser);
                    userDetails.putBoolean("hasLogin", true);
                    userDetails.apply();
                    boolean t1 = sharedPreferences.getBoolean("tailer", false);
                    boolean t2 = sharedPreferences.getBoolean("user", false);

                    Log.e("userTest", "" + t1 + t2);


                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                Log.e("fail", t.toString());

            }
        });


    }


    public void makeDeviceRegisterationRequest() {
        UserDeviceIdModel myAppId = new UserDeviceIdModel();
        myAppId.setUserDeviceRegistrationId(appId);
        myAppId.setUserDeviceIdLocal(0);
        myAppId.setIdentityUserId(0);
        myAppId.setUserTypesId(0);
        myAppId.setUserDevicePhoneName("");
        myAppId.setUserId(0);
        myAppId.setUserDeviceRegistrationDate(currentDateTime);
        myAppId.setUserPhoneNumber("");
        myAppId.setUserDeviceTypeId(0);

        mAPiService = LoginRetrofit.getClient(UserDashboard.this).create(APIService.class);
        Call<UserDeviceIdModel> userDeviceIdModelCall = mAPiService.deviceId(myAppId);
        userDeviceIdModelCall.enqueue(new Callback<UserDeviceIdModel>() {
            @Override
            public void onResponse(Call<UserDeviceIdModel> call, Response<UserDeviceIdModel> response) {
                Log.e("Tag", "" + response.code());
            }

            @Override
            public void onFailure(Call<UserDeviceIdModel> call, Throwable t) {
                Log.e("Tag", "" + t.toString());
            }
        });


    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }


    @Override
    public void onItemClick(View view, int position) {
        Intent navigation;
        switch (position + 1) {
            case 1:
                navigation = new Intent(UserDashboard.this, UserSearch.class);
                startActivity(navigation);
                break;
            case 2:
                navigation = new Intent(UserDashboard.this, UserProfile.class);
                startActivity(navigation);
                break;
            case 3:
                navigation = new Intent(UserDashboard.this, UserConatactUs.class);
                startActivity(navigation);
                break;

        }


    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_camera) {
            makeTransforAccountRequest();
        } else if (id == R.id.nav_gallery) {
            makeDeleteAccountRequest();
        } else if (id == R.id.nav_slideshow) {
            Intent gotoLogout = new Intent(UserDashboard.this, UserLogin.class)
                    .setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("tailer", false);
            editor.putBoolean("user", false);
            editor.apply();
            finish();
            gotoLogout.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            gotoLogout.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(gotoLogout);

        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;

    }

    public void makeDeleteAccountRequest() {
        mAPiService = LoginRetrofit.getClient(UserDashboard.this).create(APIService.class);
        Call<ResponseBody> mDeleteAccount = mAPiService.deleteAccount();
        mDeleteAccount.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Log.e("deleteSuccess", "" + response.code());
                if (response.code() == 204) {
                    Intent gotoLogout = new Intent(UserDashboard.this, UserLogin.class)
                            .setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("tailer", false);
                    editor.putBoolean("user", false);
                    editor.apply();
                    finish();
                    gotoLogout.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    gotoLogout.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(gotoLogout);
                    Toasts.toast(UserDashboard.this, GlobalVariable.delete);
                }

            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.e("deleteFail", "" + t.toString());
                Toasts.toast(UserDashboard.this, GlobalVariable.error_deleting);
            }
        });
    }

    public void makeTransforAccountRequest() {

        mAPiService = LoginRetrofit.getClient(UserDashboard.this).create(APIService.class);
        Call<ResponseBody> mTransfor = mAPiService.trasforAccount();
        mTransfor.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Log.e("trasforSuccess", "" + response.code());
                if (response.code() == 200) {
                    Intent gotoLogout = new Intent(UserDashboard.this, UserLogin.class)
                            .setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("tailer", false);
                    editor.putBoolean("user", false);
                    editor.apply();
                    finish();
                    gotoLogout.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    gotoLogout.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(gotoLogout);
                    Toasts.toast(UserDashboard.this, GlobalVariable.account_transfor);
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.e("trasforFail", "" + t.toString());
                Toasts.toast(UserDashboard.this, GlobalVariable.error_account_transfor);
            }
        });

    }


}
