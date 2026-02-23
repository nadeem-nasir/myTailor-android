
package com.m.mytailorshop.Profile;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ProfileModel {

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
    @SerializedName("travelingTailor")
    @Expose
    private Boolean travelingTailor;
    @SerializedName("homeAppointment")
    @Expose
    private Boolean homeAppointment;
    @SerializedName("maleGarments")
    @Expose
    private Boolean maleGarments;
    @SerializedName("femaleGarments")
    @Expose
    private Boolean femaleGarments;
    @SerializedName("childGarments")
    @Expose
    private Boolean childGarments;
    @SerializedName("tailorSex")
    @Expose
    private Boolean tailorSex;
    @SerializedName("location")
    @Expose
    private String location;
    @SerializedName("countryId")
    @Expose
    private Integer countryId;
    @SerializedName("businessAboutUsText")
    @Expose
    private String businessAboutUsText;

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

    public Boolean getTravelingTailor() {
        return travelingTailor;
    }

    public void setTravelingTailor(Boolean travelingTailor) {
        this.travelingTailor = travelingTailor;
    }

    public Boolean getHomeAppointment() {
        return homeAppointment;
    }

    public void setHomeAppointment(Boolean homeAppointment) {
        this.homeAppointment = homeAppointment;
    }

    public Boolean getMaleGarments() {
        return maleGarments;
    }

    public void setMaleGarments(Boolean maleGarments) {
        this.maleGarments = maleGarments;
    }

    public Boolean getFemaleGarments() {
        return femaleGarments;
    }

    public void setFemaleGarments(Boolean femaleGarments) {
        this.femaleGarments = femaleGarments;
    }

    public Boolean getChildGarments() {
        return childGarments;
    }

    public void setChildGarments(Boolean childGarments) {
        this.childGarments = childGarments;
    }

    public Boolean getTailorSex() {
        return tailorSex;
    }

    public void setTailorSex(Boolean tailorSex) {
        this.tailorSex = tailorSex;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public String getBusinessAboutUsText() {
        return businessAboutUsText;
    }

    public void setBusinessAboutUsText(String businessAboutUsText) {
        this.businessAboutUsText = businessAboutUsText;
    }

}
