package com.m.mytailorshop.Home;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 10/10/2018.
 */

public class AdminModel {
    public Integer getNumberOfMonth() {
        return numberOfMonth;
    }

    public void setNumberOfMonth(Integer numberOfMonth) {
        this.numberOfMonth = numberOfMonth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @SerializedName("numberOfMonth")
    @Expose
    private Integer numberOfMonth;

    @SerializedName("email")
    @Expose
    private String  email;
}
