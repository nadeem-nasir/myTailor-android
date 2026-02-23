package com.m.mytailorshop.User;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 9/14/2018.
 */

public class UserProfileModel {
    @SerializedName("identityUserId")
    @Expose
    private int identityUserId;
    @SerializedName("phoneNumber2")
    @Expose
    private String phoneNumber2;
    @SerializedName("phoneNumber3")
    @Expose
    private String phoneNumber3;
    @SerializedName("streetName")
    @Expose
    private String streetName;

    public int getIdentityUserId() {
        return identityUserId;
    }

    public void setIdentityUserId(int identityUserId) {
        this.identityUserId = identityUserId;
    }

    public String getPhoneNumber2() {
        return phoneNumber2;
    }

    public void setPhoneNumber2(String phoneNumber2) {
        this.phoneNumber2 = phoneNumber2;
    }

    public String getPhoneNumber3() {
        return phoneNumber3;
    }

    public void setPhoneNumber3(String phoneNumber3) {
        this.phoneNumber3 = phoneNumber3;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public boolean getSex() {
        return sex;
    }

    public void setSex(boolean sex) {
        this.sex = sex;
    }

    @SerializedName("postalCode")
    @Expose
    private String postalCode;
    @SerializedName("countryId")
    @Expose
    private int countryId;
    @SerializedName("sex")
    @Expose
    private boolean sex;


}
