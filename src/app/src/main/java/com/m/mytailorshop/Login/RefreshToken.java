package com.m.mytailorshop.Login;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 9/11/2018.
 */

public class RefreshToken {

    @SerializedName("scope")
    @Expose
    private String scope;
    @SerializedName("grant_type")
    @Expose
    private String grant_type;
    @SerializedName("client_id")
    @Expose
    private String client_id;

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getGrant_type() {
        return grant_type;
    }

    public void setGrant_type(String grant_type) {
        this.grant_type = grant_type;
    }

    public String getClient_id() {
        return client_id;
    }

    public void setClient_id(String client_id) {
        this.client_id = client_id;
    }

    public String getRefresh_token() {
        return refresh_token;
    }

    public void setRefresh_token(String refresh_token) {
        this.refresh_token = refresh_token;
    }

    @SerializedName("token_type")
    @Expose
    private String refresh_token;

}
