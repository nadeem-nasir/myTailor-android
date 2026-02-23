package com.m.mytailorshop.Home;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.m.mytailorshop.Contact.ContactUsFrag;
import com.m.mytailorshop.Customer.CustomerFrag;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.Measurment.MeasurmentFrag;
import com.m.mytailorshop.Order.OrderFrag;
import com.m.mytailorshop.Product.ProductFrag;
import com.m.mytailorshop.Profile.ProfileFrag;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.Worker.WorkerFrag;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class HomeFrag extends Fragment implements MainHomeAdapter.ItemClickListener {

    Fragment prodfragment = new ProductFrag();
    CustomerFrag customerFrag = new CustomerFrag();
    OrderFrag orderFrag = new OrderFrag();
    MeasurmentFrag measurmentFrag = new MeasurmentFrag();
    WorkerFrag workerFrag = new WorkerFrag();
    ProfileFrag profileFrag = new ProfileFrag();
    ContactUsFrag contactUsFrag = new ContactUsFrag();
    Bundle bundle;
    List<DashboardModel> data = new ArrayList<>();
    APIService mApiService;
    RecyclerView mRecylerView;
    MainHomeAdapter adapter;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public void onStop() {
        super.onStop();
        data.clear();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        mRecylerView = (RecyclerView) view.findViewById(R.id.rv_home);
        //user information
        makeUserInfoRequest();
        //data for adapter
        data.add(new DashboardModel(R.drawable.customer_icon_black, "My Customers"));
        data.add(new DashboardModel(R.drawable.order_black, "My Orders"));
        data.add(new DashboardModel(R.drawable.main_product_black, "My Products"));
        data.add(new DashboardModel(R.drawable.measurement_icon, "Measurement Types"));
        data.add(new DashboardModel(R.drawable.worker_icon, "My workers"));
        data.add(new DashboardModel(R.drawable.order_black, "Create Order"));
        data.add(new DashboardModel(R.drawable.profile_icon, "My Profile"));
        data.add(new DashboardModel(R.drawable.contact_us_icon, "Contact us"));


        int numberOfColumns = 2;
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getContext(), numberOfColumns);
        mRecylerView.setLayoutManager(layoutManager);
        mRecylerView.setItemAnimator(new DefaultItemAnimator());
        adapter = new MainHomeAdapter(getContext(), data);
        adapter.setClickListener(this);
        mRecylerView.setAdapter(adapter);


        // Inflate the layout for this fragment
        return view;
    }

    public void loadFrag(Fragment fragment) {
        if (fragment != null) {
            FragmentManager fg = getFragmentManager();
            FragmentTransaction ft = fg.beginTransaction();
            ft.replace(R.id.f_container, fragment);
            ft.addToBackStack(null);
            ft.commit();

        }
    }

    public void loadFrag(Fragment fragment, boolean on) {
        if (fragment != null) {
            bundle = new Bundle();
            bundle.putBoolean("On", on);
            fragment.setArguments(bundle);

            FragmentManager fg = getFragmentManager();
            FragmentTransaction ft = fg.beginTransaction();
            ft.replace(R.id.f_container, fragment);
            ft.addToBackStack(null);
            ft.commit();
        }
    }


    @Override
    public void onItemClick(View view, int position) {
        switch (position + 1) {

            case 1:
                loadFrag(customerFrag, false);
                break;
            case 2:
                loadFrag(orderFrag);
                break;
            case 3:
                loadFrag(prodfragment, false);
                break;
            case 4:
                loadFrag(measurmentFrag);
                break;
            case 5:
                loadFrag(workerFrag);
                break;
            case 6:
                loadFrag(customerFrag, true);
                break;
            case 7:
                loadFrag(profileFrag);
                break;
            case 8:
                loadFrag(contactUsFrag);
                break;
            case 9:
                loadFrag(new AdminFrag());
                break;


        }

    }

    public void makeUserInfoRequest() {
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<UserInfoModel> userInfoModelCall = mApiService.userInfo();
        userInfoModelCall.enqueue(new Callback<UserInfoModel>() {
            @Override
            public void onResponse(Call<UserInfoModel> call, Response<UserInfoModel> response) {
                Log.e("success", "" + response.code());
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    if (response.body().currentUserIsAdmin == true) {

                        data.add(new DashboardModel(R.drawable.admin_black_icon, "Extend User"));
                        adapter.update(data);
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
                            Intent gotoLogin = new Intent(getContext(), UserLogin.class);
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
            public void onFailure(Call<UserInfoModel> call, Throwable t) {
                Log.e("fail", "" + t.toString());
            }
        });


    }


}
