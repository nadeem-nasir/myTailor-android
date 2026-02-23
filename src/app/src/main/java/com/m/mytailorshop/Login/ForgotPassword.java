
package com.m.mytailorshop.Login;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ForgotPassword {
    @SerializedName("ClientId")
    @Expose
    private String clientId;
    @SerializedName("ClientSecret")
    @Expose
    private String clientSecret;
    @SerializedName("Email")
    @Expose
    private String email;

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
