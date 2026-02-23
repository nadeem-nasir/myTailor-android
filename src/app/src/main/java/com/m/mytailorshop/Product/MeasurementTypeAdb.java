package com.m.mytailorshop.Product;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.m.mytailorshop.ClickListeners.MeasurementValues;
import com.m.mytailorshop.ClickListeners.Tests1;
import com.m.mytailorshop.R;

import java.util.ArrayList;
import java.util.Iterator;

public class MeasurementTypeAdb extends RecyclerView.Adapter<MeasurementTypeAdb.MyViewHolder> {
    Context context;
    MainMeasuremntType measuremntTypeList;
    ArrayList<MeasuremntInterfaceModel> listItemData = new ArrayList<>();
    MeasuremntInterfaceModel listItmeModel;
    Tests1 mCallback;
    String measurementName;
    int measurementId, productId, tailorId;
    boolean isSelected = false;

    public MeasurementTypeAdb(MainMeasuremntType measuremntTypeList, Context context, Tests1 mItem) {
        this.context = context;
        this.measuremntTypeList = measuremntTypeList;
        this.mCallback = mItem;

    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.measurement_type_item_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
//       measurement Name values
        measurementName = measuremntTypeList.getResults().get(listPosition).getMeasurementTypeName();
        //checkbox values
        isSelected = measuremntTypeList.getResults().get(listPosition).getSelected();

        final TextView textViewID = holder.tvMeasurementType;
        final CheckBox checkBox = holder.mCheckBox;

        if (measurementName != null) {
            textViewID.setText(measurementName);
        }
        //saving state of checked check box
        final MeasurementTypeModel myPosition = measuremntTypeList.getResults().get(listPosition);
        checkBox.setOnCheckedChangeListener(null);
        checkBox.setChecked(myPosition.isChecked());

        //saving the state of currently checked check box
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int id = buttonView.getId();
                myPosition.setChecked(isChecked);
                if (id == R.id.cb_measurement_type) {
                    if (checkBox.isChecked()) {
                        isSelected = true;
                        measurementId = measuremntTypeList.getResults().get(listPosition).getMeasurementTypeId();
                        tailorId = measuremntTypeList.getResults().get(listPosition).tailorIdentityUserId;
                        productId = measuremntTypeList.getResults().get(listPosition).getProductId();
                        measurementName = measuremntTypeList.getResults().get(listPosition).getMeasurementTypeName();
                        listItmeModel = new MeasuremntInterfaceModel(tailorId, productId, measurementId, measurementName, isSelected);
                        //adding into list of checked box values
                        listItemData.add(listItmeModel);
                        mCallback.test(listItemData);
                        Log.e("check", listItemData.size() + "");

                    } else {

                        isSelected = false;
                        //removing from list if uncheck after check
                        measurementId = measuremntTypeList.getResults().get(listPosition).getMeasurementTypeId();
                        Iterator itr = listItemData.iterator();
                        MeasuremntInterfaceModel removeMeasurementId = null;

                        for(Iterator<MeasuremntInterfaceModel> it=listItemData.iterator();it.hasNext();){
                            removeMeasurementId = it.next();

                            if (removeMeasurementId.getMeasurementTypeId() == measurementId) {
                                it.remove();
                                Log.e("checkout", "" + listItemData.size() + isSelected + myPosition.getMeasurementTypeName());
                                Log.e("remove", removeMeasurementId + "");
                            }

                        }

//                        MeasuremntInterfaceModel removeMeasurementId = null;
//                        while (itr.hasNext()) {
//                            removeMeasurementId = (MeasuremntInterfaceModel) itr.next();
//
//                            if (removeMeasurementId.getMeasurementTypeId() == measurementId) {
//                                listItemData.remove(removeMeasurementId);
//                                Log.e("checkout", "" + listItemData.size() + isSelected + myPosition.getMeasurementTypeName());
//                                Log.e("remove", removeMeasurementId + "");
//                            }
//                        }
                    }
                }
            }
        });
        if (isSelected) {
            checkBox.setChecked(true);
        }
    }

    @Override
    public int getItemCount() {
        return measuremntTypeList.getResults().size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView tvMeasurementType;
        CheckBox mCheckBox;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tvMeasurementType = (TextView) itemView.findViewById(R.id.measurement_type_name);
            this.mCheckBox = (CheckBox) itemView.findViewById(R.id.cb_measurement_type);
        }


    }
}


