package com.m.mytailorshop.Worker;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ProgressBar;

import com.m.mytailorshop.ClickListeners.UpdateWorker;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.ClickListener;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class WorkerFrag extends Fragment implements View.OnClickListener, ClickListener, UpdateWorker {

    APIService mApiService;
    EditText mSearch;
    RecyclerView mRecyerView;
    FloatingActionButton mNewWorker;
    ProgressBar mProgressbar;
    WorkerNameAdb adapter;
    ArrayList<WorkerNameModel> workerNameData = new ArrayList<>();
    Bundle bundle;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_worker, container, false);
        mSearch = (EditText) view.findViewById(R.id.et_search);
        mSearch.setHint("Search worker");
        mRecyerView = (RecyclerView) view.findViewById(R.id.rv_worker);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getActivity());
        mRecyerView.setLayoutManager(layoutManager);
        mRecyerView.setItemAnimator(new DefaultItemAnimator());
        mNewWorker = (FloatingActionButton) view.findViewById(R.id.fab_add_worker);
        mNewWorker.setOnClickListener(this);
        mProgressbar = (ProgressBar) view.findViewById(R.id.progressbar);
        makeWorkerRequest();
        return view;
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
        switch (v.getId()) {
            case R.id.fab_add_worker:
                loadFrag(new CreateWorker());
//                Toasts.toast(getContext(), "Add new worker");
                break;
        }

    }

    public void makeWorkerRequest() {
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<WorkerNameModel[]> workerNameList = mApiService.workerList();
        workerNameList.enqueue(new Callback<WorkerNameModel[]>() {
            @Override
            public void onResponse(Call<WorkerNameModel[]> call, Response<WorkerNameModel[]> response) {
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    workerNameData.clear();
                    workerNameData.addAll(Arrays.asList(response.body()));
                    adapter = new WorkerNameAdb(workerNameData, getContext(), WorkerFrag.this, WorkerFrag.this);
                    mRecyerView.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    if (workerNameData.size() == 0) {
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
            public void onFailure(Call<WorkerNameModel[]> call, Throwable t) {
                Log.e("failer", "" + t.toString());
                mProgressbar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());

            }
        });

    }

    @Override
    public void ItemClick(final int position, int id) {
        mProgressbar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        Call<Void> myDeleteWorker = mApiService.deleteWorker(id);
        myDeleteWorker.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.e("deleteSuccess", "" + response.code());
                mProgressbar.setVisibility(View.GONE);
                if (response.code() == 204) {
                    Toasts.deleteToast(getContext());
                    workerNameData.remove(position);
                    adapter.notifyItemRemoved(position);
                    adapter.notifyDataSetChanged();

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
                Log.e("deleteSuccess", "" + t.toString());
                mProgressbar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });
    }

    @Override
    public void updateMyWorker(int workerIdentityUserId, String firstName,
                               String lastName, String email, String phoneNumber1,
                               String phoneNumber2, String createdDateTime,
                               int tailorIdentityUserId) {
        UpdateFragment updateWorker = new UpdateFragment();

        bundle = new Bundle();
        bundle.putInt("WorkerId", workerIdentityUserId);
        bundle.putString("firstName", firstName);
        bundle.putString("lastName", lastName);
        bundle.putString("email", email);
        bundle.putString("phone1", phoneNumber1);
        bundle.putString("phone2", phoneNumber2);
        bundle.putString("creationDate", createdDateTime);
        bundle.putInt("tailorId", tailorIdentityUserId);
        updateWorker.setArguments(bundle);
        loadFrag(updateWorker);

    }
}
