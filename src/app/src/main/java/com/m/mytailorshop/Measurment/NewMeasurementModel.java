
package com.m.mytailorshop.Measurment;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class NewMeasurementModel {

    @SerializedName("measurementTypeId")
    @Expose
    private Integer measurementTypeId;
    @SerializedName("measurementTypeName")
    @Expose
    private String measurementTypeName;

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
