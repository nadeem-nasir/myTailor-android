
package com.m.mytailorshop.Order;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UpdateMeasurementMainModel {


    @SerializedName("orderMeasurementId")
    @Expose
    private Integer orderMeasurementId;
    @SerializedName("measurementTypeId")
    @Expose
    private Integer measurementTypeId;
    @SerializedName("measurementTypeValue")
    @Expose
    private Float measurementTypeValue;

    public UpdateMeasurementMainModel(Integer measurementTypeId, Float measurementTypeValue, Integer orderMeasurementId) {
        this.measurementTypeId = measurementTypeId;
        this.measurementTypeValue = measurementTypeValue;
        this.orderMeasurementId = orderMeasurementId;
    }



    public Integer getMeasurementTypeId() {
        return measurementTypeId;
    }

    public void setMeasurementTypeId(Integer measurementTypeId) {
        this.measurementTypeId = measurementTypeId;
    }

    public Float getMeasurementTypeValue() {
        return measurementTypeValue;
    }

    public void setMeasurementTypeValue(Float measurementTypeValue) {
        this.measurementTypeValue = measurementTypeValue;
    }

    public Integer getOrderMeasurementId() {
        return orderMeasurementId;
    }

    public void setOrderMeasurementId(Integer orderMeasurementId) {
        this.orderMeasurementId = orderMeasurementId;
    }

}
