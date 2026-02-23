package com.m.mytailorshop.Order;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.Fragment;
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
import android.widget.Toast;

import com.m.mytailorshop.ClickListeners.Measurement;
import com.m.mytailorshop.ClickListeners.MeasurementValues;
import com.m.mytailorshop.ClickListeners.Menus;
import com.m.mytailorshop.ClickListeners.UpdateMeasurement;
import com.m.mytailorshop.Customer.CustomerFrag;
import com.m.mytailorshop.Customer.CustomerNameAdb;
import com.m.mytailorshop.Login.UserLogin;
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


public class OrderFrag extends Fragment implements View.OnClickListener,
        ClickListener, Menus, Measurement, MeasurementValues {
    APIService mApiService;
    EditText mSearch;
    RecyclerView mRecylerView;
    FloatingActionButton mNewOrder;
    ProgressBar mProgressbar;
    OrderNameAdb orderNameAdb;
    String search = "";
    int orderId;
    Button mBtnSearch;
    Dialog dialog = null, measuremnetDialog;
    //scrolling gredients
    boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalRecords, currentPage = 10, pageNumber = 1, count = 0;
    List<OrderInfoModel> myOrder = new ArrayList<>();

    LinearLayoutManager mLayoutManager;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_order, container, false);
        mSearch = (EditText) view.findViewById(R.id.et_search);
        mSearch.setHint("First,last name or phone number");
        mBtnSearch = (Button) view.findViewById(R.id.btn_search);
        mBtnSearch.setOnClickListener(this);
        mNewOrder = (FloatingActionButton) view.findViewById(R.id.fab_order);
        mNewOrder.setOnClickListener(this);
        mProgressbar = (ProgressBar) view.findViewById(R.id.progressbar);
        mRecylerView = (RecyclerView) view.findViewById(R.id.rv_order);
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
//                Log.e("currentInSearch", "" + currentItems);
                totalItems = mLayoutManager.getItemCount();
                Log.e("total", "" + totalItems);
                scrolledOutItems = mLayoutManager.findFirstVisibleItemPosition();
