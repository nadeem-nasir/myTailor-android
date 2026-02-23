
package com.m.mytailorshop.Order;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class OrderCustomerInfoModel {

    @SerializedName("customerId")
    @Expose
    private Integer customerId;
    @SerializedName("firstName")
    @Expose
    private String firstName;
    @SerializedName("lastName")
    @Expose
    private String lastName;
    @SerializedName("phoneNumber")
    @Expose
    private String phoneNumber;
    @SerializedName("customerType")
    @Expose
    private Integer customerType;
    @SerializedName("tailorIdentityUserId")
    @Expose
    private Integer tailorIdentityUserId;

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Integer getCustomerType() {
        return customerType;
    }

    public void setCustomerType(Integer customerType) {
        this.customerType = customerType;
    }

    public Integer getTailorIdentityUserId() {
        return tailorIdentityUserId;
    }

    public void setTailorIdentityUserId(Integer tailorIdentityUserId) {
        this.tailorIdentityUserId = tailorIdentityUserId;
    }

}
