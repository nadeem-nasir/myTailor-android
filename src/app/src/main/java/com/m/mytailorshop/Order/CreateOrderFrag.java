package com.m.mytailorshop.Order;

import android.app.DatePickerDialog;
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
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ProgressBar;

import com.m.mytailorshop.ClickListeners.TailorOrder;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class CreateOrderFrag extends Fragment implements View.OnClickListener, TailorOrder {

    Bundle bundle;
    int customerId, productId, measurementSize;
    RecyclerView mRecylerView;
    APIService mApiService;
    CreateOrderAdb adapter;
    ProgressBar mProgressbar;
    EditText mRemarks, mDate;
    String remarks, date;
    Button saveOrder;
    ArrayList<ProductMeasurement> actualOrder = new ArrayList<>();


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        bundle = getArguments();
        if (bundle != null) {
            customerId = bundle.getInt("customerId");
            productId = bundle.getInt("productId");
            Log.e("all ids go on", "" + customerId + " " + productId);
        }
        View view = inflater.inflate(R.layout.fragment_create_order, container, false);
        mRecylerView = (RecyclerView) view.findViewById(R.id.rv_product_measurement);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getActivity());
        mRecylerView.setLayoutManager(layoutManager);
        mProgressbar = (ProgressBar) view.findViewById(R.id.progressbar);
        mRemarks = (EditText) view.findViewById(R.id.et_order_remarks);
        mDate = (EditText) view.findViewById(R.id.et_order_delievery_date);
        mDate.setOnClickListener(this);
        saveOrder = (Button) view.findViewById(R.id.btn_save_order);
        saveOrder.setVisibility(View.GONE);
        saveOrder.setOnClickListener(this);
        makeProductMeasurementType();

        return view;
    }

    public void validation() {
        remarks = mRemarks.getText().toString().trim();
        date = mDate.getText().toString().trim();
        if (remarks.length() == 0) {
            mRemarks.setError(GlobalVariable.error_validation);
        } else if (date.length() == 0) {
            mDate.setError(GlobalVariable.error_validation);
        } else {
            saveOrderRequest();
        }
    }

    private void saveOrderRequest() {
        mProgressbar.setVisibility(View.VISIBLE);
        TailorOrderCreateViewModel tailorOrder = new TailorOrderCreateViewModel();

        tailorOrder.setOrderId(0);
        tailorOrder.setTailorIdentityUserId(0);
        tailorOrder.setCustomerId(customerId);
        tailorOrder.setOrderStatus(0);
        tailorOrder.setProductId(productId);
        tailorOrder.setRemarks(remarks);
        tailorOrder.setDeliveryDateTime(date);
        tailorOrder.setProductMeasurement(actualOrder);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        retrofit2.Call<ResponseBody> savingOrder = mApiService.saveOrder(tailorOrder, customerId);
        savingOrder.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 201) {
                    Toasts.successToast(getContext());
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
                mProgressbar.setVisibility(View.GONE);
                Log.e("successPost", "" + t.toString());
            }
        });

    }


    public void makeProductMeasurementType() {
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        retrofit2.Call<MainProductMain> allProducts = mApiService.measurementType(customerId, productId);
        allProducts.enqueue(new Callback<MainProductMain>() {
            @Override
            public void onResponse(retrofit2.Call<MainProductMain> call, Response<MainProductMain> response) {
//                Log.e("success", "" + response.code());
                Log.e("success", "" + response.code() + measurementSize);
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    actualOrder = (ArrayList<ProductMeasurement>) response.body().getProductMeasurement();

                    adapter = new CreateOrderAdb(actualOrder, getContext(), CreateOrderFrag.this);
                    mRecylerView.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    measurementSize = response.body().getProductMeasurement().size();
                    if (measurementSize != 0) {
                        saveOrder.setVisibility(View.VISIBLE);
                    } else {
                        Toasts.toast(getContext(), "No measurements");
                        saveOrder.setVisibility(View.GONE);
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
                            Toasts.toast(getContext(), "No measurements");
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
            }

            @Override
            public void onFailure(retrofit2.Call<MainProductMain> call, Throwable t) {
                Log.e("fail", "" + t.toString());
                mProgressbar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });


    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_save_order:
                validation();
                break;
            case R.id.et_order_delievery_date:
                final java.util.Calendar calendar2 = java.util.Calendar.getInstance();
                int yy2 = calendar2.get(java.util.Calendar.YEAR);
                int mm2 = calendar2.get(java.util.Calendar.MONTH);
                int dd2 = calendar2.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker2 = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mDate.setText(date);
                        mDate.clearFocus();
                        mDate.setError(null);
                        // tfDate.setText(date);
                    }
                }, yy2, mm2, dd2);
                datePicker2.show();
                break;
        }
    }


    @Override
    public void myTailorOrder(ArrayList<ProductMeasurement> tailerOrder) {
        if (tailerOrder != null) {
            actualOrder = tailerOrder;
        }
//        for (int i = 0; i < tailerOrder.size(); i++) {
//
//            Log.e("mySize", "" + tailerOrder.size() + "Values" + tailerOrder.get(i).getMeasurementTypeValue());
//
//        }
    }
}
