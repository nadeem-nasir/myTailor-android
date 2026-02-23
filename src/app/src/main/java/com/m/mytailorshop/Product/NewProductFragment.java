package com.m.mytailorshop.Product;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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


public class NewProductFragment extends Fragment {
    EditText mEtProductName;
    Button mBtnAddProduct;
    String newProductName;
    APIService mApiService;
    ProgressBar mProgressBar;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_new_product, container, false);
        mEtProductName = (EditText) view.findViewById(R.id.et_product_name);
        mBtnAddProduct = (Button) view.findViewById(R.id.btn_add_product);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        mBtnAddProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                newProductName = mEtProductName.getText().toString().trim();
                if (newProductName.length() == 0) {
                    mEtProductName.setError(GlobalVariable.error_validation);
                } else {
                    makeAddProductRequest();
                }
            }
        });

        return view;
    }

    private void makeAddProductRequest() {
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Products products = new Products();
        products.setProductId(0);
        products.setProductName(newProductName);
        products.setActive(false);
        mProgressBar.setVisibility(View.VISIBLE);
        Call<Products> callNewProduct = mApiService.newProduct(products);
        callNewProduct.enqueue(new Callback<Products>() {
            @Override
            public void onResponse(Call<Products> call, Response<Products> response) {
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 201) {
                    mEtProductName.setText("");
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
                Log.e("success", "" + response.code());
            }

            @Override
            public void onFailure(Call<Products> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
                Log.e("success", "" + t.toString());
            }
        });

    }


}
