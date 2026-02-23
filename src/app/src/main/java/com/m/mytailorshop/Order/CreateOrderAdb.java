package com.m.mytailorshop.Order;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.TailorOrder;
import com.m.mytailorshop.R;

import java.util.ArrayList;

/**
 * Created by mubas on 1/5/2018.
 */

public class CreateOrderAdb extends RecyclerView.Adapter<CreateOrderAdb.MyViewHolder> {

    Context context;

    TailorOrder mCallback;
    int measurementTypeId;
    Float convertedValues, responseMeasurementType;
    String measurementName, enteredValues, converetedMeasurementType;
    float floatUpdatedValues;

    ArrayList<ProductMeasurement> measurements = new ArrayList<>();
    ProductMeasurement hello;
    TailorOrderMeasurement tailorOrderMeasurement;
//    MainProductMain measuremntTypeList;

    public CreateOrderAdb(ArrayList<ProductMeasurement> measurements, Context context,
                          TailorOrder mCallbacks) {
        this.context = context;
        this.measurements = measurements;
        this.mCallback = mCallbacks;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.create_order_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView mMeasuretType = holder.mMeasurementName;
        final EditText mEditText = holder.mEnteredValue;
        holder.setIsRecyclable(false);

        measurementName = measurements.get(listPosition).getMeasurementTypeName();
        if (measurementName != null) {
            mMeasuretType.setText(measurementName);
        }
        responseMeasurementType = Float.valueOf(measurements.get(listPosition).getMeasurementTypeValue());
        if (responseMeasurementType != null) {
            converetedMeasurementType = String.valueOf(responseMeasurementType);
            mEditText.setText(converetedMeasurementType);
        }
//        mEditText.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//
//
//                Log.e("afterTextChanged " ,""+ new String(s.toString()));
//                final String updatedValues = mEditText.getText().toString().trim();
//                floatUpdatedValues = Float.valueOf(updatedValues);
//                if (floatUpdatedValues != 0.0) {
//                    float MeasurementTypeAdb = measurements.get(listPosition).setMeasurementTypeValue(floatUpdatedValues);
//                    Log.e("jameel", "" + floatUpdatedValues + " " + MeasurementTypeAdb);
////                        });
//                }
//            }
//        });


    }


    //find the index of particular array
    //get values from this edit and add into array e.g measurement
    @Override
    public int getItemCount() {
        return measurements.size();
    }

    public ArrayList<ProductMeasurement> getList() {
        return measurements;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView mMeasurementName;
        EditText mEnteredValue;

        public MyViewHolder(View itemView) {
            super(itemView);
            mMeasurementName = (TextView) itemView.findViewById(R.id.tv_measurement_product_type_name);
            mEnteredValue = (EditText) itemView.findViewById(R.id.et_measurement_product_type_name);
            mEnteredValue.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    final String updatedValues = mEnteredValue.getText().toString().trim();
                    if (updatedValues.length() != 0) {
                        floatUpdatedValues = Float.valueOf(updatedValues);
                    }
                    if (floatUpdatedValues != 0) {
                        float test = measurements.get(getAdapterPosition()).setMeasurementTypeValue(floatUpdatedValues);
                        mCallback.myTailorOrder(measurements);
                        int test1 = getAdapterPosition();
                        Log.e("jameel", "" + floatUpdatedValues + " " + test1 + " " + test + "Size" + measurements.size());
                    }

                }
            });

        }
    }
}



