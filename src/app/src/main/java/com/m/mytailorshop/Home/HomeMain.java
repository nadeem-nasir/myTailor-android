package com.m.mytailorshop.Home;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.support.design.widget.NavigationView;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.m.mytailorshop.Customer.CustomerFrag;
import com.m.mytailorshop.Customer.NewCustomer;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.Measurment.CreateNewMeasurement;
import com.m.mytailorshop.Order.CompletedOrder;
import com.m.mytailorshop.Order.DelieveredOrder;
import com.m.mytailorshop.Order.OrderFrag;
import com.m.mytailorshop.Order.PendingOrder;
import com.m.mytailorshop.Product.NewProduct;
import com.m.mytailorshop.Product.ProductFrag;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.firebase.UserDeviceIdModel;
import com.m.mytailorshop.general.Toasts;
import com.roughike.bottombar.BottomBar;
import com.roughike.bottombar.OnTabSelectListener;

import java.text.SimpleDateFormat;
import java.util.Date;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeMain extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener/*MainHomeAdapter.ItemClickListener*/ {
    public static final String MyPREFERENCES = "MyPrefs";
    public SharedPreferences sharedPreferences;
    Context context;
    APIService mAPiService;
    CustomerFrag customerFrag = new CustomerFrag();
    OrderFrag orderFrag = new OrderFrag();
    ProductFrag productFrag = new ProductFrag();
    NavigationView navigationView;
    View headerLayout;
    TextView mTailerName, mTailerEmail, mTailerPhone;
    String fullName, appId, currentDateTime;
    FrameLayout mMainLayout;
    private boolean CheckCredentials, isTailer, isUser;

    //locations coordinates
    final static int LOCATION_REQUEST = 1;
    LocationManager locationManager;
    double stringLatitude, stringLongitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_main);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        sharedPreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        CheckCredentials = sharedPreferences.getBoolean("hasLogin", false);
        appId = sharedPreferences.getString("AppId", "");
        SimpleDateFormat currentDate = new SimpleDateFormat("yyyy-MM-dd");
        currentDateTime = currentDate.format(new Date());
        Log.e("myAppId", appId + " hello from time " + currentDateTime);
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        //locations
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
//        getLocation();

        navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        headerLayout = navigationView.getHeaderView(0);
        mTailerEmail = (TextView) headerLayout.findViewById(R.id.nav_header_tailer_email);
        mTailerName = (TextView) headerLayout.findViewById(R.id.nav_header_tailer_name);
        mTailerPhone = (TextView) headerLayout.findViewById(R.id.nav_header_tailer_phone);
        mMainLayout = (FrameLayout) findViewById(R.id.f_container);

        BottomBar bottomBar = (BottomBar) findViewById(R.id.navigationView);
        for (int i = 0; i < bottomBar.getTabCount(); i++) {
            bottomBar.getTabAtPosition(i).setGravity(Gravity.CENTER_VERTICAL);
        }
        bottomBar.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelected(int tabId) {
                switch (tabId) {
                    case R.id.home:
                        loadFragment(new HomeFrag());
                        break;
                    case R.id.topchart:
                        loadFragment(customerFrag);
                        break;
                    case R.id.likeyou:
                        loadFragment(orderFrag);
                        break;
                    case R.id.profile:
                        loadFragment(productFrag);
                        break;
                }
            }
        });
        makeUserInfoRequest();
        makeDeviceRegisterationRequest();


    }

    private void getLocation() {
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION)
                        != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_REQUEST);


        } else {
            Location location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
            if (location != null) {
                stringLatitude = location.getLatitude();
                stringLongitude = location.getLongitude();
                mAPiService = LoginRetrofit.getClient(HomeMain.this).create(APIService.class);
                Call<ResponseBody> sendLatLog = mAPiService.tailorLocation(stringLatitude, stringLongitude);
                sendLatLog.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                        Log.e("locationSuccess", "" + response.code());
                        if (response.code() == 200) {
                            Toasts.toast(getApplicationContext(), "Location saved");
                        } else {
                            switch (response.code()) {
                                case 404:
                                    Toasts.notFound(HomeMain.this);
                                    break;
                                case 400:
                                    Toasts.toast(HomeMain.this, "Bad request");
                                    break;
                                case 204:
                                    Toasts.notFound(HomeMain.this);
                                    break;
                                case 401:
                                    Toasts.unAuthorized(HomeMain.this);
                                    Intent gotoLogin = new Intent(HomeMain.this, UserLogin.class);
                                    startActivity(gotoLogin);
                                    finish();
                                    break;
                                case 500:
                                    Toasts.serverError(HomeMain.this);
                                    break;
                                default:
                                    Toasts.defaultError(HomeMain.this);
                                    break;
                            }
                        }
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        Log.e("failure", t.toString());
                    }
                });


            } else {
                Toasts.toast(HomeMain.this, "Unable to find location");
            }
        }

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

        mAPiService = LoginRetrofit.getClient(HomeMain.this).create(APIService.class);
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

    private void loadFragment(Fragment fragment) {
        if (fragment != null) {
            FragmentManager fg = getSupportFragmentManager();
            FragmentTransaction ft = fg.beginTransaction();
            ft.replace(R.id.f_container, fragment);
//            ft.addToBackStack(null);
            ft.commit();
        }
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

    public void makeUserInfoRequest() {
        mAPiService = LoginRetrofit.getClient(getApplicationContext()).create(APIService.class);
        Call<UserInfoModel> userInfoModelCall = mAPiService.userInfo();
        userInfoModelCall.enqueue(new Callback<UserInfoModel>() {
            @Override
            public void onResponse(Call<UserInfoModel> call, Response<UserInfoModel> response) {
                Log.e("success", "" + response.code());
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    if (response.body().currentUserEmail != null) {
                        mTailerEmail.setText(response.body().currentUserEmail);
                    }
                    if (response.body().currentUserFirstName != null &&
                            response.body().currentUserLastName != null) {
                        fullName = response.body().currentUserFirstName + " " +
                                response.body().currentUserLastName;
                        mTailerName.setText(fullName);
                    }
                    if (response.body().currentUserPhoneNumber1 != null) {
                        mTailerPhone.setText(response.body().currentUserPhoneNumber1);
                    } else {
                        mTailerPhone.setText("0300-0000000");
                    }
                    isTailer = response.body().currentUserIsTailor;
                    isUser = response.body().currentUserIsUser;
                    Log.e("check", "" + isTailer + isUser);

                    SharedPreferences.Editor userDetails = sharedPreferences.edit();
                    userDetails.putBoolean("tailer", isTailer);
                    userDetails.putBoolean("user", isUser);
                    userDetails.putBoolean("hasLogin", true);
                    userDetails.apply();
                    boolean t1 = sharedPreferences.getBoolean("tailer", false);
                    boolean t2 = sharedPreferences.getBoolean("user", false);

                    Log.e("MeasurementTypeAdb", "" + t1 + t2);


                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(context);
                            break;
                        case 204:
                            Toasts.notFound(context);
                            break;
                        case 401:
                            Toasts.unAuthorized(HomeMain.this);
                            Intent gotoLogin = new Intent(HomeMain.this, UserLogin.class);
                            startActivity(gotoLogin);
                            finish();
                            break;
                        case 500:
                            Toasts.serverError(HomeMain.this);
                            break;
                        default:
                            Toasts.defaultError(HomeMain.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<UserInfoModel> call, Throwable t) {
                Log.e("fail", "" + t.toString());
            }
        });


    }


    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {

        int id = item.getItemId();
        if (id == R.id.nav_create_customer) {
            loadFragment(new NewCustomer());
        } else if (id == R.id.nav_create_product) {
            loadFragment(new NewProduct());
        } else if (id == R.id.nav_create_measurement) {
            loadFragment(new CreateNewMeasurement());
        } else if (id == R.id.nav_pending_orders) {
            loadFragment(new PendingOrder());
        } else if (id == R.id.nav_completed_orders) {
            loadFragment(new CompletedOrder());
        } else if (id == R.id.nav_delievered_orders) {
            loadFragment(new DelieveredOrder());
        } else if (id == R.id.nav_update_location) {
            getLocation();
        } else if (id == R.id.nav_logout) {
            Intent gotoLogout = new Intent(HomeMain.this, UserLogin.class)
                    .setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            if (CheckCredentials) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("hasLogin", false);
            editor.putBoolean("tailor", false);
            editor.putBoolean("user", false);
            editor.apply();
            Log.e("logout", "" + sharedPreferences.getBoolean("tailor", false));
//            }
            finish();
            gotoLogout.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            gotoLogout.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(gotoLogout);
        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

}
