package com.m.mytailorshop.Product;

import android.content.Context;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.Customer;
import com.m.mytailorshop.ClickListeners.Measurement;
import com.m.mytailorshop.ClickListeners.UpdateProduct;
import com.m.mytailorshop.Customer.CustomerNameModel;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.ClickListener;
import com.m.mytailorshop.general.Toasts;

import java.sql.BatchUpdateException;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by mubas on 1/5/2018.
 */

public class ProductNameAdb extends RecyclerView.Adapter<ProductNameAdb.MyViewHolder> {
    Context context;
    int productId, tailorId;
    String productName;
    boolean isActive, isOn = false;
    //callbacks
    private ClickListener mCallback;
    private UpdateProduct mUpdateProduct;
    private Measurement measurement;
    Customer mProductCallback;


    List<Products> myProducts = new ArrayList<>();

    public ProductNameAdb(List<Products> myProducts, Context context, ClickListener mItem, UpdateProduct updateProduct,
                          Measurement measurementing, Customer mproduct, boolean isOn) {
        this.context = context;
        this.myProducts = myProducts;
        this.mCallback = mItem;
        this.mUpdateProduct = updateProduct;
        this.measurement = measurementing;
        this.mProductCallback = mproduct;
        this.isOn = isOn;

    }

    public void addProduct(List<Products> myDummyList) {
        myProducts.addAll(myDummyList);
        Log.e("product_count", myProducts.size() + "");
    }


    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.product_name_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView textViewID = holder.tvproductName;
        Button mDelete = holder.mDeleteProduct;
        Button mEdit = holder.mEditProduct;
        Button mMeasurement = holder.mMeasurementProduct;
        productName = myProducts.get(listPosition).getProductName();
        tailorId = myProducts.get(listPosition).getTailorIdentityUserId();
        if (productName != null) {
            textViewID.setText(productName);
        }
        if (tailorId == 0) {
            mEdit.setVisibility(View.GONE);
            mDelete.setVisibility(View.GONE);
//            mMeasurement.setVisibility(View.GONE);
        } else {
            mEdit.setVisibility(View.VISIBLE);
            mDelete.setVisibility(View.VISIBLE);
        }
        if (isOn) {
            mEdit.setVisibility(View.GONE);
            mDelete.setVisibility(View.GONE);
            mMeasurement.setVisibility(View.GONE);
        }

    }


    @Override
    public int getItemCount() {
        Log.e("Size", "sizeProduct " + myProducts.size());
        return myProducts.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView tvproductName;
        Button mDeleteProduct, mEditProduct, mMeasurementProduct;
        CardView mCardView;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tvproductName = (TextView) itemView.findViewById(R.id.product_name);
            this.mEditProduct = (Button) itemView.findViewById(R.id.btn_product_edit);
            mEditProduct.setOnClickListener(this);
            mDeleteProduct = (Button) itemView.findViewById(R.id.btn_product_delete);
            mDeleteProduct.setOnClickListener(this);
            mMeasurementProduct = (Button) itemView.findViewById(R.id.btn_product_measurement);
            mMeasurementProduct.setOnClickListener(this);
            mCardView = (CardView) itemView.findViewById(R.id.cv_product);
            mCardView.setOnClickListener(this);
            if (isOn) {
                mEditProduct.setVisibility(View.GONE);
                mDeleteProduct.setVisibility(View.GONE);
                mMeasurementProduct.setVisibility(View.GONE);
            }
        }


        @Override
        public void onClick(View view) {
            int adbPosition = getAdapterPosition();
            int viewPosition = view.getId();
            if (myProducts.get(adbPosition).getProductId() != 0) {
                productId = myProducts.get(adbPosition).getProductId();
            }
//            if (myProducts.get(adbPosition).getTailorIdentityUserId() != 0) {
            tailorId = myProducts.get(adbPosition).getTailorIdentityUserId();
            Log.e("done", "" + tailorId);
//            }
            if (myProducts.get(adbPosition).getProductName() != null) {
                productName = myProducts.get(adbPosition).getProductName();
            }
            if (myProducts.get(adbPosition).getActive()) {
                isActive = myProducts.get(adbPosition).getActive();
            }
            switch (viewPosition) {
                case R.id.btn_product_edit:
                    mUpdateProduct.editValues(productId, productName, isActive);
                    break;
                case R.id.btn_product_delete:
                    mCallback.ItemClick(adbPosition, productId);
                    break;
                case R.id.btn_product_measurement:
                    measurement.measurementId(productId, tailorId);
                    break;
                case R.id.cv_product:
                    mProductCallback.customerId(productId);
                    break;

            }


        }


    }
}

