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

import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class UpdateCustomerFrag extends Fragment implements View.OnClickListener {

    EditText mFirstName, mLastName, mPhoneNumber;
    Button mSave;
    ProgressBar mProgressbar;
    String firstName, lastName, phoneNumber;
    int customerId, tailorId;
    Bundle bundle;
    APIService mAPiService;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        bundle = getArguments();
        View view = inflater.inflate(R.layout.fragment_update_customer, container, false);
        mFirstName = (EditText) view.findViewById(R.id.et_update_customer_first_name);
        mLastName = (EditText) view.findViewById(R.id.et_update_customer_second_name);
        mPhoneNumber = (EditText) view.findViewById(R.id.et_update_customer_phone_number);
        mProgressbar = (ProgressBar) view.findViewById(R.id.progressbar);
        mSave = (Button) view.findViewById(R.id.btn_update__customer_save);
        mSave.setOnClickListener(this);
        if (bundle != null) {
//            values from customerFrag
            customerId = bundle.getInt("customerId");
            firstName = bundle.getString("firstName");
            lastName = bundle.getString("lastName");
            phoneNumber = bundle.getString("phoneNumber");
            tailorId = bundle.getInt("tailorId");
//            setting values on views which are coming from customerFrag
            mFirstName.setText(firstName);
            mLastName.setText(lastName);
            mPhoneNumber.setText(phoneNumber);

        }
        return view;
    }
//getting values from views and check empty values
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
            makeUpdateRequest();
        }
    }
//null text on views
    public void reset() {
        mFirstName.setText("");
        mLastName.setText("");
        mPhoneNumber.setText("");
    }
//request to server to update that particular value
    private void makeUpdateRequest() {
        mAPiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        mProgressbar.setVisibility(View.VISIBLE);
        NewCustomerMod customer = new NewCustomerMod();
        customer.setCustomerId(customerId);
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setPhoneNumber(phoneNumber);
        customer.setTailorIdentityUserId(tailorId);
        Call<Void> updateCustomer = mAPiService.updateCustomer(customer);
        updateCustomer.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.e("success", "" + response.code());
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 200) {
                    Toasts.updateToast(getContext());
                    reset();
                } else {
                    switch (response.code()) {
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
            public void onFailure(Call<Void> call, Throwable t) {
                mProgressbar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
                Log.e("fail", "" + t.toString());

            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_update__customer_save:
                validation();
                break;
        }
    }
}
