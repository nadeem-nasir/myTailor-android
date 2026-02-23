
package com.m.mytailorshop.User;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UserSearchItemModel {

    @SerializedName("identityUserId")
    @Expose
    private Integer identityUserId;
    @SerializedName("businessPhoneNumber2")
    @Expose
    private String businessPhoneNumber2;
    @SerializedName("businessPhoneNumber3")
    @Expose
    private String businessPhoneNumber3;
    @SerializedName("businessName")
    @Expose
    private String businessName;
    @SerializedName("businessStreetAddress")
    @Expose
    private String businessStreetAddress;
    @SerializedName("businessPostCode")
    @Expose
    private String businessPostCode;
    @SerializedName("businessWebsite")
    @Expose
    private String businessWebsite;
    @SerializedName("businessFacebookPage")
    @Expose
    private String businessFacebookPage;
    @SerializedName("businessDescriptions")
    @Expose
    private String businessDescriptions;

    public Integer getIdentityUserId() {
        return identityUserId;
    }

    public void setIdentityUserId(Integer identityUserId) {
        this.identityUserId = identityUserId;
    }

    public String getBusinessPhoneNumber2() {
        return businessPhoneNumber2;
    }

    public void setBusinessPhoneNumber2(String businessPhoneNumber2) {
        this.businessPhoneNumber2 = businessPhoneNumber2;
    }

    public String getBusinessPhoneNumber3() {
        return businessPhoneNumber3;
    }

    public void setBusinessPhoneNumber3(String businessPhoneNumber3) {
        this.businessPhoneNumber3 = businessPhoneNumber3;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getBusinessStreetAddress() {
        return businessStreetAddress;
    }

    public void setBusinessStreetAddress(String businessStreetAddress) {
        this.businessStreetAddress = businessStreetAddress;
    }

    public String getBusinessPostCode() {
        return businessPostCode;
    }

    public void setBusinessPostCode(String businessPostCode) {
        this.businessPostCode = businessPostCode;
    }

    public String getBusinessWebsite() {
        return businessWebsite;
    }

    public void setBusinessWebsite(String businessWebsite) {
        this.businessWebsite = businessWebsite;
    }

    public String getBusinessFacebookPage() {
        return businessFacebookPage;
    }

    public void setBusinessFacebookPage(String businessFacebookPage) {
        this.businessFacebookPage = businessFacebookPage;
    }

    public String getBusinessDescriptions() {
        return businessDescriptions;
    }

    public void setBusinessDescriptions(String businessDescriptions) {
        this.businessDescriptions = businessDescriptions;
    }
}
