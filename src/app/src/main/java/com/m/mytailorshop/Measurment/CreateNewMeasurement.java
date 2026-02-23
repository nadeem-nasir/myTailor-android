package com.m.mytailorshop.Measurment;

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
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.TailorOrder;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.GlobalVariable;
import com.m.mytailorshop.general.Toasts;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class CreateNewMeasurement extends Fragment implements View.OnClickListener {

    EditText mMeasurementName;
    Button btnSave;
    String measurementName;
    ProgressBar mProgressBar;
    TextView mName;
    APIService mAPiService;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_new_product, container, false);
        mMeasurementName = (EditText) view.findViewById(R.id.et_product_name);
        mMeasurementName.setHint("Measurement name");
        mName = (TextView) view.findViewById(R.id.tv_product_name);
        mName.setText("Measurement Name");
        btnSave = (Button) view.findViewById(R.id.btn_add_product);
        btnSave.setOnClickListener(this);
        mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        return view;
    }
//getting values from views and check for empty views
    public void validation() {

        measurementName = mMeasurementName.getText().toString().trim();
        if (measurementName.length() == 0) {
            mMeasurementName.setError(GlobalVariable.error_validation);
        } else {
            makeRequestForCreateMeasurement();
        }
    }
//creating new meauremnet on server
    private void makeRequestForCreateMeasurement() {
        mAPiService = LoginRetrofit.getClient(getContext()).create(APIService.class);
        mProgressBar.setVisibility(View.VISIBLE);
        NewMeasurementModel measurement = new NewMeasurementModel();
        measurement.setMeasurementTypeId(0);
        measurement.setMeasurementTypeName(measurementName);
        Call<NewMeasurementModel> createMeasurement = mAPiService.createMeasurement(measurement);
        createMeasurement.enqueue(new Callback<NewMeasurementModel>() {
            @Override
            public void onResponse(Call<NewMeasurementModel> call, Response<NewMeasurementModel> response) {
                Log.e("success", "" + response.code());
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 201) {
                    mMeasurementName.setText("");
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
            public void onFailure(Call<NewMeasurementModel> call, Throwable t) {
                Log.e("failure", "" + t.toString());
                mProgressBar.setVisibility(View.GONE);
            }
        });
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_add_product:
                validation();
                break;
        }
    }
}
