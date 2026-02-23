package com.m.mytailorshop.Product;

import android.support.design.widget.BottomNavigationView;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 8/2/2018.
 */

public class Products {

    @SerializedName("productId")
    @Expose
    int productId;

    @SerializedName("productName")
    @Expose
    String productName;
    @SerializedName("isActive")
    @Expose
    Boolean isActive;

    public int getTailorIdentityUserId() {
        return tailorIdentityUserId;
    }

    public void setTailorIdentityUserId(int tailorIdentityUserId) {
        this.tailorIdentityUserId = tailorIdentityUserId;
    }

    @SerializedName("tailorIdentityUserId")
    @Expose
    int tailorIdentityUserId;



    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }


}
