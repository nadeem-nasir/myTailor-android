package com.m.mytailorshop.User;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.m.mytailorshop.ClickListeners.Phone;
import com.m.mytailorshop.ClickListeners.myCall;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserSearch extends AppCompatActivity implements Phone, myCall {

    //locations coordinates
    final static int LOCATION_REQUEST = 1;
    LocationManager locationManager;
    double stringLatitude, stringLongitude;
    APIService mAPiService;
    RecyclerView mRecylerView;
    ProgressBar mProgressBar;
    LinearLayoutManager mLayoutManager;
    List<UserSearchItemModel> searchItem = new ArrayList<>();
    UserSearchAdb adapter;
    //scrolling gredients
    boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalRecords, currentPage = 10, pageNumber = 1, count = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_search);
        Toolbar toolbar = (Toolbar) findViewById(R.id.user_search);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("User search");
        mProgressBar = (ProgressBar) findViewById(R.id.progressbar);
        mRecylerView = (RecyclerView) findViewById(R.id.rv_user_search_tailor);
        mLayoutManager = new LinearLayoutManager(UserSearch.this);
        mLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        mRecylerView.setLayoutManager(mLayoutManager);
        mRecylerView.setItemAnimator(new DefaultItemAnimator());

        //scrolling implementations

        mRecylerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
                    isScrolling = true;
                }
            }

            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                currentItems = mLayoutManager.getChildCount();
                Log.e("currentInSearch", "" + currentItems);
                totalItems = mLayoutManager.getItemCount();
                Log.e("total", "" + totalItems);
                scrolledOutItems = mLayoutManager.findFirstVisibleItemPosition();
                Log.e("currentInSearch", "" + scrolledOutItems);
                if (totalRecords == totalItems) {
                    isScrolling = false;
                } else {
                    if (isScrolling && (currentItems + scrolledOutItems == totalItems)) {
                        isScrolling = false;
                        makeRequest();
                    }
                }
            }
        });


//location
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        getLocation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            pageNumber = 1;
            searchItem.clear();
            count = 0;
            makeRequest();

        }
    }


    private void getLocation() {
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION)
                        != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_REQUEST);


        } else {
            Location location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
            Log.e("location", "" + location);
            if (location != null) {
                stringLatitude = location.getLatitude();
                stringLongitude = location.getLongitude();
                makeRequest();
            } else {
                Toasts.toast(UserSearch.this, "Unable to find location");
            }
        }

    }

    //call or sms to tailor from user
    @Override
    public void sendPhone(int values, String phone) {

        int currentapiVersion = android.os.Build.VERSION.SDK_INT;
        if (currentapiVersion == Build.VERSION_CODES.M) {
            Intent smsIntent = new Intent(Intent.ACTION_VIEW);
            smsIntent.setData(Uri.parse("smsto:"));
//                                smsIntent.setType("vnd.android-dir/mms-sms");
            if (phone != null) {
                smsIntent.putExtra("address", new String(phone));
            } else {
                smsIntent.putExtra("address", new String(""));
            }
            smsIntent.putExtra("sms_body", "");

            try {
                startActivity(smsIntent);
                Log.i("Finished sending SMS...", "");
            } catch (android.content.ActivityNotFoundException ex) {
                Toast.makeText(UserSearch.this,
                        "SMS faild, please try again later.", Toast.LENGTH_SHORT).show();
            }
        } else {
            Intent smsIntent = new Intent(Intent.ACTION_VIEW);
            smsIntent.setData(Uri.parse("smsto:"));
            smsIntent.setType("vnd.android-dir/mms-sms");
            if (phone != null) {
                smsIntent.putExtra("address", new String(phone));
            } else {
                smsIntent.putExtra("address", new String());
            }
            smsIntent.putExtra("sms_body", "");

            try {
                startActivity(smsIntent);
                Log.i("Finished sending SMS...", "");
            } catch (android.content.ActivityNotFoundException ex) {
                Toast.makeText(UserSearch.this,
                        "SMS faild, please try again later.", Toast.LENGTH_SHORT).show();
            }
        }
    }


    public void makeRequest() {
        mProgressBar.setVisibility(View.VISIBLE);
        mAPiService = LoginRetrofit.getClient(UserSearch.this).create(APIService.class);
        Call<UserSearchModel> sendLatLog = mAPiService.userSearchTailor(pageNumber, currentPage, stringLatitude, stringLongitude);
        sendLatLog.enqueue(new Callback<UserSearchModel>() {
            @Override
            public void onResponse(Call<UserSearchModel> call, Response<UserSearchModel> response) {
                Log.e("UserSuccess", "" + response.code());
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    searchItem = response.body().getResults();
                    if (count == 0) {
                        adapter = new UserSearchAdb(UserSearch.this, searchItem,  UserSearch.this);
                        mRecylerView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                        count++;
                        pageNumber++;
                    } else {
                        if (searchItem != null) {
                            adapter.addSearchItems(searchItem);
                            pageNumber++;
                            adapter.notifyDataSetChanged();
                        }
                    }

                    if (searchItem.size() == 0) {
                        Toasts.notFound(UserSearch.this);
                    }
                    totalRecords = response.body().getPagingInfo().getTotalRecords();
                    Log.e("ResponseTotal", totalRecords + " sixe " + searchItem.size());

                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(UserSearch.this);
                            break;
                        case 400:
                            Toasts.toast(UserSearch.this, "Bad request");
                            break;
                        case 204:
                            Toasts.notFound(UserSearch.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UserSearch.this);
                            Intent gotoLogin = new Intent(UserSearch.this, UserLogin.class);
                            startActivity(gotoLogin);
                            finish();
                            break;
                        case 500:
                            Toasts.serverError(UserSearch.this);
                            break;
                        default:
                            Toasts.defaultError(UserSearch.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<UserSearchModel> call, Throwable t) {
                Log.e("failure", t.toString());
                Toasts.failureToast(UserSearch.this);
                mProgressBar.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void doCall(String phoneNumber) {
//        Intent intent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + phoneNumber));
//        if (ContextCompat.checkSelfPermission(UserSearch.this,
//                Manifest.permission.CALL_PHONE)
//                != PackageManager.PERMISSION_GRANTED) {
//
//            ActivityCompat.requestPermissions(UserSearch.this,
//                    new String[]{Manifest.permission.CALL_PHONE},
//                    1);
//        } else {
//            //You already have permission
//            try {
//                startActivity(intent);
//            } catch (SecurityException e) {
//                e.printStackTrace();
//            }
//
//        }
    }
}
