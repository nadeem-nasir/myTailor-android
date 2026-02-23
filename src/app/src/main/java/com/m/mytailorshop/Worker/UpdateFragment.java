package com.m.mytailorshop.Worker;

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

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class UpdateFragment extends Fragment implements View.OnClickListener {


    EditText mFirstName, mLastName, mEmail, mPhoneNumber1, mPhoneNumber2, mCreationDate;
    Button mSave;
    String firstName, lastNam, email, phoneNumber1, phoneNumber2, creationDate;
    APIService mApiService;
    int workerId, tailerId;
    Bundle bundle;
    ProgressBar mProgressBar;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        bundle = getArguments();
        View view = inflater.inflate(R.layout.fragment_update, container, false);
        mFirstName = (EditText) view.findViewById(R.id.et_update_worker_first_name);
        mLastName = (EditText) view.findViewById(R.id.et_update_worker_last_name);
        mEmail = (EditText) view.findViewById(R.id.et_update_worker_email);
        mPhoneNumber1 = (EditText) view.findViewById(R.id.et_update_worker_phone_one);
        mPhoneNumber2 = (EditText) view.findViewById(R.id.et_update_worker_phone_two);
        mCreationDate = (EditText) view.findViewById(R.id.et_update_worker_creation_date);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        mSave = (Button) view.findViewById(R.id.btn_update_save);
        mSave.setOnClickListener(this);
        if (bundle != null) {
            //values from adapter worker fragment
            firstName = bundle.getString("firstName");
            lastNam = bundle.getString("lastName");
            email = bundle.getString("email");
            phoneNumber1 = bundle.getString("phone1");
            phoneNumber2 = bundle.getString("phone2");
            creationDate = bundle.getString("creationDate");
            workerId = bundle.getInt("WorkerId");
            tailerId = bundle.getInt("tailorId");
            //setting text
            mFirstName.setText(firstName);
            mLastName.setText(lastNam);
            mEmail.setText(email);
            mPhoneNumber1.setText(phoneNumber1);
            mPhoneNumber2.setText(phoneNumber2);
            mCreationDate.setText(creationDate);


        }
        return view;
    }

    public void validation() {
        firstName = mFirstName.getText().toString().trim();
        lastNam = mLastName.getText().toString().trim();
        email = mEmail.getText().toString().trim();
        phoneNumber1 = mPhoneNumber1.getText().toString().trim();
        phoneNumber2 = mPhoneNumber2.getText().toString().trim();
        creationDate = mCreationDate.getText().toString().trim();
        if (firstName.length() == 0) {
            mFirstName.setError(GlobalVariable.error_validation);
        } else if (lastNam.length() == 0) {
            mLastName.setError(GlobalVariable.error_validation);
        } else if (email.length() == 0) {
            mEmail.setError(GlobalVariable.error_validation);
        } else if (phoneNumber1.length() == 0) {
            mPhoneNumber1.setError(GlobalVariable.error_validation);
        } else if (creationDate.length() == 0) {
            mCreationDate.setError(GlobalVariable.error_validation);
        } else {
            makeUpdateWorkerRequest();
        }
    }

    private void reset() {
        mFirstName.setText("");
        mLastName.setText("");
        mEmail.setText("");
        mPhoneNumber1.setText("");
        mPhoneNumber2.setText("");
        mCreationDate.setText("");
    }

    private void makeUpdateWorkerRequest() {
        mProgressBar.setVisibility(View.VISIBLE);
        mApiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        UpdateWorkerModel updateWorker = new UpdateWorkerModel();
        updateWorker.setWorkerIdentityUserId(workerId);
        updateWorker.setFirstName(firstName);
        updateWorker.setLastName(lastNam);
        updateWorker.setEmail(email);
        updateWorker.setPhoneNumber1(phoneNumber1);
        updateWorker.setPhoneNumber2(phoneNumber2);
        updateWorker.setCreatedDateTime(creationDate);
        updateWorker.setTailorIdentityUserId(tailerId);
        Call<Void> myWorkerUpdate = mApiService.updateWorker(updateWorker);
        myWorkerUpdate.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mProgressBar.setVisibility(View.GONE);
                Log.e("success", "" + response.code());
                if (response.code() == 200) {
                    Toasts.updateToast(getContext());
                    reset();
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
                Log.e("fail", "" + t.toString());
                mProgressBar.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_update_save:
                validation();
                break;
        }
    }
}
