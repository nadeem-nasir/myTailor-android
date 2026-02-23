
package com.m.mytailorshop.Order;

import java.util.List;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class TailorOrderCreateViewModel {

    @SerializedName("orderId")
    @Expose
    private Integer orderId;
    @SerializedName("tailorIdentityUserId")
    @Expose
    private Integer tailorIdentityUserId;
    @SerializedName("customerId")
    @Expose
    private Integer customerId;
    @SerializedName("orderStatus")
    @Expose
    private Integer orderStatus;
    @SerializedName("productId")
    @Expose
    private Integer productId;
    @SerializedName("remarks")
    @Expose
    private String remarks;
    @SerializedName("deliveryDateTime")
    @Expose
    private String deliveryDateTime;

    public List<ProductMeasurement> getProductMeasurement() {
        return productMeasurement;
    }

    public void setProductMeasurement(List<ProductMeasurement> productMeasurement) {
        this.productMeasurement = productMeasurement;
    }

    @SerializedName("ProductMeasurement")
    @Expose
    private List<ProductMeasurement> productMeasurement = null;


    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getTailorIdentityUserId() {
        return tailorIdentityUserId;
    }

    public void setTailorIdentityUserId(Integer tailorIdentityUserId) {
        this.tailorIdentityUserId = tailorIdentityUserId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public Integer getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(Integer orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getDeliveryDateTime() {
        return deliveryDateTime;
    }

    public void setDeliveryDateTime(String deliveryDateTime) {
        this.deliveryDateTime = deliveryDateTime;
    }


}