//                Log.e("currentInSearch", "" + scrolledOutItems);
                if (totalRecords == totalItems) {
                    isScrolling = false;
                } else {
                    if (isScrolling && (currentItems + scrolledOutItems == totalItems)) {
                        isScrolling = false;
                        makeOrderInfoRequest(search);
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
                        myOrder.clear();
                        pageNumber = 1;
                        count = 0;
                        makeOrderInfoRequest(search);
                    } else {
                        pageNumber = 1;
                        count = 0;
                        makeOrderInfoRequest(search);
                    }
                    return true;
                }
                return false;
            }
        });

        makeOrderInfoRequest(search);
        return view;
    }


    @Override
    public void onPause() {
        super.onPause();
        pageNumber = 1;
        count = 0;

    }

    private void makeOrderInfoRequest(String search) {
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        final retrofit2.Call<OrderListNameModel> orderDetails = mApiService.ordersNameSearch(pageNumber, currentPage, search);
        orderDetails.enqueue(new Callback<OrderListNameModel>() {
            @Override
            public void onResponse(retrofit2.Call<OrderListNameModel> call, Response<OrderListNameModel> response) {
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    myOrder = response.body().getResults();
                    if (count == 0) {
                        orderNameAdb = new OrderNameAdb(myOrder, getContext(),
                                OrderFrag.this, OrderFrag.this, OrderFrag.this);
                        mRecylerView.setAdapter(orderNameAdb);
                        orderNameAdb.notifyDataSetChanged();
                        count++;
                        pageNumber++;
                        mSearch.setText("");

                    } else {
                        if (myOrder != null) {
                            orderNameAdb.addOrder(myOrder);
                            orderNameAdb.notifyDataSetChanged();
                            pageNumber++;
                            mSearch.setText("");
                        }
                    }
                    totalRecords = response.body().getPaginifo().getTotalRecords();
                    Log.e("records", "all record " + totalRecords);
                } else {
                    switch (response.code()) {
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

                    }
                }
                Log.e("success", "" + response.code());
            }

            @Override
            public void onFailure(retrofit2.Call<OrderListNameModel> call, Throwable t) {
                mProgressbar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
                Log.e("success", "" + t.toString());
            }
        });
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.fab_order:
                Toasts.successToast(getContext());
                break;
            case R.id.dialog_cancel:
                dialog.dismiss();
                break;
            case R.id.btn_dialog_cancel:
                measuremnetDialog.dismiss();
                break;
            case R.id.btn_search:
                search = mSearch.getText().toString().trim();
                //searching values in edit text
                if (search.length() != 0) {
                    myOrder.clear();
                    pageNumber = 1;
                    count = 0;
                    makeOrderInfoRequest(search);
                } else {
                    //making request for loading all records
                    myOrder.clear();
                    pageNumber = 1;
                    count = 0;
                    makeOrderInfoRequest(search);
                }
                break;
        }
    }

    @Override
    public void ItemClick(final int position, int id) {
        orderId = id;
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<Void> deleteRequest = mApiService.deleteOrder(orderId);
        deleteRequest.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 204) {
                    Toasts.deleteToast(getContext());
                    pageNumber = 1;
                    count = 0;
                    makeOrderInfoRequest(search);
                } else {
                    switch (response.code()) {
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
                Log.e("deleteSuccess", "" + response.code());

            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mProgressbar.setVisibility(View.GONE);
                Log.e("deletedfailure", "" + t.toString());
                Toasts.failureToast(getContext());

            }
        });

    }


    @Override
    public void menuItems(int position, final int id, final String phoneNumber) {
        dialog = new Dialog(getContext());
        dialog.setContentView(R.layout.my_order_list_operations);
        dialog.setTitle(Html.fromHtml("<font color='#FFFFFF'>Order </font>"));
        dialog.getWindow().setBackgroundDrawableResource(R.color.bottomBlue);
        TextView mMarkClose = (TextView) dialog.findViewById(R.id.dialog_mark_close);
        TextView mMarkComplete = (TextView) dialog.findViewById(R.id.dialog_order_completed);
        TextView mSendSms = (TextView) dialog.findViewById(R.id.dialog_sms);
        TextView mDialogCancel = (TextView) dialog.findViewById(R.id.dialog_cancel);
        mMarkClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
                mProgressbar.setVisibility(View.VISIBLE);
                Call<Void> closeOrderRequest = mApiService.closeOrder(id, 4);
                closeOrderRequest.enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        if (response.code() == 200) {
                            mProgressbar.setVisibility(View.GONE);
                            Toasts.toast(getContext(),
                                    GlobalVariable.message_done);
                            dialog.dismiss();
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
                        Log.e("dialogsuccess", "" + response.code());
                    }

                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        mProgressbar.setVisibility(View.GONE);
                        Toasts.failureToast(getContext());
                        Log.e("dialogsuccess", "" + t.toString());
                    }
                });
            }
        });
        mMarkComplete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
                mProgressbar.setVisibility(View.VISIBLE);
                Call<Void> closeOrderRequest = mApiService.closeOrder(id, 3);
                closeOrderRequest.enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        if (response.code() == 200) {
                            mProgressbar.setVisibility(View.GONE);
                            Toasts.toast(getContext(),
                                    "Done");
                            dialog.dismiss();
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
                        Log.e("dialogsuccess", "" + response.code());
                    }

                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        mProgressbar.setVisibility(View.GONE);
                        Toasts.failureToast(getContext());
                        Log.e("dialogsuccess", "" + t.toString());
                    }
                });
            }
        });

        mSendSms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                Log.i("Send SMS", "");
                int currentapiVersion = android.os.Build.VERSION.SDK_INT;
                if (currentapiVersion == Build.VERSION_CODES.M) {
                    Intent smsIntent = new Intent(Intent.ACTION_VIEW);
                    smsIntent.setData(Uri.parse("smsto:"));
//                                smsIntent.setType("vnd.android-dir/mms-sms");
                    if (phoneNumber != null) {
                        smsIntent.putExtra("address", new String(phoneNumber));
                    } else {
                        smsIntent.putExtra("address", new String(""));
                    }
                    smsIntent.putExtra("sms_body", "");

                    try {
                        v.getContext().startActivity(smsIntent);
                        Log.i("Finished sending SMS...", "");
                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(v.getContext(),
                                "SMS faild, please try again later.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Intent smsIntent = new Intent(Intent.ACTION_VIEW);
                    smsIntent.setData(Uri.parse("smsto:"));
                    smsIntent.setType("vnd.android-dir/mms-sms");
                    if (phoneNumber != null) {
                        smsIntent.putExtra("address", new String(phoneNumber));
                    } else {
                        smsIntent.putExtra("address", new String());
                    }
                    smsIntent.putExtra("sms_body", "");

                    try {
                        v.getContext().startActivity(smsIntent);
                        Log.i("Finished sending SMS...", "");
                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(v.getContext(),
                                "SMS faild, please try again later.", Toast.LENGTH_SHORT).show();
                    }
                }
//                            Toast.makeText(v.getContext(), "clicked", Toast.LENGTH_LONG).show();
            }
        });
        mDialogCancel.setOnClickListener(this);
        dialog.show();
    }

    @Override
    public void measurementId(int id, int measurmentId) {
//        Toasts.toast(getContext(), "order id" + id);
    }


    @Override
    public void measurement(ArrayList<OrderTailorOrderMeasurementInfo> orderMeasurement) {

    }
}
