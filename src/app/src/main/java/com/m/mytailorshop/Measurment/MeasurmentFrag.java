package com.m.mytailorshop.Measurment;

import android.app.Dialog;
import android.content.Intent;
import android.icu.text.UnicodeSetSpanner;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.Menus;
import com.m.mytailorshop.ClickListeners.UpdateProduct;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.Product.ProductFrag;
import com.m.mytailorshop.Product.ProductNameAdb;
import com.m.mytailorshop.Product.Products;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.ClickListener;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class MeasurmentFrag extends Fragment implements View.OnClickListener,
        ClickListener, Menus {

    APIService mApiService;
    RecyclerView mRecylerView;
    FloatingActionButton mNewMeasurement;
    ProgressBar mProgressBar, mDialogProgressBar;
    EditText mSearch, mDialogMeasurementName;
    Button mDialogSave;
    String search = "", measurementName;
    MeasurementTypeAdb measurementAdb;
    Dialog measurementDialog;
    int measurentId, count;
    TextView mProductName;
    Button mBtnSearch;
    //scrolling gredients
    private boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalPages, currentPage = 10, pageNumber = 1;
    LinearLayoutManager mLayoutManager;
    //end of scrolling
    List<MeasurementName> myMeasurement = new ArrayList();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    //setting initial values when user come again
    @Override
    public void onPause() {
        super.onPause();
        pageNumber = 1;
        count = 0;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_measurment, container, false);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        mNewMeasurement = (FloatingActionButton) view.findViewById(R.id.fab_measurement_product);
        mNewMeasurement.setOnClickListener(this);
        mSearch = (EditText) view.findViewById(R.id.et_search);
        mSearch.setHint("Search measurement");
        mBtnSearch = (Button) view.findViewById(R.id.btn_search);
        mBtnSearch.setOnClickListener(this);
        mRecylerView = (RecyclerView) view.findViewById(R.id.rv_measurement);
        mLayoutManager = new LinearLayoutManager(getActivity());
        mRecylerView.setLayoutManager(mLayoutManager);
        mLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        mRecylerView.setItemAnimator(new DefaultItemAnimator());

        mRecylerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
                    isScrolling = true;
                }
            }

            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                currentItems = mLayoutManager.getChildCount();
                totalItems = mLayoutManager.getItemCount();
                scrolledOutItems = mLayoutManager.findFirstVisibleItemPosition();

                if (totalPages == totalItems) {
                    isScrolling = false;
                } else {
                    if (isScrolling && (currentItems + scrolledOutItems == totalItems)) {
                        isScrolling = false;
                        mProgressBar.setVisibility(View.GONE);
                        makeMeasurementTypeRequest(search);
                    }
                }
            }
        });

        //searching on keyboard events
        mSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    search = mSearch.getText().toString().trim();
                    if (search.length() != 0) {
                        myMeasurement.clear();
                        pageNumber = 1;
                        count = 0;
                        makeMeasurementTypeRequest(search);
                    } else {
                        pageNumber = 1;
                        count = 0;
                        makeMeasurementTypeRequest(search);
                    }
                    return true;
                }
                return false;
            }
        });


        makeMeasurementTypeRequest(search);
        return view;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.fab_measurement_product:
                loadFrag(new CreateNewMeasurement());
