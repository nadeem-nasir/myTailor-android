
package com.m.mytailorshop.Order;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class MainProductMain {

    @SerializedName("productId")
    @Expose
    private Integer productId;
    @SerializedName("productName")
    @Expose
    private String productName;
    @SerializedName("productMeasurement")
    @Expose
    private List<ProductMeasurement> productMeasurement = null;

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public List<ProductMeasurement> getProductMeasurement() {
        return productMeasurement;
    }

    public void setProductMeasurement(List<ProductMeasurement> productMeasurement) {
        this.productMeasurement = productMeasurement;
    }

}
