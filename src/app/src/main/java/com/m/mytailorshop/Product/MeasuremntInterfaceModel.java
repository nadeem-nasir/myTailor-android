
package com.m.mytailorshop.Product;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class MeasuremntInterfaceModel {
    @SerializedName("productId")
    @Expose
    public Integer productId;
    @SerializedName("measurementTypeId")
    @Expose
    public Integer measurementTypeId;
    @SerializedName("measurementTypeName")
    @Expose
    public String measurementTypeName;

    @SerializedName("isSelected")
    @Expose
    public Boolean isSelected;
    @SerializedName("tailorIdentityUserId")
    @Expose
    public int tailorIdentityUserId;

    public MeasuremntInterfaceModel(boolean isSelected, int tailorId, int productId, int measurementId, String measurementName) {
        this.productId = productId;
        this.isSelected = isSelected;
        this.tailorIdentityUserId = tailorId;
        this.measurementTypeId = measurementId;
        this.measurementTypeName = measurementName;
    }

    public int getTailorIdentityUserId() {
        return tailorIdentityUserId;
    }

    public void setTailorIdentityUserId(int tailorIdentityUserId) {
        this.tailorIdentityUserId = tailorIdentityUserId;
    }


    public MeasuremntInterfaceModel(int tailorIdentityUserIds, Integer productId, Integer measurementTypeId, String measurementTypeName, Boolean isSelected) {
        this.productId = productId;
        this.isSelected = isSelected;
        this.tailorIdentityUserId = tailorIdentityUserIds;
        this.measurementTypeId = measurementTypeId;
        this.measurementTypeName = measurementTypeName;
        this.isSelected = isSelected;
    }


    public Boolean getSelected() {
        return isSelected;
    }

    public void setSelected(Boolean selected) {
        isSelected = selected;
    }


    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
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

    public Boolean getIsSelected() {
        return isSelected;
    }

    public void setIsSelected(Boolean isSelected) {
        this.isSelected = isSelected;
    }

}