//                Toasts.toast(getContext(), "Add new fragment");
                break;
            case R.id.btn_update_product:
                validation();
                break;
            case R.id.btn_search:
                search = mSearch.getText().toString().trim();
                //searching values in edit text
                if (search.length() != 0) {
                    myMeasurement.clear();
                    pageNumber = 1;
                    count = 0;
                    makeMeasurementTypeRequest(search);
                } else {
                    //making request for loading all records
                    myMeasurement.clear();
                    pageNumber = 1;
                    count = 0;
                    makeMeasurementTypeRequest(
                            search);
                }
                break;
        }

    }

    //records from server and showing them on recylerview
    private void makeMeasurementTypeRequest(String search) {
        mProgressBar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<MeasurementModel> namesofMeasurement = mApiService.searchOfMeasurement(pageNumber, currentPage, search);
        namesofMeasurement.enqueue(new Callback<MeasurementModel>() {
            @Override
            public void onResponse(Call<MeasurementModel> call, Response<MeasurementModel> response) {
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    myMeasurement = response.body().getResults();
                    if (count == 0) {
                        measurementAdb = new MeasurementTypeAdb(myMeasurement, getContext(), MeasurmentFrag.this, MeasurmentFrag.this);
                        mRecylerView.setAdapter(measurementAdb);
                        measurementAdb.notifyDataSetChanged();
                        pageNumber++;
                        count++;
                        mSearch.setText("");
                        Log.e("my", "" + myMeasurement.size());
                    } else {
                        if (myMeasurement != null) {
                            measurementAdb.addMeasurement(myMeasurement);
                            measurementAdb.notifyDataSetChanged();
                            pageNumber++;
                            mSearch.setText("");
                        }
                        if (myMeasurement.size() == 0) {
                            Toasts.notFound(getContext());
                        }
                    }
                    totalPages = response.body().getPagingInfo().getTotalRecords();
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
                Log.e("success", "" + response.code());
            }


            @Override
            public void onFailure(Call<MeasurementModel> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                Log.e("fail", "" + t.toString());
                Toasts.failureToast(getContext());
            }
        });

    }

    //deleting records
    @Override
    public void ItemClick(final int position, int id) {
        mProgressBar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<Void> deleteMeasurement = mApiService.deleteMeasurement(id);
        deleteMeasurement.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.e("deleteSuccess", "" + response.code());
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 204) {
                    Toasts.deleteToast(getContext());
                    pageNumber = 1;
                    count = 0;
                    makeMeasurementTypeRequest(search);


                } else {
                    switch (response.code()) {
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
                            Toasts.toast(getContext(), GlobalVariable.error_deleting);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                Log.e("deletefail", "" + t.toString());
            }
        });

    }

    //receiving values from its adapter for setting views when updating
    @Override
    public void menuItems(int position, int id, String phoneNumber) {
        measurentId = id;
        measurementDialog = new Dialog(getContext());
        measurementDialog.setTitle(Html.fromHtml("<font color='#FFFFFF'>Update measurement</font>"));
        measurementDialog.getWindow().setBackgroundDrawableResource(R.color.bottomBlue);
        measurementDialog.setContentView(R.layout.fragment_new_product2);
        mDialogMeasurementName = (EditText) measurementDialog.findViewById(R.id.et_update_product_name);
        if (phoneNumber != null) {
            mDialogMeasurementName.setText(phoneNumber);
        }
        mProductName = (TextView) measurementDialog.findViewById(R.id.tv_product_name);
        mProductName.setText("Update measurement");
        mDialogSave = (Button) measurementDialog.findViewById(R.id.btn_update_product);
        mDialogSave.setOnClickListener(this);
        mDialogProgressBar = (ProgressBar) measurementDialog.findViewById(R.id.progressbar);
        measurementDialog.show();
    }
    //dialog validation for empty values
    public void validation() {
        measurementName = mDialogMeasurementName.getText().toString().trim();
        if (measurementName.length() == 0) {
            mDialogMeasurementName.setError(GlobalVariable.error_validation);
        } else {
            pageNumber = 1;
            count = 0;
            makeUpdateMeasurementRequest();
        }
    }
    //updating records on server
    public void makeUpdateMeasurementRequest() {
        mDialogProgressBar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        NewMeasurementModel measurement = new NewMeasurementModel();
        measurement.setMeasurementTypeId(measurentId);
        measurement.setMeasurementTypeName(measurementName);
        Call<Void> updateMeasurement = mApiService.updateMeasurement(measurement);
        updateMeasurement.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.e("dialogSuccess", "" + response.code());
                mDialogProgressBar.setVisibility(View.GONE);
                if (response.code() == 200) {
                    makeMeasurementTypeRequest(search);
                    mDialogMeasurementName.setText("");
                    Toasts.updateToast(getContext());
                    measurementDialog.dismiss();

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
                Log.e("dialogFailure", "" + t.toString());
                mDialogProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });


    }
    public void loadFrag(Fragment fragment) {

        FragmentManager fg = getFragmentManager();
        FragmentTransaction ft = fg.beginTransaction();
        ft.replace(R.id.f_container, fragment);
        ft.addToBackStack(null);
        ft.commit();

    }

}
