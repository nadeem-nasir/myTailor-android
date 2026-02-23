
package com.m.mytailorshop.Measurment;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class MeasurementName {

    @SerializedName("measurementTypeId")
    @Expose
    private Integer measurementTypeId;
    @SerializedName("measurementTypeName")
    @Expose
    private String measurementTypeName;
    @SerializedName("tailorIdentityUserId")
    @Expose
    private int tailorIdentityUserId;

    public int getTailorIdentityUserId() {
        return tailorIdentityUserId;
    }

    public void setTailorIdentityUserId(int tailorIdentityUserId) {
        this.tailorIdentityUserId = tailorIdentityUserId;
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

}
