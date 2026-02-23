
package com.m.mytailorshop.Product;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class MeasurementTypeModel {


    //holding the position of check box on recyclerview
    boolean isChecked;

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }
    public boolean getChecked(){
        return isChecked;
    };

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


    public int getTailorIdentityUserId() {
        return tailorIdentityUserId;
    }

    public void setTailorIdentityUserId(int tailorIdentityUserId) {
        this.tailorIdentityUserId = tailorIdentityUserId;
    }


    public MeasurementTypeModel(Integer productId, Integer measurementTypeId, String measurementTypeName, Boolean isSelected) {
        this.productId = productId;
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
