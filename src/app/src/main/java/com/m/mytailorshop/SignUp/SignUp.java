package com.m.mytailorshop.SignUp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.app.AppCompatDelegate;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.Spinner;

import com.m.mytailorshop.Home.HomeMain;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.RetrofitClient;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SignUp extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener {

    //signUp views
    EditText mFirstName, mlastName, mEmail, mPhoneNumber, mSecondPhone, mPassword, mCfmPassword, mCountryName;
    Button mbtnSignUp;
    String firstName, lastName, email, phoneNumber, secondNumber, password, cfmPassword, countryName,
            accessToken, refreshToken, expireTime, grantType;
    LinearLayout mLinearLayout;
    Spinner mSpinner;
    ProgressBar mProgressBar;
    RadioButton mTailor, mUser;
    int userType = 0, countryIds;
    APIService mApiService;
    public static final String MyPREFERENCES = "MyPrefs";
    SharedPreferences sharedpreferences;

    ArrayList<SpinnerPojo> countryNameList = new ArrayList<SpinnerPojo>();
    ArrayList<Integer> countriesIds = new ArrayList<>();
    SpinnerPojo spinnerPojo;
    List<Results> results;
    ArrayList<String> countriesNameLists = new ArrayList<>();

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        ActionBar actionBar = getSupportActionBar();
//        actionBar.hide();
        setContentView(R.layout.activity_sign_up);
        sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        initilize();
        makeCountryRequest();
    }

    public void initilize() {
        mProgressBar = (ProgressBar) findViewById(R.id.progressbar);
        mFirstName = (EditText) findViewById(R.id.et_sign_up_first_name);
        mFirstName.setOnClickListener(this);
        mlastName = (EditText) findViewById(R.id.et_sign_up_last_name);
        mlastName.setOnClickListener(this);
        mEmail = (EditText) findViewById(R.id.et_sign_up_email);
        mEmail.setOnClickListener(this);
        mPhoneNumber = (EditText) findViewById(R.id.et_sign_up_phone_number);
        mPhoneNumber.setOnClickListener(this);
        mSecondPhone = (EditText) findViewById(R.id.et_sign_up_scd_phone);
        mSecondPhone.setOnClickListener(this);
        mPassword = (EditText) findViewById(R.id.et_sign_up_password);
        mPassword.setOnClickListener(this);
        mCfmPassword = (EditText) findViewById(R.id.et_sign_up_cfm_password);
        mCfmPassword.setOnClickListener(this);
        mbtnSignUp = (Button) findViewById(R.id.btn_signup);
        mbtnSignUp.setOnClickListener(this);
        mLinearLayout = (LinearLayout) findViewById(R.id.ll_goto_login);
        mLinearLayout.setOnClickListener(this);
        mCountryName = (EditText) findViewById(R.id.et_sign_up_country_name);
        mSpinner = (Spinner) findViewById(R.id.sp_country_list);
        mSpinner.setOnItemSelectedListener(this);
        mTailor = (RadioButton) findViewById(R.id.rb_tailor);
        mUser = (RadioButton) findViewById(R.id.rb_user);
    }

    public void userType() {
        if (mTailor.isChecked()) {
            userType = 3;
            Log.e("tailor", "" + userType);
        } else {
            userType = 5;
            Log.e("user", "" + userType);
        }
    }

    public void resetText() {
        mFirstName.setText("");
        mlastName.setText("");
        mEmail.setText("");
        mPhoneNumber.setText("");
        mSecondPhone.setText("");
        mPassword.setText("");
        mCfmPassword.setText("");
    }

    public void validation() {
        firstName = mFirstName.getText().toString().trim();
        lastName = mlastName.getText().toString().trim();
        email = mEmail.getText().toString().trim();
        phoneNumber = mPhoneNumber.getText().toString().trim();
        secondNumber = mSecondPhone.getText().toString().trim();
        password = mPassword.getText().toString().trim();
        cfmPassword = mCfmPassword.getText().toString().trim();
        if (firstName.length() == 0) {
            mFirstName.setError(GlobalVariable.error_validation);
        } else if (lastName.length() == 0) {
            mlastName.setError(GlobalVariable.error_validation);
        } else if (email.length() == 0) {
            mEmail.setError(GlobalVariable.error_validation);
        } else if (phoneNumber.length() == 0) {
            mPhoneNumber.setError(GlobalVariable.error_validation);
        } else if (password.length() == 0) {
            mPassword.setError(GlobalVariable.error_validation);
        } else if (cfmPassword.length() == 0) {
            mCfmPassword.setError(GlobalVariable.error_validation);
        } else if (!cfmPassword.equals(password)) {
            mCfmPassword.setError(GlobalVariable.error_password_not_matched);
        } else if (countryName.length() == 0) {
            mCountryName.setError(GlobalVariable.error_validation);
        } else {
            // request
            makeSignUpRequest();

        }

    }


    @Override
    public void onClick(View v) {
        int viewIds = v.getId();
        switch (viewIds) {
            case R.id.et_sign_up_first_name:
                mFirstName.setFocusableInTouchMode(true);
                break;
            case R.id.et_sign_up_last_name:
                mlastName.setFocusableInTouchMode(true);
                break;
            case R.id.et_sign_up_email:
                mEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_sign_up_phone_number:
                mPhoneNumber.setFocusableInTouchMode(true);
                break;
            case R.id.et_sign_up_scd_phone:
                mSecondPhone.setFocusableInTouchMode(true);
                break;
            case R.id.et_sign_up_password:
                mPassword.setFocusableInTouchMode(true);
                break;
            case R.id.et_sign_up_cfm_password:
                mCfmPassword.setFocusableInTouchMode(true);
                break;
            case R.id.ll_goto_login:
                Intent gotoLogin = new Intent(SignUp.this, UserLogin.class);
                startActivity(gotoLogin);
                break;
            case R.id.btn_signup:
                userType();
                validation();

                break;

        }

    }

    public void makeSignUpRequest() {
        mProgressBar.setVisibility(View.VISIBLE);
        UserSignUpMod signUpMod = new UserSignUpMod();
        signUpMod.setUserType(userType);
        signUpMod.setFirstname(firstName);
        signUpMod.setLastname(lastName);
        signUpMod.setEmail(email);
        signUpMod.setMobile(phoneNumber);
        signUpMod.setMobile2(secondNumber);
        signUpMod.setPassword(password);
        signUpMod.setCountryId(countryIds);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        final Call<UserSignUpMod> register = mApiService.userRegisteration(signUpMod);
        register.enqueue(new Callback<UserSignUpMod>() {
            @Override
            public void onResponse(Call<UserSignUpMod> call, Response<UserSignUpMod> response) {
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 204) {
                    resetText();
                    Intent gotoHomeMain = new Intent(SignUp.this, UserLogin.class);
                    startActivity(gotoHomeMain);
                } else {


                    try {
                        mProgressBar.setVisibility(View.GONE);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        JSONObject myObj=new JSONObject(response.errorBody().string());

//error message from server
                        JSONArray errorMessage = myObj.getJSONArray("errors");
                        int errorMessageSize = errorMessage.length();
                        for (int i = 0; i < errorMessageSize; i++) {
                            JSONObject message = errorMessage.getJSONObject(i);
                            Toasts.toast(SignUp.this, message.getString("message").toString());
                        }
                    } catch (JSONException e) {
                        mProgressBar.setVisibility(View.GONE);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        e.printStackTrace();
                    } catch (IOException e) {
                        mProgressBar.setVisibility(View.GONE);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        e.printStackTrace();
                    }

                }

            }

            @Override
            public void onFailure(Call<UserSignUpMod> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(SignUp.this);
                Log.e("failure", "" + t.toString());
            }
        });
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        mCountryName.setError(null);
        countryIds = results.get(position).getCountryId();
        countryName = results.get(position).getName();
        mCountryName.setText(countryName);
        Log.e("id", "" + countryIds);


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public void makeCountryRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        final Call<CountryListMod> countryList = mApiService.getCountryList(1, 200);
        countryList.enqueue(new Callback<CountryListMod>() {
            @Override
            public void onResponse(Call<CountryListMod> call, Response<CountryListMod> response) {
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    results = response.body().getResults();
                    for (int i = 0; i < results.size(); i++) {
//                        countryNameList.add(new SpinnerPojo(((Products) (response.body().getResults().get(i))).getCountryId(),
//                                ((Products) (response.body().getResults().get(i))).getName()));


                        int id = results.get(i).getCountryId();
                        String countriesName = results.get(i).getName();
                        countriesIds.add(id);
                        countriesNameLists.add(countriesName);
                    }
                    setAdapter(countriesNameLists);
                }

            }

            @Override
            public void onFailure(Call<CountryListMod> call, Throwable t) {
                Log.e("failure", "" + t.toString());
                Toasts.failureToast(SignUp.this);
            }
        });


    }

    public void setAdapter(ArrayList<String> countryList) {
        ArrayAdapter<String> adp1 = new ArrayAdapter<>(this,
                android.R.layout.simple_expandable_list_item_1, countryList);
        mSpinner.setAdapter(adp1);
    }
}
