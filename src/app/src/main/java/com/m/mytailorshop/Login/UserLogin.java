package com.m.mytailorshop.Login;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.app.AppCompatDelegate;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.m.mytailorshop.Home.HomeFrag;
import com.m.mytailorshop.Home.HomeMain;

import com.m.mytailorshop.Home.UserInfoModel;
import com.m.mytailorshop.Profile.ProfileFrag;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.Rest.RetrofitClient;
import com.m.mytailorshop.SignUp.SignUp;
import com.m.mytailorshop.SignUp.TokenMod;
import com.m.mytailorshop.User.UserDashboard;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 7/30/2018.
 */

public class UserLogin extends AppCompatActivity implements View.OnClickListener {

    CheckBox mRemember_me;
    EditText mEmail, mPassword, mDialogEmail;
    Button mLogin;
    TextView mForgetPassword;
    LinearLayout mLinearLayout;
    String email, password, dialogEmail;
    ProgressBar mProgressbar, mDialogProfressbar;
    APIService mApiService;
    boolean rememberMe, isTailer, isUser;
    Dialog dialog;

    public static final String MyPREFERENCES = "MyPrefs";
    SharedPreferences sharedpreferences;
    SharedPreferences.Editor editor;

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_user);
        sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        initialize();
    }

    public void initialize() {
        mRemember_me = (CheckBox) findViewById(R.id.cb_remember_me);
        mEmail = (EditText) findViewById(R.id.et_login_email);
        mEmail.setOnClickListener(this);
        mPassword = (EditText) findViewById(R.id.et_login_pwd);
        mPassword.setOnClickListener(this);
        mForgetPassword = (TextView) findViewById(R.id.tv_login_forget_pwd);
        mForgetPassword.setOnClickListener(this);
        mLogin = (Button) findViewById(R.id.btn_login);
        mLogin.setOnClickListener(this);
        mLinearLayout = (LinearLayout) findViewById(R.id.ll_goto_sign_up);
        mLinearLayout.setOnClickListener(this);
        mProgressbar = (ProgressBar) findViewById(R.id.progressbar);
    }

    public void checkBoxValue() {
        if (mRemember_me.isChecked()) {
            rememberMe = true;
            Log.e("true", "true" + rememberMe);
        } else {
            rememberMe = false;
            Log.e("false", "false" + rememberMe);
        }
    }

    public void reset() {
        mEmail.setText("");
        mPassword.setText("");

    }

    public void validation() {
        email = mEmail.getText().toString().trim();
        password = mPassword.getText().toString().trim();
        if (email.length() == 0) {
            mEmail.setError(GlobalVariable.error_validation);
        } else if (password.length() == 0) {
            mPassword.setError(GlobalVariable.error_validation);
        } else {
//            request
            makeLoginReq();
        }

    }

    private void makeLoginReq() {
        mProgressbar.setVisibility(View.VISIBLE);
        LoginModel loginModel = new LoginModel();
        loginModel.setEmail(email);
        loginModel.setPassword(password);
        loginModel.setRememberMe(rememberMe);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        retrofit2.Call<LoginModel> login = mApiService.login(loginModel);
        login.enqueue(new Callback<LoginModel>() {
            @Override
            public void onResponse(retrofit2.Call<LoginModel> call, Response<LoginModel> response) {
                if (response.code() == 200) {
                    reset();
                    final Call<TokenMod> accessToken = mApiService.getToken(email, password, "offline_access",
                            "password", "MyTailorwebaspnetcorespa");
                    accessToken.enqueue(new Callback<TokenMod>() {
                        @Override
                        public void onResponse(Call<TokenMod> call, Response<TokenMod> response) {
                            if (response.code() == 200) {

                                String accessToken = "Bearer " + response.body().getAccessToken();
                                String refreshToken = response.body().getRefreshToken();

                                Log.e("Mubashir", accessToken);
                                Log.e("refreshToken", response.body().getRefreshToken());

                                //adding values in files for all request header
                                editor = sharedpreferences.edit();
                                editor.putString("accessToken", accessToken);
                                editor.putString("refreshToken", refreshToken);
                                editor.apply();
                                String myTest = sharedpreferences.getString("accessToken", "");
                                Log.e("haris", myTest);


                            }
                            Log.e("Success", "" + response.code());
                        }

                        @Override
                        public void onFailure(Call<TokenMod> call, Throwable t) {
                            Log.e("fail", "" + t.toString());
                            mProgressbar.setVisibility(View.GONE);
                        }
                    });

                    mProgressbar.setVisibility(View.VISIBLE);
                    getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        public void run() {

//                            mProgressbar.setVisibility(View.VISIBLE);
                            mApiService = LoginRetrofit.getClient(getApplicationContext()).create(APIService.class);
                            Call<JsonObject> userInfoModelCall = mApiService.userInformation();
                            userInfoModelCall.enqueue(new Callback<JsonObject>() {
                                @Override
                                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                                    if (response.body() != null && response.isSuccessful() && response.code() == 200) {
//                                        mProgressbar.setVisibility(View.GONE);
                                        isTailer = response.body().getAsJsonObject().get("currentUserIsTailor").getAsBoolean();
                                        isUser = response.body().getAsJsonObject().get("currentUserIsUser").getAsBoolean();
                                        //checking for tailor or user and navigation to its corresponding screen

                                        if (isTailer) {
                                            Intent gotoTailer = new Intent(UserLogin.this, HomeMain.class);
                                            startActivity(gotoTailer);
                                            finish();
                                        } else {
                                            Intent gotoUser = new Intent(UserLogin.this, UserDashboard.class);
                                            startActivity(gotoUser);
                                            finish();
                                        }
                                    }
                                }

                                @Override
                                public void onFailure(Call<JsonObject> call, Throwable t) {
                                    Toasts.failureToast(UserLogin.this);
                                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                                }
                            });


                        }
                    }, 5000);   //5 seconds
                } else {
//error messages from server
                    try {
                        mProgressbar.setVisibility(View.GONE);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        JSONObject errorMessage = new JSONObject(response.errorBody().string());
                        Toasts.toast(UserLogin.this, errorMessage.getString("message"));

                    } catch (JSONException e) {
                        mProgressbar.setVisibility(View.GONE);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        e.printStackTrace();
                    } catch (IOException e) {
                        mProgressbar.setVisibility(View.GONE);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        e.printStackTrace();
                    }
                }


            }

            @Override
            public void onFailure(retrofit2.Call<LoginModel> call, Throwable t) {
                mProgressbar.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(UserLogin.this);
                Log.e("fail", "" + t.toString());
            }
        });


    }

    @Override
    public void onClick(View v) {
        int viewIds = v.getId();
        switch (viewIds) {
            case R.id.et_login_email:
                mEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_login_pwd:
                mPassword.setFocusableInTouchMode(true);
                break;
            case R.id.ll_goto_sign_up:
                Intent gotoLogin = new Intent(UserLogin.this, SignUp.class);
                startActivity(gotoLogin);
                break;
            case R.id.btn_login:
                checkBoxValue();
                validation();
                break;
            case R.id.tv_login_forget_pwd:
                dialog = new Dialog(UserLogin.this);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(false);
                dialog.setContentView(R.layout.login_popup_window);

                mDialogEmail = (EditText) dialog.findViewById(R.id.et_dialog_email);
                mDialogProfressbar = (ProgressBar) dialog.findViewById(R.id.progressbar);
                Button btnCancel = (Button) dialog.findViewById(R.id.dialog_cancel);
                btnCancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });
                Button btnSuccess = (Button) dialog.findViewById(R.id.dialog_ok);
                btnSuccess.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialogEmail = mDialogEmail.getText().toString().trim();
                        if (dialogEmail.length() == 0) {
                            mDialogEmail.setError(GlobalVariable.error_validation);
                        } else {
                            makeRecoverPassword();
                        }
                    }
                });
                dialog.show();
                break;
        }

    }

    private void makeRecoverPassword() {
        mDialogProfressbar.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        ForgotPassword forgetPassword = new ForgotPassword();
        forgetPassword.setEmail(dialogEmail);
        forgetPassword.setClientId("MyTailorAPIClientId");
        forgetPassword.setClientSecret("MyTailorAPISecret");
        Call<ResponseBody> mypass = mApiService.forgetPassword(forgetPassword);
        mypass.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mDialogProfressbar.setVisibility(View.GONE);
                if (response.code() == 200) {
                    dialog.dismiss();
                    Log.e("success", "res" + response.code());
                    Toasts.toast(UserLogin.this, GlobalVariable.password_recovered);
                    mDialogEmail.setText("");
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(UserLogin.this);
                            break;
                        case 204:
                            Toasts.notFound(UserLogin.this);
                            break;
                        case 400:
                            Toasts.notFound(UserLogin.this);
                            break;
                        case 500:
                            Toasts.notFound(UserLogin.this);
                            break;
                        default:
                            Toasts.notFound(UserLogin.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.e("fail", "res" + t.toString());
                Toasts.failureToast(UserLogin.this);
                mDialogProfressbar.setVisibility(View.GONE);


            }
        });
    }
}
