
package com.m.mytailorshop.Worker;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UpdateWorkerModel {

    @SerializedName("workerIdentityUserId")
    @Expose
    private Integer workerIdentityUserId;
    @SerializedName("firstName")
    @Expose
    private String firstName;
    @SerializedName("lastName")
    @Expose
    private String lastName;
    @SerializedName("email")
    @Expose
    private String email;
    @SerializedName("phoneNumber1")
    @Expose
    private String phoneNumber1;
    @SerializedName("phoneNumber2")
    @Expose
    private String phoneNumber2;
    @SerializedName("createdDateTime")
    @Expose
    private String createdDateTime;
    @SerializedName("tailorIdentityUserId")
    @Expose
    private Integer tailorIdentityUserId;

    public Integer getWorkerIdentityUserId() {
        return workerIdentityUserId;
    }

    public void setWorkerIdentityUserId(Integer workerIdentityUserId) {
        this.workerIdentityUserId = workerIdentityUserId;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber1() {
        return phoneNumber1;
    }

    public void setPhoneNumber1(String phoneNumber1) {
        this.phoneNumber1 = phoneNumber1;
    }

    public String getPhoneNumber2() {
        return phoneNumber2;
    }

    public void setPhoneNumber2(String phoneNumber2) {
        this.phoneNumber2 = phoneNumber2;
    }

    public String getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public Integer getTailorIdentityUserId() {
        return tailorIdentityUserId;
    }

    public void setTailorIdentityUserId(Integer tailorIdentityUserId) {
        this.tailorIdentityUserId = tailorIdentityUserId;
    }

}
