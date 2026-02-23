package com.m.mytailorshop.Rest;

/**
 * Created by Mubashir a on 7/20/2018.
 */

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.support.v7.widget.RecyclerView;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.m.mytailorshop.Home.HomeMain;
import com.m.mytailorshop.Login.LoginModel;
import com.m.mytailorshop.Login.RefreshToken;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.SignUp.TokenMod;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class LoginRetrofit {

    public static Retrofit retrofit;
    private static SharedPreferences channel;
    static String responseAccessToken, responseRefreshToken;
    //    public static SharedPreferences sharedPreferences = null;
    private static String refreshToken;
    private static String accessToken;
    private static String refreshedAccessToken;
    static Context context;


    public static Retrofit getClient(Context context) {
        //getting values from signUp or login
        channel = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        refreshToken = channel.getString("refreshToken", "");
        accessToken = channel.getString("accessToken", "");

        Log.e("refresh_token", "" + refreshToken);
        Log.e("abbas", "" + accessToken);
        final OkHttpClient.Builder httpClient = new OkHttpClient.Builder();


        httpClient.connectTimeout(120, TimeUnit.SECONDS)
                .writeTimeout(120, TimeUnit.SECONDS)
                .readTimeout(120, TimeUnit.SECONDS);

        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);
        httpClient.addInterceptor(logging).build();


        httpClient.addInterceptor(new Interceptor() {
            @RequiresApi(api = Build.VERSION_CODES.KITKAT)
            @Override
            public Response intercept(Chain chain) throws IOException {

                Request intialRequest = chain.request();
                intialRequest = chain.request().newBuilder().addHeader("Authorization", accessToken).build();
                Response response = chain.proceed(intialRequest);

                if (response.code() == 401) {
                    synchronized (httpClient) { //perform all 401 in sync blocks, to avoid multiply token updates
                        try {
                            refreshToken();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        intialRequest = chain.request().newBuilder().addHeader("Authorization", "Bearer " + accessToken).build();
                        Response response1 = chain.proceed(intialRequest);
                        return response1;

                    }

                }

                return response;
            }


        });
        if (retrofit == null) {
            retrofit = new Retrofit.Builder().
                    addConverterFactory(GsonConverterFactory.create()).baseUrl(GlobalVariable.BASE_URL).client(httpClient.build()).build();
        }
        return retrofit;
    }


    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private static int refreshToken() {
        try {
            run();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    static OkHttpClient client = new OkHttpClient();


    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private static void run() throws Exception {

//        RefreshToken refreshTokenModel=new RefreshToken();
//        refreshTokenModel.setClient_id("MyTailorwebaspnetcorespa");
//        refreshTokenModel.setGrant_type("refresh_token");
//        refreshTokenModel.setScope("offline_access");
//        refreshTokenModel.setRefresh_token(refreshToken);


        APIService mApiService = RetrofitClient.getClient(context).create(APIService.class);
        Call<TokenMod> myRefreshToken = mApiService.refreshToken("offline_access",
                "refresh_token", "MyTailorwebaspnetcorespa", refreshToken);
        myRefreshToken.enqueue(new Callback<TokenMod>() {
            @Override
            public void onResponse(Call<TokenMod> call, retrofit2.Response<TokenMod> response) {
                Log.e("TokenSuccess", "" + response.code());
                if (response.code() == 200) {
                    responseAccessToken = response.body().getAccessToken();
                    responseRefreshToken = response.body().getRefreshToken();

                    SharedPreferences.Editor stroingToken = channel.edit();
                    stroingToken.remove("accessToken");
                    stroingToken.remove("refreshToken");
                    stroingToken.putString("accessToken", responseAccessToken);
                    stroingToken.putString("refreshToken", responseRefreshToken);
                    stroingToken.apply();
                    accessToken = channel.getString("accessToken", "");
                    refreshToken = channel.getString("refreshToken", "");
                    Log.e("AccesToken", accessToken);
                    Log.e("RefreshToke", refreshToken);
                }


            }

            @Override
            public void onFailure(Call<TokenMod> call, Throwable t) {
                Log.e("loginRetrofit", "" + t.toString());
            }
        });


//        call after unauthorized
//        MediaType JSON = MediaType.parse("application/x-www-form-urlencoded; charset=utf-8");
//
//        JSONObject jsonExample = new JSONObject();
//        jsonExample.put("scope", "offline_access");
//        jsonExample.put("grantType", "refresh_token");
//        jsonExample.put("client_id", "MyTailorwebaspnetcorespa");
//        jsonExample.put("refreshToken", refreshToken);
//
//        RequestBody body = RequestBody.create(JSON, jsonExample.toString());
//
//        Request request = new Request.Builder()
//                .url(GlobalVariable.BASE_URL + "connect/token")
//                .post(body)
//                .build();
////ZNAsytOg
//        try (Response response = client.newCall(request).execute()) {
//            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);


//            String values = response.body().string();
//            Gson gson = new Gson();
//            TokenMod responseFromReques = gson.fromJson(values, TokenMod.class);
//            refreshToken = responseFromReques.getRefreshToken();
//            accessToken = responseFromReques.getAccessToken();
//            Log.e("newRefreshToken", refreshToken);
//            Log.e("newAccessToken", accessToken);

//        SharedPreferences.Editor stroingToken = sharedPreferences.edit();
//        stroingToken.putString("AccessToken", accessToken);
//        stroingToken.putString("RefreshToken", refreshToken);
//        stroingToken.apply();
//
//
//        accessToken = sharedPreferences.getString("AccessToken", "");
//        refreshToken = sharedPreferences.getString("RefreshToken", "");

//        Log.e("updateMyToken", accessToken);
//        Log.e("updateMyToken", refreshToken);


//            Log.e("UnauthorizedValues", accessToken + " other Value " + refreshToken);
//
//            Log.e("ResponseCode", "000000000---=== " + response);

//        }

    }
}
