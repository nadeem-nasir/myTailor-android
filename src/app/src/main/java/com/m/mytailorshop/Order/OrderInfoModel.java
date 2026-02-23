
package com.m.mytailorshop.Order;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class OrderInfoModel {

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
    @SerializedName("createdDateTime")
    @Expose
    private String createdDateTime;
    @SerializedName("deliveryDateTime")
    @Expose
    private String deliveryDateTime;
    @SerializedName("customerInfo")
    @Expose
    private OrderCustomerInfoModel customerInfo;
    @SerializedName("productInfo")
    @Expose
    OrderProductInfoModel orderProductInfoModel;
    @SerializedName("orderStatusInfo")
    @Expose
    OrderStatusInfo OrderStatusInfo;

    @SerializedName("productMeasurement")
    @Expose
    private List<ProductMeasurement> productMeasurement = null;

    public List<ProductMeasurement> getProductMeasurement() {
        return productMeasurement;
    }

    public void setProductMeasurement(List<ProductMeasurement> productMeasurement) {
        this.productMeasurement = productMeasurement;
    }

    public OrderProductInfoModel getOrderProductInfoModel() {
        return orderProductInfoModel;
    }

    public void setOrderProductInfoModel(OrderProductInfoModel orderProductInfoModel) {
        this.orderProductInfoModel = orderProductInfoModel;
    }

    public com.m.mytailorshop.Order.OrderStatusInfo getOrderStatusInfo() {
        return OrderStatusInfo;
    }

    public void setOrderStatusInfo(com.m.mytailorshop.Order.OrderStatusInfo orderStatusInfo) {
        OrderStatusInfo = orderStatusInfo;
    }

//    public List<OrderTailorOrderMeasurementInfo> getOrderTailorOrderMeasurementInfos() {
//        return orderTailorOrderMeasurementInfos;
//    }
//
//    public void setOrderTailorOrderMeasurementInfos(List<OrderTailorOrderMeasurementInfo> orderTailorOrderMeasurementInfos) {
//        this.orderTailorOrderMeasurementInfos = orderTailorOrderMeasurementInfos;
//    }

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

    public String getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public String getDeliveryDateTime() {
        return deliveryDateTime;
    }

    public void setDeliveryDateTime(String deliveryDateTime) {
        this.deliveryDateTime = deliveryDateTime;
    }

    public OrderCustomerInfoModel getCustomerInfo() {
        return customerInfo;
    }

    public void setCustomerInfo(OrderCustomerInfoModel customerInfo) {
        this.customerInfo = customerInfo;
    }

}
