
package com.m.mytailorshop.firebase;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UserDeviceIdModel {

    @SerializedName("userDeviceIdLocal")
    @Expose
    private Integer userDeviceIdLocal;
    @SerializedName("userDeviceRegistrationId")
    @Expose
    private String userDeviceRegistrationId;
    @SerializedName("identityUserId")
    @Expose
    private Integer identityUserId;
    @SerializedName("userTypesId")
    @Expose
    private Integer userTypesId;
    @SerializedName("userDevicePhoneName")
    @Expose
    private String userDevicePhoneName;
    @SerializedName("userId")
    @Expose
    private Integer userId;
    @SerializedName("userDeviceRegistrationDate")
    @Expose
    private String userDeviceRegistrationDate;
    @SerializedName("userPhoneNumber")
    @Expose
    private String userPhoneNumber;
    @SerializedName("userDeviceTypeId")
    @Expose
    private Integer userDeviceTypeId;

    public Integer getUserDeviceIdLocal() {
        return userDeviceIdLocal;
    }

    public void setUserDeviceIdLocal(Integer userDeviceIdLocal) {
        this.userDeviceIdLocal = userDeviceIdLocal;
    }

    public String getUserDeviceRegistrationId() {
        return userDeviceRegistrationId;
    }

    public void setUserDeviceRegistrationId(String userDeviceRegistrationId) {
        this.userDeviceRegistrationId = userDeviceRegistrationId;
    }

    public Integer getIdentityUserId() {
        return identityUserId;
    }

    public void setIdentityUserId(Integer identityUserId) {
        this.identityUserId = identityUserId;
    }

    public Integer getUserTypesId() {
        return userTypesId;
    }

    public void setUserTypesId(Integer userTypesId) {
        this.userTypesId = userTypesId;
    }

    public String getUserDevicePhoneName() {
        return userDevicePhoneName;
    }

    public void setUserDevicePhoneName(String userDevicePhoneName) {
        this.userDevicePhoneName = userDevicePhoneName;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserDeviceRegistrationDate() {
        return userDeviceRegistrationDate;
    }

    public void setUserDeviceRegistrationDate(String userDeviceRegistrationDate) {
        this.userDeviceRegistrationDate = userDeviceRegistrationDate;
    }

    public String getUserPhoneNumber() {
        return userPhoneNumber;
    }

    public void setUserPhoneNumber(String userPhoneNumber) {
        this.userPhoneNumber = userPhoneNumber;
    }

    public Integer getUserDeviceTypeId() {
        return userDeviceTypeId;
    }

    public void setUserDeviceTypeId(Integer userDeviceTypeId) {
        this.userDeviceTypeId = userDeviceTypeId;
    }

}
