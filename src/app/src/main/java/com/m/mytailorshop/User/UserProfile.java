package com.m.mytailorshop.User;

import android.content.Context;
import android.content.Intent;
import android.icu.text.UnicodeSet;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;

import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserProfile extends AppCompatActivity implements View.OnClickListener {

    RadioButton mMale, mFemale;
    ProgressBar mProgressBar;
    EditText mPhoneOne, mPhoneTwo, mStreetName, mPostalCode;
    Button mSave;
    boolean gender;
    int countryId, userId;
    String phoneOne, phoneTwo, streetName, postalCode;
    APIService mAPiService;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);
        Toolbar toolbar = (Toolbar) findViewById(R.id.user_profile);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("User profile");
        intialize();


    }


    private void intialize() {
        mMale = (RadioButton) findViewById(R.id.rb_user_male);
        mFemale = (RadioButton) findViewById(R.id.rb_user_female);
        mProgressBar = (ProgressBar) findViewById(R.id.progressbar);
        mPhoneOne = (EditText) findViewById(R.id.et_user_phone_1);
        mPhoneTwo = (EditText) findViewById(R.id.et_user_phone_2);
        mStreetName = (EditText) findViewById(R.id.et_user_street_name);
        mPostalCode = (EditText) findViewById(R.id.et_user_postal_code);
        mSave = (Button) findViewById(R.id.btn_user_update);
        mSave.setOnClickListener(this);
        makeUserProfileRequest();

    }

    public void reset() {
        mPhoneOne.setText("");
        mPhoneTwo.setText("");
        mStreetName.setText("");
        mPostalCode.setText("");
    }

    public void userType() {
        if (mMale.isChecked()) {
            gender = true;
            Log.e("male", "" + gender);
        } else {
            gender = false;
            Log.e("female", "" + gender);
        }
    }

    public void validation() {
        phoneOne = mPhoneOne.getText().toString().trim();
        phoneTwo = mPhoneTwo.getText().toString().trim();
        streetName = mStreetName.getText().toString().trim();
        postalCode = mPostalCode.getText().toString().trim();
        if (phoneOne.length() == 0) {
            mPhoneOne.setError(GlobalVariable.error_validation);
        }  else if (streetName.length() == 0) {
            mStreetName.setError(GlobalVariable.error_validation);
        } else if (postalCode.length() == 0) {
            mPostalCode.setError(GlobalVariable.error_validation);
        } else {
            userType();
            makeUserUpdateProfileRequest();
        }

    }

    private void makeUserUpdateProfileRequest() {
        mProgressBar.setVisibility(View.VISIBLE);
        UserProfileModel userProfileModel = new UserProfileModel();
        userProfileModel.setIdentityUserId(userId);
        userProfileModel.setPhoneNumber2(phoneOne);
        userProfileModel.setPhoneNumber3(phoneTwo);
        userProfileModel.setStreetName(streetName);
        userProfileModel.setPostalCode(postalCode);
        userProfileModel.setCountryId(countryId);
        userProfileModel.setSex(gender);
        mAPiService = LoginRetrofit.getClient(UserProfile.this).create(APIService.class);
        Call<Void> mUpdateUser = mAPiService.updatingUserProfile(userProfileModel);
        mUpdateUser.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.e("UpdateSuccesss", "" + response.code());
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 200) {
                    reset();
                    Toasts.updateToast(UserProfile.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(UserProfile.this);
                            break;
                        case 204:
                            Toasts.notFound(UserProfile.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UserProfile.this);
                            Intent gotoLogin = new Intent(UserProfile.this, UserLogin.class);
                            startActivity(gotoLogin);
                            finish();
                            break;
                        case 500:
                            Toasts.serverError(UserProfile.this);
                            break;
                        default:
                            Toasts.defaultError(UserProfile.this);
                            break;
                    }
                }

            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e("UpdateFail", "" + t.toString());
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(UserProfile.this);
            }
        });

    }

    private void makeUserProfileRequest() {
        mProgressBar.setVisibility(View.VISIBLE);
        mAPiService = LoginRetrofit.getClient(UserProfile.this).create(APIService.class);
        Call<UserProfileModel> mUserProfile = mAPiService.userProfile();
        mUserProfile.enqueue(new Callback<UserProfileModel>() {
            @Override
            public void onResponse(Call<UserProfileModel> call, Response<UserProfileModel> response) {
                mProgressBar.setVisibility(View.GONE);
                Log.e("UserSuccess", "" + response.code());
                if (response.body() != null && response.code() == 200 && response.isSuccessful()) {
                    phoneOne = response.body().getPhoneNumber2();
                    phoneTwo = response.body().getPhoneNumber3();
                    streetName = response.body().getStreetName();
                    postalCode = response.body().getPostalCode();
                    countryId = response.body().getCountryId();
                    userId = response.body().getIdentityUserId();
                    gender = response.body().getSex();

                    if (phoneOne != null) {
                        mPhoneOne.setText(phoneOne);
                    }
                    if (phoneTwo != null) {
                        mPhoneTwo.setText(phoneTwo);
                    }
                    if (streetName != null) {
                        mStreetName.setText(streetName);
                    }
                    if (postalCode != null) {
                        mPostalCode.setText(postalCode);
                    }
                    if (gender ==true) {
                        mMale.setChecked(true);
                    } else {
                        mFemale.setChecked(true);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(UserProfile.this);
                            break;
                        case 204:
                            Toasts.notFound(UserProfile.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UserProfile.this);
                            Intent gotoLogin = new Intent(UserProfile.this, UserLogin.class);
                            startActivity(gotoLogin);
                            finish();
                            break;
                        case 500:
                            Toasts.serverError(UserProfile.this);
                            break;
                        default:
                            Toasts.defaultError(UserProfile.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<UserProfileModel> call, Throwable t) {
                Log.e("Userfaile", "" + t.toString());
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(UserProfile.this);
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_user_update:
                validation();
                break;
        }
    }
}
