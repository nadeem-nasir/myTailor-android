package com.m.mytailorshop.Worker;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.UpdateWorker;
import com.m.mytailorshop.Customer.CustomerNameListModel;
import com.m.mytailorshop.R;
import com.m.mytailorshop.Rest.ClickListener;
import com.m.mytailorshop.general.Toasts;

import java.util.ArrayList;

/**
 * Created by mubas on 1/5/2018.
 */

public class WorkerNameAdb extends RecyclerView.Adapter<WorkerNameAdb.MyViewHolder> {
    Context context;
    ArrayList<WorkerNameModel> allWokerNames;
    private ClickListener mCallback;
    private UpdateWorker mCallbackWorker;
    int workerId, tailorIdentityUserId;
    String firstName;
    String lastName, fullName;
    String phoneNumber1, email, phoneNumber2, creationDate;


    public WorkerNameAdb(ArrayList<WorkerNameModel> allWokerNames, Context context,
                         ClickListener mItem, UpdateWorker worker) {
        this.context = context;
        this.allWokerNames = allWokerNames;
        this.mCallback = mItem;
        this.mCallbackWorker = worker;
        // mUpdateProduct = updateProduct;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.worker_name_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView tv_name = holder.tv_workerName;
        TextView tv_phone = holder.tv_workerEmail;
        TextView tv_email = holder.tv_workerPhone;
        firstName = allWokerNames.get(listPosition).getFirstName();
        lastName = allWokerNames.get(listPosition).getLastName();
        phoneNumber1 = allWokerNames.get(listPosition).getPhoneNumber1();
        email = allWokerNames.get(listPosition).getEmail();
        fullName = firstName + " " + lastName;
        if (fullName != null) {
            tv_name.setText(fullName);
        }
        if (phoneNumber1 != null) {
            tv_phone.setText(phoneNumber1);
        }
        if (email != null) {
            tv_email.setText(email);
        }
    }

    @Override
    public int getItemCount() {
//        Log.e("Size", "size " + customerNames.getResults().size());
        return allWokerNames.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView tv_workerName, tv_workerPhone, tv_workerEmail;
        Button mDeleteProduct, mEditProduct;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tv_workerName = (TextView) itemView.findViewById(R.id.worker_name);
            this.tv_workerEmail = (TextView) itemView.findViewById(R.id.worker_email);
            this.tv_workerPhone = (TextView) itemView.findViewById(R.id.worker_phone);
            this.mEditProduct = (Button) itemView.findViewById(R.id.btn_worker_edit);
            mEditProduct.setOnClickListener(this);
            mDeleteProduct = (Button) itemView.findViewById(R.id.btn_worker_delete);
            mDeleteProduct.setOnClickListener(this);
        }


        @Override
        public void onClick(View view) {
            int adbPosition = getAdapterPosition();
            int viewPosition = view.getId();
            if (allWokerNames.get(adbPosition).getWorkerIdentityUserId() != 0) {
                workerId = allWokerNames.get(adbPosition).getWorkerIdentityUserId();
            }
            if (allWokerNames.get(adbPosition).getFirstName() != null) {
                firstName = allWokerNames.get(adbPosition).getFirstName();
            }
            if (allWokerNames.get(adbPosition).getLastName() != null) {
                lastName = allWokerNames.get(adbPosition).getLastName();
            }
            if (allWokerNames.get(adbPosition).getEmail() != null) {
                email = allWokerNames.get(adbPosition).getEmail();
            }
            if (allWokerNames.get(adbPosition).getPhoneNumber1() != null) {
                phoneNumber1 = allWokerNames.get(adbPosition).getPhoneNumber1();
            }
            if (allWokerNames.get(adbPosition).getPhoneNumber2() != null) {
                phoneNumber2 = allWokerNames.get(adbPosition).getPhoneNumber2();
            }
            if (allWokerNames.get(adbPosition).getCreatedDateTime() != null) {
                creationDate = allWokerNames.get(adbPosition).getCreatedDateTime().substring(0, 10);
            }
            if (allWokerNames.get(adbPosition).getTailorIdentityUserId() != 0) {
                tailorIdentityUserId = allWokerNames.get(adbPosition).getTailorIdentityUserId();
            }
            switch (viewPosition) {
                case R.id.btn_worker_edit:
                    mCallbackWorker.updateMyWorker(workerId, firstName, lastName, email,
                            phoneNumber1, phoneNumber2, creationDate, tailorIdentityUserId);
//                    Toasts.toast(view.getContext(), "edit");
                    break;
                case R.id.btn_worker_delete:
                    mCallback.ItemClick(adbPosition, workerId);
//                    Toasts.toast(view.getContext(), "Delete");
                    break;
            }


        }


    }
}



