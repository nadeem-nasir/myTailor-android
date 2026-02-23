package com.m.mytailorshop.Customer;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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


public class NewCustomer extends Fragment implements View.OnClickListener {

    RadioButton mFemale, mMale;
    EditText mFirstName, mLastName, mPhoneNumber;
    Button mBtnSave;
    ProgressBar mProgressBar;
    String firstName, lastName, phoneNumber;
    int gender;
    APIService mApiService;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_new_customer, container, false);
        mFemale = (RadioButton) view.findViewById(R.id.rb_customer_female);
        mMale = (RadioButton) view.findViewById(R.id.rb_customer_male);
        mFirstName = (EditText) view.findViewById(R.id.et_customer_first_name);
        mLastName = (EditText) view.findViewById(R.id.et_customer_second_name);
        mPhoneNumber = (EditText) view.findViewById(R.id.et_customer_phone_number);
        mBtnSave = (Button) view.findViewById(R.id.btn_add_customer);
        mBtnSave.setOnClickListener(this);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        return view;
    }

    //values from views and empty view check
    public void validation() {
        firstName = mFirstName.getText().toString().trim();
        lastName = mLastName.getText().toString().trim();
        phoneNumber = mPhoneNumber.getText().toString().trim();
        if (firstName.length() == 0) {
            mFirstName.setError(GlobalVariable.error_validation);
        } else if (lastName.length() == 0) {
            mLastName.setError(GlobalVariable.error_validation);
        } else if (phoneNumber.length() == 0) {
            mPhoneNumber.setError(GlobalVariable.error_validation);
        } else {
            genderValues();
            makeNewCustomerRequest();
        }
    }

    //for male or female
    public void genderValues() {
        if (mMale.isChecked()) {
            gender = 1;
            Log.e("male", "" + gender);
        } else {
            gender = 2;
            Log.e("female", "" + gender);
        }

    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_add_customer:
                validation();
                break;
        }
    }

    //creating new customer adding to database server
    public void makeNewCustomerRequest() {
        mProgressBar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);

        NewCustomerMod customerMod = new NewCustomerMod();
        customerMod.setCustomerId(0);
        customerMod.setFirstName(firstName);
        customerMod.setLastName(lastName);
        customerMod.setPhoneNumber(phoneNumber);
        customerMod.setCustomerType(gender);
        customerMod.setTailorIdentityUserId(0);

        Call<NewCustomerMod> addCustomer = mApiService.newCustomer(customerMod);
        addCustomer.enqueue(new Callback<NewCustomerMod>() {
            @Override
            public void onResponse(Call<NewCustomerMod> call, Response<NewCustomerMod> response) {
                Log.e("success", "" + response.code());
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 201) {
                    Toasts.successToast(getContext());
                    reset();
                } else {
                    switch (response.code()) {
                        case 204:
                            Toasts.notFound(getContext());
                            break;
                        case 404:
                            Toasts.notFound(getContext());
                            break;
                        case 401:
                            Toasts.unAuthorized(getContext());
                            Intent gotoLogin = new Intent(getActivity(), UserLogin.class);
                            startActivity(gotoLogin);
                            getActivity().finish();
                            break;
                        case 500:
                            Toasts.serverError(getContext());
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<NewCustomerMod> call, Throwable t) {
                Log.e("failure", "" + t.toString());
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });


    }

    //empty text on edittext
    public void reset() {
        mFirstName.setText("");
        mLastName.setText("");
        mPhoneNumber.setText("");

    }
}
