package com.m.mytailorshop.Product;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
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
import com.m.mytailorshop.ClickListeners.Measurement;
import com.m.mytailorshop.ClickListeners.UpdateProduct;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.Order.CreateOrderFrag;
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


public class ProductFrag extends Fragment implements ClickListener,
        UpdateProduct, Measurement, View.OnClickListener, Customer {

    APIService mApiservice;
    RecyclerView mRecylerView;
    ProgressBar mProgressBar, mDialogProgressBar;
    FloatingActionButton mAddNewProduct;
    EditText mSearchProduct, mDialogProductName;
    Button mDialogSave, mBtnSearch;
    View view;
    LinearLayout mLinearLayout;
    String newDialgProductName, search = "";
    Bundle bundle1, bundle;
    int comingCustomerId, productId, count = 0;
    Dialog dialog;
    boolean isOn = false, comingIsOn;
    //scrolling gredients
    private boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalRecords, currentPage = 10, pageNumber = 1;
    LinearLayoutManager mLayoutManager;
    //end of scrolling
    List<Products> myProducts = new ArrayList();
    //adapter
    ProductNameAdb productNameAdb;
    int measurementSize;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    //initial values when user comeback again after back press
    @Override
    public void onPause() {
        super.onPause();
        pageNumber = 1;
        count = 0;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_product, container, false);
        intialize();
        bundle = getArguments();
        bundle1 = getArguments();
        //getting values from customer frag
        if (bundle != null) {
            comingCustomerId = bundle.getInt("customerId");
            comingIsOn = bundle.getBoolean("true");
            Log.e("myCustomerId", "" + comingCustomerId);
            Log.e("myCustomerId", "" + comingIsOn);
        }
        //disabling direct click and hiding some values for creating order
        if (bundle1 != null) {
            isOn = bundle1.getBoolean("On");
            if (isOn) {
                mLinearLayout.setVisibility(View.GONE);
                mBtnSearch.setVisibility(View.GONE);
                mAddNewProduct.setVisibility(View.GONE);
            }
            Log.e("prodvalue", "" + isOn);
        }
        makeProductReq(search);
        return view;
    }

    public void intialize() {
        mBtnSearch = (Button) view.findViewById(R.id.btn_search);
        mBtnSearch.setOnClickListener(this);
        mLinearLayout = (LinearLayout) view.findViewById(R.id.search_container);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        mAddNewProduct = (FloatingActionButton) view.findViewById(R.id.fab_add_product);
        mAddNewProduct.setOnClickListener(this);
        //doing search of particulre product
        mSearchProduct = (EditText) view.findViewById(R.id.et_search);
        mSearchProduct.setHint("Search product");
        //hiding views for creating order
        mAddNewProduct.setVisibility(isOn ? View.GONE : View.VISIBLE);

        mRecylerView = (RecyclerView) view.findViewById(R.id.rv_product);
        mLayoutManager = new LinearLayoutManager(getContext());
        mRecylerView.setLayoutManager(mLayoutManager);
        mLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        mRecylerView.setItemAnimator(new DefaultItemAnimator());
        //scrolling implementations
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
                        makeProductReq(search);
                    }
                }
            }
        });
        //perform search on keyboard event
        mSearchProduct.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    search = mSearchProduct.getText().toString().trim();
                    if (search.length() != 0) {
                        myProducts.clear();
                        pageNumber = 1;
                        count = 0;
                        makeProductReq(search);
                    } else {
                        pageNumber = 1;
                        count = 0;
                        makeProductReq(search);
                    }
                    return true;
                }
                return false;
            }
        });
    }

    //request for records and showing them on recyclerview
    public void makeProductReq(String search) {
        mProgressBar.setVisibility(View.VISIBLE);
        mApiservice = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<ProductListMod> productListModCall = mApiservice.searchItems(pageNumber, currentPage, search);
        productListModCall.enqueue(new Callback<ProductListMod>() {
            @Override
            public void onResponse(Call<ProductListMod> call, Response<ProductListMod> response) {
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    myProducts = response.body().getResults();
                    if (count == 0) {
                        productNameAdb = new ProductNameAdb(myProducts, getContext(), ProductFrag.this, ProductFrag.this, ProductFrag.this,
                                ProductFrag.this, isOn);
                        mRecylerView.setAdapter(productNameAdb);
                        productNameAdb.notifyDataSetChanged();
                        pageNumber++;
                        count++;
                        mSearchProduct.setText("");
                        Log.e("my", "" + myProducts.size());
                    } else {
                        if (myProducts != null) {
                            productNameAdb.addProduct(myProducts);
                            productNameAdb.notifyDataSetChanged();
                            pageNumber++;
                            mSearchProduct.setText("");
                        }
                        if (myProducts.size() == 0) {
                            Toasts.notFound(getContext());
                        }
                    }
//                    measurementSize=response.body().getResults().get(0).
                    totalRecords = response.body().getPagingInfo().getTotalRecords();
                    Log.e("totalPages", "" + totalRecords);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(getContext());
                            break;
                        case 204:
                            Toasts.notFound(getContext());
                            isScrolling = false;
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
                Log.e("success", "" + response.code() + pageNumber);
            }

            @Override
            public void onFailure(Call<ProductListMod> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
                Log.e("fail", "" + t.toString());
            }
        });

    }

    //deleting records
    @Override
    public void ItemClick(final int position, int id) {
        mProgressBar.setVisibility(View.VISIBLE);
        mApiservice = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<Void> delete = mApiservice.deletedProduct(id);
        delete.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 204) {
                    pageNumber = 1;
                    count = 0;
                    makeProductReq(search);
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
                Log.e("fail", "" + t.toString());
            }
        });
    }

    //updating the product
    @Override
    public void editValues(int id, String productName, Boolean isActive) {

        productId = id;
        dialog = new Dialog(getContext());
        dialog.setTitle(Html.fromHtml("<font color='#FFFFFF'>Update product</font>"));
        dialog.getWindow().setBackgroundDrawableResource(R.color.bottomBlue);
        dialog.setContentView(R.layout.fragment_new_product2);
        mDialogProductName = (EditText) dialog.findViewById(R.id.et_update_product_name);
        if (productName != null) {
            mDialogProductName.setText(productName);
        }
        mDialogSave = (Button) dialog.findViewById(R.id.btn_update_product);
        mDialogProgressBar = (ProgressBar) dialog.findViewById(R.id.progressbar);
        mDialogSave.setOnClickListener(this);
        dialog.show();
    }

    public void dialogValidation() {
        newDialgProductName = mDialogProductName.getText().toString().trim();
        if (newDialgProductName.length() == 0) {
            mDialogProductName.setError(GlobalVariable.error_validation);
        } else {
            makeUpdateProductRequest();
        }
    }

    public void loadFrag(Fragment fragment) {

        FragmentManager fg = getFragmentManager();
        FragmentTransaction ft = fg.beginTransaction();
        ft.replace(R.id.f_container, fragment);
        ft.addToBackStack(null);
        ft.commit();

    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.fab_add_product:
                loadFrag(new NewProduct());
                break;
            case R.id.btn_update_product:
                dialogValidation();
                break;
            case R.id.btn_search:
                search = mSearchProduct.getText().toString().trim();
                //searching values in edit text
                if (search.length() != 0) {
                    myProducts.clear();
                    pageNumber = 1;
                    count = 0;
                    makeProductReq(search);
                } else {
                    //making request for loading all records
                    myProducts.clear();
                    pageNumber = 1;
                    count = 0;
                    makeProductReq(search);
                }
                break;

        }

    }

    //request to server for updating values
    public void makeUpdateProductRequest() {
        mApiservice = LoginRetrofit.getClient(getContext()).create(APIService.class);
        mDialogProgressBar.setVisibility(View.VISIBLE);
        Products products = new Products();
        products.setProductId(productId);
        products.setProductName(newDialgProductName);
        Call<Void> updateProduct = mApiservice.updateProduct(products);
        updateProduct.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mDialogProgressBar.setVisibility(View.GONE);
                Log.e("updateSuccess", "" + response.code());
                if (response.code() == 200) {
                    pageNumber = 1;
                    count = 0;
                    mDialogProductName.setText("");
                    makeProductReq(search);
                    dialog.dismiss();
                    Toasts.updateToast(getContext());
                } else {
                    dialog.dismiss();
                    //Toasts.toast(getContext(), "Not updated");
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
                Log.e("updateSuccess", "" + t.toString());
                mDialogProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });
    }

    //measurement type values and sending to measurment type fragment
    @Override
    public void measurementId(int id, int measurementId) {
        ProductMeasurementType produstMeasurement = new ProductMeasurementType();
        Log.e("check", "" + measurementId + id);
        bundle = new Bundle();
        bundle.putInt("productId", id);
        bundle.putInt("measurementId", measurementId);
        produstMeasurement.setArguments(bundle);
        loadFrag(produstMeasurement);


    }

    //values for creating order and sending to CreateOrderFrag
    @Override
    public void customerId(int id) {
        if (comingIsOn) {
            CreateOrderFrag createOder = new CreateOrderFrag();
            productId = id;
            bundle = new Bundle();
            bundle.putInt("productId", productId);
            bundle.putInt("customerId", comingCustomerId);
            createOder.setArguments(bundle);
            loadFrag(createOder);
        }
    }
}

