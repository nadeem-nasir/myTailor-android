
package com.m.mytailorshop.Order;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class OrderStatusInfo {

    @SerializedName("orderStatusTypeId")
    @Expose
    private Integer orderStatusTypeId;
    @SerializedName("orderStatusTypeName")
    @Expose
    private String orderStatusTypeName;

    public Integer getOrderStatusTypeId() {
        return orderStatusTypeId;
    }

    public void setOrderStatusTypeId(Integer orderStatusTypeId) {
        this.orderStatusTypeId = orderStatusTypeId;
    }

    public String getOrderStatusTypeName() {
        return orderStatusTypeName;
    }

    public void setOrderStatusTypeName(String orderStatusTypeName) {
        this.orderStatusTypeName = orderStatusTypeName;
    }

}
