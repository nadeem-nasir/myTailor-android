
package com.m.mytailorshop.Order;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class TailorOrderMeasurement {


    @SerializedName("measurementTypeId")
    @Expose
    private Integer measurementTypeId;
    @SerializedName("measurementTypeValue")
    @Expose
    private Float measurementTypeValue;
    @SerializedName("orderMeasurementId")
    @Expose
    private Integer orderMeasurementId;
    @SerializedName("orderId")
    @Expose
    private Integer orderId;
    @SerializedName("measurementTypeName")
    @Expose
    private String measurementTypeName;

    public TailorOrderMeasurement(Integer measurementTypeId,
                                  Float measurementTypeValue,
                                  Integer orderMeasurementId,
                                  Integer orderId,
                                  String measurementTypeName) {
        this.measurementTypeId = measurementTypeId;
        this.measurementTypeValue = measurementTypeValue;
        this.orderMeasurementId = orderMeasurementId;
        this.orderId = orderId;
        this.measurementTypeName = measurementTypeName;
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

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getMeasurementTypeName() {
        return measurementTypeName;
    }

    public void setMeasurementTypeName(String measurementTypeName) {
        this.measurementTypeName = measurementTypeName;
    }

}
