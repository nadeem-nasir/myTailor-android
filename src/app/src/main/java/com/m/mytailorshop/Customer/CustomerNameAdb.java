package com.m.mytailorshop.Customer;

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
import com.m.mytailorshop.ClickListeners.UpdateCustomer;
import com.m.mytailorshop.ClickListeners.UpdateProduct;
import com.m.mytailorshop.Measurment.MeasurementModel;
import com.m.mytailorshop.Product.Products;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.ClickListener;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by mubas on 1/5/2018.
 */

public class CustomerNameAdb extends RecyclerView.Adapter<CustomerNameAdb.MyViewHolder> {
    Context context;
    int customerId, tailorId;
    String firstName, lastName, fullName, phoneNumber;
    boolean isOn = false;
    private ClickListener mCallback;
    private Customer mCustomerCallback;
    private UpdateCustomer mUpdateCustomerCallback;
    CustomerNameListModel customerNames;
    List<CustomerNameModel> myCustomers = new ArrayList<>();


    public CustomerNameAdb(List<CustomerNameModel> myProducts, Context context, ClickListener mItem,
                           Customer mcustomer, UpdateCustomer customer, boolean isOn) {
        this.context = context;
        this.customerNames = customerNames;
        this.mCallback = mItem;
        this.myCustomers = myProducts;
        mCustomerCallback = mcustomer;
        this.mUpdateCustomerCallback = customer;
        this.isOn = isOn;
    }

    public void addCustomer(List<CustomerNameModel> myDummyCustomers) {
        myCustomers.addAll(myDummyCustomers);
        Log.e("Customer_count", myCustomers.size() + "");
    }


    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.customer_name_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView tv_name = holder.tv_customerName;
        TextView tv_phone = holder.tv_customerPhone;

        firstName = myCustomers.get(listPosition).getFirstName();
        lastName = myCustomers.get(listPosition).getLastName();
        phoneNumber = myCustomers.get(listPosition).getPhoneNumber();
        fullName = firstName + " " + lastName;
        if (fullName != null) {
            tv_name.setText(fullName);
        }
        if (phoneNumber != null) {
            tv_phone.setText(phoneNumber);
        }
    }

    @Override
    public int getItemCount() {
//        Log.e("Customer", "size " + myCustomers.size());
        return myCustomers.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView tv_customerName, tv_customerPhone;
        Button mDeleteProduct, mEditProduct;
        CardView mCardView;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tv_customerName = (TextView) itemView.findViewById(R.id.customer_name);
            this.tv_customerPhone = (TextView) itemView.findViewById(R.id.customer_phone);
            this.mEditProduct = (Button) itemView.findViewById(R.id.btn_customer_edit);
            mEditProduct.setOnClickListener(this);
            mDeleteProduct = (Button) itemView.findViewById(R.id.btn_customer_delete);
            mDeleteProduct.setOnClickListener(this);
            if (isOn) {
                mEditProduct.setVisibility(View.GONE);
                mDeleteProduct.setVisibility(View.GONE);
            }
            mCardView = (CardView) itemView.findViewById(R.id.cv_customer);
            mCardView.setOnClickListener(this);
        }


        @Override
        public void onClick(View view) {
            int adbPosition = getAdapterPosition();
            int viewPosition = view.getId();
            if (myCustomers.get(adbPosition).getCustomerId() != 0) {
                customerId = myCustomers.get(adbPosition).getCustomerId();
            }
            if (myCustomers.get(adbPosition).getFirstName() != null) {
                firstName = myCustomers.get(adbPosition).getFirstName();
            }
            if (myCustomers.get(adbPosition).getLastName() != null) {
                lastName = myCustomers.get(adbPosition).getLastName();
            }
            if (myCustomers.get(adbPosition).getPhoneNumber() != null) {
                phoneNumber = myCustomers.get(adbPosition).getPhoneNumber();
            }
            if (myCustomers.get(adbPosition).getTailorIdentityUserId() != 0) {
                tailorId = myCustomers.get(adbPosition).getTailorIdentityUserId();
            }

            switch (viewPosition) {
                case R.id.btn_customer_edit:
                    mUpdateCustomerCallback.updateMyCustomer(customerId, firstName, lastName, phoneNumber, tailorId);
                    break;
                case R.id.btn_customer_delete:
                    mCallback.ItemClick(adbPosition, customerId);
                    break;
                case R.id.cv_customer:
                    if (isOn == true) {
                        mCustomerCallback.customerId(customerId);
                    }
                    break;
            }
        }
    }
}



