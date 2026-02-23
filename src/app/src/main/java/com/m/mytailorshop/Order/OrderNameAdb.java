package com.m.mytailorshop.Order;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.widget.CardView;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.Measurement;
import com.m.mytailorshop.ClickListeners.MeasurementValues;
import com.m.mytailorshop.ClickListeners.Menus;
import com.m.mytailorshop.ClickListeners.TailorOrder;
import com.m.mytailorshop.ClickListeners.UpdateProduct;
import com.m.mytailorshop.Customer.CustomerNameModel;
import com.m.mytailorshop.Login.UserLogin;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.APIService;
import com.m.mytailorshop.Rest.ClickListener;
import com.m.mytailorshop.Rest.LoginRetrofit;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/5/2018.
 */

public class OrderNameAdb extends RecyclerView.Adapter<OrderNameAdb.MyViewHolder> implements TailorOrder {

    Context context;
    String customerFirstName, customerLastName, customerFullName,
            customerPhone, productName, productRemarks, orderStatus, measurementName;

    int orderId, measurementTypeId, orderMeasurementId, measurementValueSize;
    Float measusrementValue, measurementTypeValue;
    Dialog measuremnetDialog;
    RecyclerView mdialogRecyclerView;
    Button mDialogClose, mDialogSave;
    ProductMeasurement myorderValues;
    DialogAdb adapter;
    //list
    ArrayList<ProductMeasurement> measurementList = new ArrayList<>();
    //main model like first second name etc for showing values on rv
    List<OrderInfoModel> myOrder = new ArrayList<>();

    //callbacks
    ClickListener mDeleteCallback;
    Menus mMenuCallback;
    MeasurementValues measurementCallback;

    public OrderNameAdb(List<OrderInfoModel> myOrder, Context contextt,
                        ClickListener mCallback,
                        Menus menu,
                        MeasurementValues measurement) {
        this.myOrder = myOrder;
        this.context = contextt;
        this.mDeleteCallback = mCallback;
        this.mMenuCallback = menu;
        this.measurementCallback = measurement;

    }

