package com.m.mytailorshop.Order;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.MeasurementValues;
import com.m.mytailorshop.ClickListeners.Menus;
import com.m.mytailorshop.ClickListeners.TailorOrder;
import com.m.mytailorshop.ClickListeners.UpdateMeasurement;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.ClickListener;

import java.util.ArrayList;

/**
 * Created by mubas on 1/5/2018.
 */

public class DialogAdb extends RecyclerView.Adapter<DialogAdb.MyViewHolder> {
    Context context;
    int orderMeasurementId, measurementTypeId;
    String measurementName;
    float measurementValue;
    ArrayList<ProductMeasurement> measurementsNamesValues = new ArrayList<>();
    //callback
    TailorOrder mCallback;

    public DialogAdb(ArrayList<ProductMeasurement> measurementsNamesValues,
                     Context contextt, TailorOrder mCallbacks) {
        this.measurementsNamesValues = measurementsNamesValues;
        this.context = contextt;
        this.mCallback = mCallbacks;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.dialog_measurement_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView mMeasurementName;
        EditText mMeasurementValue;

        mMeasurementName = holder.mName;
        mMeasurementValue = holder.mvalue;
//
//        measurementName = measurementsNamesValues.get(listPosition).getMeasurementTypeName();
//        Log.e("HelloName", "" + measurementName);

        if (measurementsNamesValues.get(listPosition).getMeasurementTypeName() != null) {
            mMeasurementName.setText(measurementsNamesValues.get(listPosition).getMeasurementTypeName());
        }
        if (measurementsNamesValues.get(listPosition).getMeasurementTypeValue() != null) {
            mMeasurementValue.setText(String.valueOf(measurementsNamesValues.get(listPosition).getMeasurementTypeValue()));
        }
        if (measurementsNamesValues.get(listPosition).getOrderMeasurementId() != null) {
            orderMeasurementId = measurementsNamesValues.get(listPosition).getOrderMeasurementId();
        }
        if (measurementsNamesValues.get(listPosition).getMeasurementTypeId() != null) {
            measurementTypeId = measurementsNamesValues.get(listPosition).getMeasurementTypeId();
        }
        Log.e("typeId", "" + orderMeasurementId);
        Log.e("typeValue", "" + measurementsNamesValues.get(listPosition).getMeasurementTypeValue());
        Log.e("OrderID", "" + orderMeasurementId);
        Log.e("measurementId", "" + measurementTypeId);
    }

    public ArrayList<ProductMeasurement> getList() {
        return measurementsNamesValues;
    }

    @Override
    public int getItemCount() {
        Log.e("myTestValues", "" + measurementsNamesValues.size());
        return measurementsNamesValues.size();


    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        EditText mvalue;
        TextView mName;

        public MyViewHolder(View itemView) {
            super(itemView);
            mvalue = (EditText) itemView.findViewById(R.id.et_dialog_measuremnt_value);
            mName = (TextView) itemView.findViewById(R.id.tv_dialog_measuremnt_name);
            mvalue.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    String newValues = mvalue.getText().toString().trim();
                    if (newValues.length() != 0) {
                        measurementValue = Float.valueOf(newValues);
                    }
                    if (measurementValue != 0) {
                        float test = measurementsNamesValues.get(getAdapterPosition()).setMeasurementTypeValue(measurementValue);
//                       for(int i =0;i<measurementsNamesValues.size();i++) {
//                           Log.e("hmmm",""+measurementsNamesValues.get(i).ge);
//                       }
                        mCallback.myTailorOrder(measurementsNamesValues);
                        int test1 = getAdapterPosition();
                        Log.e("ghaza", "" + measurementValue + " " + test1 + " " + test + "Size" + measurementsNamesValues.size());
                    }

                }
            });
        }

    }

}



