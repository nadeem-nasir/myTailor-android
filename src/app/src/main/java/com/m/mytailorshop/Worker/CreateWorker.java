package com.m.mytailorshop.Worker;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.Spinner;

import com.google.android.gms.common.internal.GmsLogger;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.Rest.RetrofitClient;
import com.m.mytailorshop.SignUp.CountryListMod;
import com.m.mytailorshop.SignUp.Results;
import com.m.mytailorshop.SignUp.SignUp;
import com.m.mytailorshop.SignUp.SpinnerPojo;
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


public class CreateWorker extends Fragment implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    EditText mFirstName, mLastName, mEmail, mPassword, mPhoneOne, mPhoneTwo, mCountryName;
    Button mSave;
    ProgressBar mProgressBar;
    RadioButton mTailor, mUser;
    Spinner mSpinner;
    APIService mApiService;
    String firstName, lastName, email, password, phoneOne, phoneTwo, countryName;
    int countryId, userType;
    ArrayList<Integer> countriesIds = new ArrayList<>();
    SpinnerPojo spinnerPojo;
    List<Results> results;
    ArrayList<String> countriesNameLists = new ArrayList<>();


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_create_worker, container, false);
        mFirstName = (EditText) view.findViewById(R.id.et_worker_first_name);
        mLastName = (EditText) view.findViewById(R.id.et_worker_last_name);
        mEmail = (EditText) view.findViewById(R.id.et_worker_email);
        mPassword = (EditText) view.findViewById(R.id.et_worker_password);
        mPhoneOne = (EditText) view.findViewById(R.id.et_worker_phone_one);
        mPhoneTwo = (EditText) view.findViewById(R.id.et_worker_phone_two);
        mCountryName = (EditText) view.findViewById(R.id.et_worker_country_name);
        mTailor = (RadioButton) view.findViewById(R.id.rb_worker_tailor);
        mUser = (RadioButton) view.findViewById(R.id.rb_worker_user);
        mSpinner = (Spinner) view.findViewById(R.id.sp_worker_country_name);
        mSpinner.setOnItemSelectedListener(this);
        mSave = (Button) view.findViewById(R.id.btn_save);
        mSave.setOnClickListener(this);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        makeCountryRequest();
        return view;
    }

    //testing that tailor or user
    public void userTypes() {
        if (mTailor.isChecked()) {
            userType = 3;
            Log.e("tailor", "" + userType);
        } else {
            userType = 5;
            Log.e("user", "" + userType);
        }
    }

    //getting text from views and checking for empty
    public void validation() {
        firstName = mFirstName.getText().toString().trim();
        lastName = mLastName.getText().toString().trim();
        email = mEmail.getText().toString().trim();
        password = mPassword.getText().toString().trim();
        phoneOne = mPhoneOne.getText().toString().trim();
        phoneTwo = mPhoneTwo.getText().toString().trim();
        countryName = mCountryName.getText().toString().trim();
        if (firstName.length() == 0) {
            mFirstName.setError(GlobalVariable.error_validation);
        } else if (lastName.length() == 0) {
            mLastName.setError(GlobalVariable.error_validation);
        } else if (email.length() == 0) {
            mEmail.setError(GlobalVariable.error_validation);
        } else if (password.length() == 0) {
            mPassword.setError(GlobalVariable.error_validation);
        } else if (phoneOne.length() == 0) {
            mPhoneOne.setError(GlobalVariable.error_validation);
        } else if (countryName.length() == 0) {
            mCountryName.setError(GlobalVariable.error_validation);
        } else {
            userTypes();
            makeRequestForWorker();

        }

    }

    //null values on views
    public void reset() {
        mFirstName.setText("");
        mLastName.setText("");
        mEmail.setText("");
        mPassword.setText("");
        mPhoneOne.setText("");
        mPhoneTwo.setText("");
        mCountryName.setText("");
    }

    //creating new worker
    private void makeRequestForWorker() {
        mProgressBar.setVisibility(View.VISIBLE);
        NewWorkerModel newWorker = new NewWorkerModel();
        newWorker.setUserType(userType);
        newWorker.setFirstname(firstName);
        newWorker.setLastname(lastName);
        newWorker.setEmail(email);
        newWorker.setPassword(password);
        newWorker.setMobile(phoneOne);
        newWorker.setMobile2(phoneTwo);
        newWorker.setCountryId(countryId);

        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<NewWorkerModel> createWorker = mApiService.newWorker(newWorker);
        createWorker.enqueue(new Callback<NewWorkerModel>() {
            @Override
            public void onResponse(Call<NewWorkerModel> call, Response<NewWorkerModel> response) {
                Log.e("success", "" + response.code());
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 201) {
                    Toasts.successToast(getContext());
                    reset();
                } else {
                    switch (response.code()) {
                        //not valid email
                        case 400:
                            try {
                                JSONObject workerError = new JSONObject(response.errorBody().string());
                                Toasts.toast(getContext(), workerError.getString("email"));

                            } catch (JSONException e) {
                                e.printStackTrace();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            break;
                        case 404:
                            Toasts.notFound(getContext());
                            break;
                        case 204:
                            Toasts.notFound(getContext());
                            break;
                        case 401:
                            Toasts.unAuthorized(getContext());
                            Intent gotoLogin = new Intent(getActivity(), UserLogin.class);
                            startActivity(gotoLogin);
                            getActivity().finish();
                            break;
                        // if password length is not correct
                        case 500:
                            try {
                                JSONArray pass = new JSONArray(response.errorBody().string());
                                for (int i = 0; i < pass.length(); i++) {
                                    JSONObject passError = pass.getJSONObject(i);
                                    Toasts.toast(getContext(), passError.getString("description").toString());
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<NewWorkerModel> call, Throwable t) {
                Log.e("fail", "" + t.toString());
                mProgressBar.setVisibility(View.GONE);
            }
        });

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_save:
                validation();
                break;
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        mCountryName.setError(null);
        countryId = results.get(position).getCountryId();
        countryName = results.get(position).getName();
        mCountryName.setText(countryName);
        Log.e("id", "" + countryId);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public void makeCountryRequest() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        final Call<CountryListMod> countryList = mApiService.getCountryList(1, 200);
        countryList.enqueue(new Callback<CountryListMod>() {
            @Override
            public void onResponse(Call<CountryListMod> call, Response<CountryListMod> response) {
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    results = response.body().getResults();
                    for (int i = 0; i < results.size(); i++) {

                        countryId = results.get(i).getCountryId();
                        String countriesName = results.get(i).getName();
                        countriesIds.add(countryId);
                        countriesNameLists.add(countriesName);
                    }
                    setAdapter(countriesNameLists);
                }
            }

            @Override
            public void onFailure(Call<CountryListMod> call, Throwable t) {
                Log.e("failure", "" + t.toString());
                Toasts.failureToast(getContext());
            }
        });
    }

    public void setAdapter(ArrayList<String> countryList) {
        ArrayAdapter<String> adp1 = new ArrayAdapter<>(getContext(),
                R.layout.spinner_layout, countryList);
        mSpinner.setAdapter(adp1);
    }
}
