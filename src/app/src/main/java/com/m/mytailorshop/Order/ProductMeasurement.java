
package com.m.mytailorshop.Order;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ProductMeasurement {


    @SerializedName("measurementTypeId")
    @Expose
    private Integer measurementTypeId;
    @SerializedName("measurementTypeName")
    @Expose
    private String measurementTypeName;
    @SerializedName("measurementTypeValue")
    @Expose
    private Float measurementTypeValue;

    @SerializedName("orderMeasurementId")
    @Expose
    private Integer orderMeasurementId;
    @SerializedName("orderId")
    @Expose
    private Integer orderId;

    public ProductMeasurement() {
    }

    public ProductMeasurement(int measurementTypeId, Float measurementTypeValue, int orderMeasurementId,
                              int orderId,String measurementName) {

    }

//    public ProductMeasurement(int measurementTypeId, Float measusrementValue, String measurementName) {
//    }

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

    public Integer getMeasurementTypeId() {
        return measurementTypeId;
    }

    public void setMeasurementTypeId(Integer measurementTypeId) {
        this.measurementTypeId = measurementTypeId;
    }

    public String getMeasurementTypeName() {
        return measurementTypeName;
    }

    public void setMeasurementTypeName(String measurementTypeName) {
        this.measurementTypeName = measurementTypeName;
    }

    public Float getMeasurementTypeValue() {
        return measurementTypeValue;
    }

    public float setMeasurementTypeValue(Float measurementTypeValue) {
        this.measurementTypeValue = measurementTypeValue;
        return measurementTypeValue;
    }

}
