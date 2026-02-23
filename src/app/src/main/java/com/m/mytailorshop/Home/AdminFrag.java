package com.m.mytailorshop.Home;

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

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class AdminFrag extends Fragment implements View.OnClickListener {
    EditText mAdminEmail, mAdminMonths;
    Button mBtnSave;
    ProgressBar mProgressBar;
    String email, numberOfMonths;
    APIService mApiService;
    int converetedValues;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin, container, false);

        mAdminEmail = (EditText) view.findViewById(R.id.et_admin_email);
        mAdminMonths = (EditText) view.findViewById(R.id.et_admin_number_of_months);
        mBtnSave = (Button) view.findViewById(R.id.btn_save_admin);
        mBtnSave.setOnClickListener(this);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);

        return view;
    }

    public void validation() {
        email = mAdminEmail.getText().toString().trim();
        numberOfMonths = mAdminMonths.getText().toString().trim();
        if (email.length() == 0) {
            mAdminEmail.setError(GlobalVariable.error_validation);
        } else if (numberOfMonths.length() == 0) {
            mAdminMonths.setError(GlobalVariable.error_validation);
        } else {
            makeAdminRequest();
        }
    }

    private void clearViews() {
        mAdminEmail.setText("");
        mAdminMonths.setText("");
    }

    private void makeAdminRequest() {
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        AdminModel adminModel = new AdminModel();
        adminModel.setEmail(email);
        if (numberOfMonths.length() != 0) {
            converetedValues = Integer.valueOf(numberOfMonths);
        }
        adminModel.setNumberOfMonth(converetedValues);
        mProgressBar.setVisibility(View.VISIBLE);
        Call<ResponseBody> adminCall = mApiService.adminReq(adminModel);
        adminCall.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Log.e("adminSex", response.code() + "");
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 200) {
                    clearViews();
                    Toasts.successToast(getContext());
                } else {

                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(getContext());
                            break;
                        case 204:
                            Toasts.notFound(getContext());
                            break;
                        case 400:
                            Toasts.toast(getContext(), "Bad request");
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
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.e("fail", t.toString() + "");
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_save_admin:
                validation();
                break;
        }
    }
}
