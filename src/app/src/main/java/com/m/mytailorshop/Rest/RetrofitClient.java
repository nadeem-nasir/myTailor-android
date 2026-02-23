package com.m.mytailorshop.Rest;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.m.mytailorshop.general.GlobalVariable;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by mubas on 12/24/2017.
 */

public class RetrofitClient {

    public static Retrofit retrofit;
    Context context;
    private static Request request;

    public static Retrofit getClient(Context context) {
        if (retrofit == null) {
            //adding for header testing purpose all request.
            OkHttpClient.Builder okHttpClient = new OkHttpClient.Builder();
            // added it for timeout
            OkHttpClient client;
            OkHttpClient.Builder builder = new OkHttpClient.Builder()
                    .connectTimeout(120, TimeUnit.SECONDS)
                    .writeTimeout(120, TimeUnit.SECONDS)
                    .readTimeout(120, TimeUnit.SECONDS);
            //loggin response in logcat.
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);
            okHttpClient.addInterceptor(logging);
            client = okHttpClient.build();

//            Gson gson = new GsonBuilder()
//                    .setLenient()
//                    .create();


            retrofit = new Retrofit.Builder()
                    .addConverterFactory(GsonConverterFactory.create())
                    .baseUrl(GlobalVariable.BASE_URL)
                    .client(client)
                    .build();
        }
        return retrofit;
    }


}