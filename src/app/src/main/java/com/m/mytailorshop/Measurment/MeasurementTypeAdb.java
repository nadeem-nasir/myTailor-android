package com.m.mytailorshop.Measurment;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.Menus;
import com.m.mytailorshop.ClickListeners.UpdateProduct;
import com.m.mytailorshop.Product.Products;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.ClickListener;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by mubas on 1/5/2018.
 */

public class MeasurementTypeAdb extends RecyclerView.Adapter<MeasurementTypeAdb.MyViewHolder> {
    Context context;
    //    MeasurementModel measurement;
    private ClickListener mCallback;
    private Menus mCallbackMenus;
    int mesurementId, tailorId;
    String measurementName;
    List<MeasurementName> myMeasurement = new ArrayList<>();

    public MeasurementTypeAdb(List<MeasurementName> myMeasurement, Context context,
                              ClickListener mItem, Menus menu) {
        this.context = context;
        this.myMeasurement = myMeasurement;
        this.mCallback = mItem;
        this.mCallbackMenus = menu;

    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.product_name_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    public void addMeasurement(List<MeasurementName> myDummyList) {
        myMeasurement.addAll(myDummyList);
        Log.e("Customer_count", myMeasurement.size() + "");
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView textViewID = holder.tvproductName;
        Button mDelete = holder.mDeleteProduct;
        Button mEdit = holder.mEditProduct;
        measurementName = myMeasurement.get(listPosition).getMeasurementTypeName();
        if (measurementName != null) {
            textViewID.setText(measurementName);
        }
        tailorId = myMeasurement.get(listPosition).getTailorIdentityUserId();
        if (tailorId == 0) {
            mDelete.setVisibility(View.GONE);
            mEdit.setVisibility(View.GONE);
        } else {
            mDelete.setVisibility(View.VISIBLE);
            mEdit.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        Log.e("Size", "size " + myMeasurement.size());
        return myMeasurement.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView tvproductName;
        Button mDeleteProduct, mEditProduct, mMeasurement;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tvproductName = (TextView) itemView.findViewById(R.id.product_name);
            this.mEditProduct = (Button) itemView.findViewById(R.id.btn_product_edit);
            mEditProduct.setOnClickListener(this);
            mDeleteProduct = (Button) itemView.findViewById(R.id.btn_product_delete);
            mDeleteProduct.setOnClickListener(this);
            mMeasurement = (Button) itemView.findViewById(R.id.btn_product_measurement);
            mMeasurement.setVisibility(View.GONE);
        }


        @Override
        public void onClick(View view) {
            int adbPosition = getAdapterPosition();
            int viewPosition = view.getId();
            if (myMeasurement.get(adbPosition).getMeasurementTypeId() != 0) {
                mesurementId = myMeasurement.get(adbPosition).getMeasurementTypeId();
            }
            if (myMeasurement.get(adbPosition).getMeasurementTypeName() != null) {
                measurementName = myMeasurement.get(adbPosition).getMeasurementTypeName();
            }

            switch (viewPosition) {
                case R.id.btn_product_edit:
                    mCallbackMenus.menuItems(adbPosition, mesurementId, measurementName);
//                    Toasts.toast(view.getContext(), "edit");
                    break;
                case R.id.btn_product_delete:
                    mCallback.ItemClick(adbPosition, mesurementId);

                    break;
            }


        }


    }
}



