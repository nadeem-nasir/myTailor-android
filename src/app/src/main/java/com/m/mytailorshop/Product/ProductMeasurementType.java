package com.m.mytailorshop.Product;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;

import com.google.android.gms.common.api.Api;
import com.m.mytailorshop.ClickListeners.Tests1;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ProductMeasurementType extends Fragment implements Tests1, View.OnClickListener {

    ProgressBar mProgressbar;
    RecyclerView mRecylerView;
    APIService mApiService;
    MeasurementTypeAdb adapter;
    int productId, tailorId;
    Bundle bundle;
    Button mBtnSave;
    ArrayList<MeasuremntInterfaceModel> check = new ArrayList<>();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_product_measurement_type, container, false);
        mRecylerView = (RecyclerView) view.findViewById(R.id.rv_product_measurement_type);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getActivity());
        mRecylerView.setLayoutManager(layoutManager);
        mProgressbar = (ProgressBar) view.findViewById(R.id.progressbar);
        mBtnSave = (Button) view.findViewById(R.id.btn_measurement_save);
        mBtnSave.setVisibility(View.GONE);
        mBtnSave.setOnClickListener(this);
        bundle = getArguments();
        if (bundle != null) {
            productId = bundle.getInt("productId");
            tailorId = bundle.getInt("measurementId");
            Log.e("reached", "" + tailorId);
            makeMeasurementTypeRequest();

        } else {
            Toasts.toast(getContext(), "Unable to fetch data");
        }
        if (tailorId == 0) {
            mBtnSave.setVisibility(View.GONE);
        } else {
            mBtnSave.setVisibility(View.VISIBLE);
        }
        return view;
    }

    public void makeMeasurementTypeRequest() {
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<MainMeasuremntType> callMeasurementType = mApiService.measurementType(productId);
        callMeasurementType.enqueue(new Callback<MainMeasuremntType>() {
            @Override
            public void onResponse(Call<MainMeasuremntType> call, Response<MainMeasuremntType> response) {
                Log.e("success", "" + response.code());
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    adapter = new MeasurementTypeAdb(response.body(), getContext(), ProductMeasurementType.this);
                    mRecylerView.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    if (response.body().getResults().size() == 0) {
                        Toasts.notFound(getContext());
                    }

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
            public void onFailure(Call<MainMeasuremntType> call, Throwable t) {
                mProgressbar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
                Log.e("fail", "" + t.toString());
            }
        });

    }

    public void productWithMeasurement() {
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<ResponseBody> saveMeasurement = mApiService.measurementTypes(check);
        saveMeasurement.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 201) {
                    Toasts.successToast(getContext());
                    Log.e("success", "" + response.code());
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
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toasts.failureToast(getContext());
                mProgressbar.setVisibility(View.GONE);
                Log.e("failure", "" + t.toString());
            }
        });

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_measurement_save:
                productWithMeasurement();
                break;
        }
    }


    @Override
    public void test(ArrayList<MeasuremntInterfaceModel> value) {
        if (value != null) {
            check = value;
        }
        Log.e("ListSize", "" + check.size());
    }
}
