package com.m.mytailorshop.User;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.Phone;
import com.m.mytailorshop.ClickListeners.myCall;
import com.m.mytailorshop.R;
import com.m.mytailorshop.general.Toasts;

import java.util.List;

/**
 * Created by mubas on 1/5/2018.
 */

public class UserSearchAdb extends RecyclerView.Adapter<UserSearchAdb.MyViewHolder> {
    Context context;
    List<UserSearchItemModel> itemModel;
    String name, phone, business, address;
    Phone mSMSCallBack;
    myCall mCallBack;

    public UserSearchAdb(Context context, List<UserSearchItemModel> myItem, Phone msmsCallBack) {
        this.context = context;
        this.itemModel = myItem;
        mSMSCallBack = msmsCallBack;


    }

    public void addSearchItems(List<UserSearchItemModel> myDummyList) {
        itemModel.addAll(myDummyList);
        Log.e("searchSize", "" + itemModel.size());
    }


    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.user_search_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView tailorName = holder.mTailorName;
        TextView tailorPhone = holder.mTailorPhone;
        TextView tailorBusiness = holder.mTailorBusiness;
        TextView tailorAddress = holder.mTailorAddress;

//        tailorName=itemModel.get(listPosition).t
        phone = itemModel.get(listPosition).getBusinessPhoneNumber2();
        business = itemModel.get(listPosition).getBusinessName();
        address = itemModel.get(listPosition).getBusinessStreetAddress();

        if (phone != null) {
            tailorPhone.setText(phone);
        }
        if (business != null) {
            tailorBusiness.setText(business);
        }
        if (address != null) {
            tailorAddress.setText(address);
        }


    }


    @Override
    public int getItemCount() {
        Log.e("count", "" + itemModel.size());
        return itemModel.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView mTailorName, mTailorPhone, mTailorBusiness, mTailorAddress;
        ImageView mMessage, mCall;

        public MyViewHolder(View itemView) {
            super(itemView);

            mTailorName = (TextView) itemView.findViewById(R.id.tv_tailor_name);
            mTailorPhone = (TextView) itemView.findViewById(R.id.user_tailor_phone);
            mTailorBusiness = (TextView) itemView.findViewById(R.id.user_tailor_business);
            mTailorAddress = (TextView) itemView.findViewById(R.id.user_tailor_address);
            mMessage = (ImageView) itemView.findViewById(R.id.iv_user_message);
            mMessage.setOnClickListener(this);
            mCall = (ImageView) itemView.findViewById(R.id.iv_user_call);
            mCall.setOnClickListener(this);


        }


        @Override
        public void onClick(View view) {
            phone = itemModel.get(getAdapterPosition()).getBusinessPhoneNumber2();
            switch (view.getId()) {

                case R.id.iv_user_message:
                    if (phone != null) {
                        mSMSCallBack.sendPhone(0, phone);
                    } else {
                        Toasts.toast(context, "Tailor has no phone number");
                    }
                    break;
                case R.id.iv_user_call:


                    Intent intent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + phone));
                    if (ContextCompat.checkSelfPermission(view.getContext(),
                            Manifest.permission.CALL_PHONE)
                            != PackageManager.PERMISSION_GRANTED) {

                        ActivityCompat.requestPermissions((Activity) context,
                                new String[]{Manifest.permission.CALL_PHONE},
                                1);
                    } else {
                        //You already have permission
                        try {
                            view.getContext().startActivity(intent);
                        } catch (SecurityException e) {
                            e.printStackTrace();
                        }


                    }


                    break;
            }
        }


    }
}

