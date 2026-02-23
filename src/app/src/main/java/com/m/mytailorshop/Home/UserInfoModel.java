package com.m.mytailorshop.Home;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 9/8/2018.
 */

public class UserInfoModel {

    @SerializedName("currentUserFirstName")
    @Expose
    String currentUserFirstName;

    @SerializedName("currentUserLastName")
    @Expose
    String currentUserLastName;
    @SerializedName("currentUserUsername")
    @Expose
    String currentUserUsername;

    @SerializedName("currentUserEmail")
    @Expose
    String currentUserEmail;

    @SerializedName("currentUserPhoneNumber1")
    @Expose
    String currentUserPhoneNumber1;

    @SerializedName("currentUserPhoneNumber2")
    @Expose
    String currentUserPhoneNumber2;

    @SerializedName("currentUserExpiryDateTime")
    @Expose
    String currentUserExpiryDateTime;

    @SerializedName("currentUserIsTailor")
    @Expose
    boolean currentUserIsTailor;
    @SerializedName("currentUserIsTailorworker")
    @Expose
    boolean currentUserIsTailorWorker;
    @SerializedName("currentUserIsUser")
    @Expose
    boolean currentUserIsUser;


    public boolean isCurrentUserIsAdmin() {
        return currentUserIsAdmin;
    }

    public void setCurrentUserIsAdmin(boolean currentUserIsAdmin) {
        this.currentUserIsAdmin = currentUserIsAdmin;
    }

    @SerializedName("currentUserIsAdmin")
    @Expose
    boolean currentUserIsAdmin;

}