    public void addOrder(List<OrderInfoModel> myDummyCustomers) {
        myOrder.addAll(myDummyCustomers);
        Log.e("Customer_count", myOrder.size() + "");
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.order_name_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }


    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView mcustomerName, mcustomerPhone, mproductName, mRemarks, mOrderStatus;
        mcustomerName = holder.morderCustomerName;
        mcustomerPhone = holder.morderCustomerPhone;
        mproductName = holder.morderProductName;
        mRemarks = holder.mproductRemarks;
        mOrderStatus = holder.morderStatus;
        //getting values from json response
        customerFirstName = myOrder.get(listPosition).getCustomerInfo().getFirstName();
        customerLastName = myOrder.get(listPosition).getCustomerInfo().getLastName();
        customerFullName = customerFirstName + " " + customerLastName;
        //validating
        if (customerFullName != null) {
            mcustomerName.setText(customerFullName);
        }
        customerPhone = myOrder.get(listPosition).getCustomerInfo().getPhoneNumber();
        if (customerPhone != null) {
            mcustomerPhone.setText(customerPhone);
        }
        productName = myOrder.get(listPosition).getOrderProductInfoModel().getProductName();
        if (productName != null) {
            mproductName.setText(productName);
        }
        productRemarks = myOrder.get(listPosition).getRemarks();
        if (productRemarks != null) {
            mRemarks.setText("Remarks : " + productRemarks);
        }
        orderStatus = myOrder.get(listPosition).getOrderStatusInfo().getOrderStatusTypeName();
        if (orderStatus != null) {
            mOrderStatus.setText("Status : " + orderStatus);
        }

    }

    @Override
    public int getItemCount() {
        return myOrder.size();

    }

    @Override
    public void myTailorOrder(ArrayList<ProductMeasurement> tailerOrder) {
        if (tailerOrder != null) {
            measurementList = tailerOrder;
        }
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, TailorOrder {
        TextView morderCustomerName, morderCustomerPhone, morderProductName, mproductRemarks, morderStatus;
        ImageView mDelete, mMenu;
        CardView mCardView;
        ProgressBar mProgressBar;

        public MyViewHolder(View itemView) {
            super(itemView);
            mProgressBar = (ProgressBar) itemView.findViewById(R.id.progressbar);
            morderCustomerName = (TextView) itemView.findViewById(R.id.tv_order_customer_name);
            morderCustomerPhone = (TextView) itemView.findViewById(R.id.tv_order_customer_phone);
            morderProductName = (TextView) itemView.findViewById(R.id.tv_order_product_name);
            mproductRemarks = (TextView) itemView.findViewById(R.id.tv_order_remarks);
            morderStatus = (TextView) itemView.findViewById(R.id.tv_order_status);
            mDelete = (ImageView) itemView.findViewById(R.id.iv_delete_info);
            mDelete.setOnClickListener(this);
            mMenu = (ImageView) itemView.findViewById(R.id.iv_menu_info);
            mMenu.setOnClickListener(this);
            mCardView = (CardView) itemView.findViewById(R.id.cv_order);
            mCardView.setOnClickListener(this);


        }


        @Override
        public void onClick(View view) {
            int adbPosition = getAdapterPosition();


            orderId = myOrder.get(adbPosition).getOrderId();
            customerPhone = myOrder.get(adbPosition).getCustomerInfo().getPhoneNumber();

            switch (view.getId()) {
                case R.id.iv_delete_info:
                    mDeleteCallback.ItemClick(adbPosition, orderId);
                    break;
                case R.id.iv_menu_info:
                    mMenuCallback.menuItems(adbPosition, orderId, customerPhone);
                    break;
                case R.id.cv_order:
                    //clearing list for next click
                    measurementList.clear();
                    //showing dialog
                    measuremnetDialog = new Dialog(view.getContext());
                    measuremnetDialog.setContentView(R.layout.dialog_measurement);
                    mDialogClose = (Button) measuremnetDialog.findViewById(R.id.btn_dialog_cancel);
                    mDialogSave = (Button) measuremnetDialog.findViewById(R.id.btn_dialog_save);
                    mDialogClose.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            measuremnetDialog.dismiss();
                        }
                    });
                    //updating new values
                    mDialogSave.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            APIService mApiService = LoginRetrofit.getClient(context).create(APIService.class);
                            mProgressBar.setVisibility(View.VISIBLE);
                            Call<Void> updateMeasurement = mApiService.updateMeasurement(orderId, measurementList);
                            updateMeasurement.enqueue(new Callback<Void>() {
                                @Override
                                public void onResponse(Call<Void> call, Response<Void> response) {
                                    if (response.code() == 200) {
                                        mProgressBar.setVisibility(View.GONE);
                                        measuremnetDialog.dismiss();
                                        Toasts.updateToast(context);

                                    } else {
                                        switch (response.code()) {
                                            case 404:
                                                Toasts.notFound(context);
                                                break;
                                            case 204:
                                                Toasts.notFound(context);
                                                break;
                                            case 401:
                                                Toasts.unAuthorized(context);
                                                Intent gotoLogin = new Intent(context, UserLogin.class);
                                                context.startActivity(gotoLogin);
                                                ((Activity) context).finish();
                                                break;
                                            case 500:
                                                Toasts.serverError(context);
                                                break;
                                            default:
                                                Toasts.defaultError(context);
                                                break;
                                        }
                                    }
                                    Log.e("success", "" + response.code());
                                }

                                @Override
                                public void onFailure(Call<Void> call, Throwable t) {
                                    mProgressBar.setVisibility(View.GONE);
                                    measuremnetDialog.dismiss();
                                    Log.e("fail", "" + t.toString());
                                    Toasts.failureToast(context);
                                }
                            });
                        }
                    });

                    //setting title for dialog box
                    measuremnetDialog.setTitle(Html.fromHtml("<font color='#FFFFFF'>Measurement values</font>"));
                    measuremnetDialog.getWindow().setBackgroundDrawableResource(R.color.bottomBlue);
//recyler view of dialog
                    mdialogRecyclerView = (RecyclerView) measuremnetDialog.findViewById(R.id.rv_dialog_measurement);
                    RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(context);
                    mdialogRecyclerView.setLayoutManager(layoutManager);

                    if (myOrder.get(adbPosition).getProductMeasurement().size() != 0) {
                        adapter = new DialogAdb(measurementList, context, OrderNameAdb.this);
                        mdialogRecyclerView.setAdapter(adapter);
                        measuremnetDialog.show();
                    } else {
                        Toasts.toast(context, "No measurement values");
                    }

//getting values from product_measurement and adding into list for dialog adapter
                    measurementValueSize = myOrder.get(adbPosition).getProductMeasurement().size();
                    for (int i = 0; i < measurementValueSize; i++) {

                        measurementTypeId = myOrder.get(adbPosition).
                                getProductMeasurement().get(i).getMeasurementTypeId();

                        measusrementValue = myOrder.get(adbPosition).
                                getProductMeasurement().get(i).getMeasurementTypeValue();

                        measurementName = myOrder.get(adbPosition).
                                getProductMeasurement().get(i).getMeasurementTypeName();
                        orderMeasurementId = myOrder.get(adbPosition).getProductMeasurement()
                                .get(i).getOrderMeasurementId();

                        orderId = myOrder.get(adbPosition).
                                getProductMeasurement().get(i).getOrderId();


                        //parsing values from json and adding into product measurement type list
                        myorderValues = new ProductMeasurement();

                        myorderValues.setMeasurementTypeId(measurementTypeId);
                        myorderValues.setMeasurementTypeValue(measusrementValue);
                        myorderValues.setMeasurementTypeName(measurementName);
                        myorderValues.setOrderMeasurementId(orderMeasurementId);
                        myorderValues.setOrderId(orderId);

                        measurementList.add(myorderValues);
                    }


                    break;
            }

        }

        @Override
        public void myTailorOrder(ArrayList<ProductMeasurement> tailerOrder) {

        }
    }
}



