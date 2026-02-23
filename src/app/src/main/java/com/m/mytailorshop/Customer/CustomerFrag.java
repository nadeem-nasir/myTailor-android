package com.m.mytailorshop.Customer;

import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.Customer;
import com.m.mytailorshop.ClickListeners.UpdateCustomer;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.Product.ProductFrag;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.ClickListener;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class CustomerFrag extends Fragment implements View.OnClickListener, ClickListener,
        Customer, UpdateCustomer {

    APIService mApiService;
    RecyclerView mRecylerView;
    FloatingActionButton mAddNewCustomer;
    ProgressBar mProgressBar;
    CustomerNameAdb customerNameAdb;
    EditText mSearch;
    String search = "";
    Button mBtnSearch;
    int count = 0;
    //hiding and showing views
    Bundle bundle, bundle1;
    //scrolling gredients
    boolean isOn = false, isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalRecords, currentPage = 10, pageNumber = 1;
    //end scrolling
    List<CustomerNameModel> myCustomer = new ArrayList();
    LinearLayout mLinearLayout;
    LinearLayoutManager mLayoutManager;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_customer, container, false);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        mAddNewCustomer = (FloatingActionButton) view.findViewById(R.id.fab_customer);
        mAddNewCustomer.setOnClickListener(this);
        mSearch = (EditText) view.findViewById(R.id.et_search);
        mSearch.setHint("Search customer");
        mBtnSearch = (Button) view.findViewById(R.id.btn_search);
        mBtnSearch.setOnClickListener(this);
        mLinearLayout = (LinearLayout) view.findViewById(R.id.search_container);
        mRecylerView = (RecyclerView) view.findViewById(R.id.rv_customer);
        mLayoutManager = new LinearLayoutManager(getActivity());
        mLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        mRecylerView.setLayoutManager(mLayoutManager);
        mRecylerView.setItemAnimator(new DefaultItemAnimator());
        //hiding and showing views
        mAddNewCustomer.setVisibility(isOn ? View.GONE : View.VISIBLE);
        makeCustomerRequest(search);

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
                Log.e("totalItems", "" + totalItems + totalRecords);
                Log.e("totalRecodrs", "" + totalRecords);
                scrolledOutItems = mLayoutManager.findFirstVisibleItemPosition();
                if (totalRecords == totalItems) {
                    isScrolling = false;
                } else {
                    if (isScrolling && (currentItems + scrolledOutItems == totalItems)) {
                        isScrolling = false;
                        makeCustomerRequest(search);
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
                        myCustomer.clear();
                        pageNumber = 1;
                        count = 0;
                        makeCustomerRequest(search);
                    } else {
                        pageNumber = 1;
                        count = 0;
                        makeCustomerRequest(search);
                    }
                    return true;
                }
                return false;
            }
        });
        //hide and show
        bundle = new Bundle();
        bundle1 = getArguments();
        if (bundle1 != null) {
            isOn = bundle1.getBoolean("On");
            if (isOn) {
                mLinearLayout.setVisibility(View.GONE);
                mBtnSearch.setVisibility(View.GONE);
                mAddNewCustomer.setVisibility(View.GONE);
                Log.e("customerValue", "" + isOn);
            }
        }

        return view;
    }

    //if user back pressed and come back then initial values
    @Override
    public void onPause() {
        super.onPause();
        pageNumber = 1;
        count = 0;
    }

    //getting record from sever
    public void makeCustomerRequest(String search) {
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        mProgressBar.setVisibility(View.VISIBLE);
        final Call<CustomerNameListModel> customerNameCall = mApiService.searchCustomerNameList(pageNumber, currentPage, search);
        customerNameCall.enqueue(new Callback<CustomerNameListModel>() {
            @Override
            public void onResponse(Call<CustomerNameListModel> call, Response<CustomerNameListModel> response) {
                Log.e("customerSuccess", "" + response.code());
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    myCustomer = response.body().getResults();
                    if (count == 0) {
                        customerNameAdb = new CustomerNameAdb(myCustomer, getContext(),
                                CustomerFrag.this,
                                CustomerFrag.this,
                                CustomerFrag.this, isOn);
                        mRecylerView.setAdapter(customerNameAdb);
                        customerNameAdb.notifyDataSetChanged();
                        count++;
                        pageNumber++;
                        mSearch.setText("");


                    } else {
                        if (myCustomer != null) {
                            customerNameAdb.addCustomer(myCustomer);
                            customerNameAdb.notifyDataSetChanged();
                            pageNumber++;
                            mSearch.setText("");
                        }
                    }
                    if (myCustomer.size() == 0) {
                        Toasts.notFound(getContext());
                    }
                    totalRecords = response.body().getPagingInfo().getTotalRecords();
                    Log.e("records", "" + totalRecords + " " + myCustomer.size());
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
            public void onFailure(Call<CustomerNameListModel> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
                Log.e("failure", "" + t.toString());
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.fab_customer:
                loadFrag(new NewCustomer());
                break;
            case R.id.btn_search:
                search = mSearch.getText().toString().trim();
                //searching values in edit text
                if (search.length() != 0) {
                    myCustomer.clear();
                    pageNumber = 1;
                    count = 0;
                    makeCustomerRequest(search);
                } else {
                    //making request for loading all records
                    myCustomer.clear();
                    pageNumber = 1;
                    count = 0;
                    makeCustomerRequest(search);
                }
                break;
        }
    }

    //deleting an item
    @Override
    public void ItemClick(final int position, int id) {
        mProgressBar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<Void> deleteCustomer = mApiService.deleteCustomer(id);
        deleteCustomer.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.e("Delete", "" + response.code());
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 204) {
                    pageNumber = 1;
                    count = 0;
                    makeCustomerRequest(search);
                    Toasts.deleteToast(getContext());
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
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
                Log.e("not Delete", "" + t.toString());
            }
        });
    }

    @Override
    public void customerId(int id) {
        Log.e("direct", "" + id);

        Fragment gotoProduct = new ProductFrag();
        bundle.putInt("customerId", id);
        bundle.putBoolean("On", isOn);
        bundle.putBoolean("true", isOn);
        gotoProduct.setArguments(bundle);
        loadFrag(gotoProduct);
//        Log.e("CustomerId", " " + id);
    }

    public void loadFrag(Fragment fragment) {
        FragmentManager fg = getFragmentManager();
        FragmentTransaction ft = fg.beginTransaction();
        ft.replace(R.id.f_container, fragment);
        ft.addToBackStack(null);
        ft.commit();
    }

    @Override
    public void updateMyCustomer(int customerId, String firstName, String lastName, String phoneNumber, int tailorIdentityUserId) {
        UpdateCustomerFrag updateCustomer = new UpdateCustomerFrag();
        bundle.putInt("customerId", customerId);
        bundle.putString("firstName", firstName);
        bundle.putString("lastName", lastName);
        bundle.putString("phoneNumber", phoneNumber);
        bundle.putInt("tailorId", tailorIdentityUserId);
        updateCustomer.setArguments(bundle);
        loadFrag(updateCustomer);
    }
}
