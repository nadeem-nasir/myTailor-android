package com.m.mytailorshop.Product;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.m.mytailorshop.general.PagingInfo;

import java.util.List;

/**
 * Created by Mubashir a on 8/2/2018.
 */

public class ProductListMod {

    @SerializedName("results")
    @Expose
    private List<Products> results;

    @SerializedName("pagingInfo")
    @Expose
    private PagingInfo pagingInfo;

    public List<Products> getResults() {
        return results;
    }

    public void setResults(List<Products> results) {
        this.results = results;
    }

    public PagingInfo getPagingInfo() {
        return pagingInfo;
    }

    public void setPagingInfo(PagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
    }
}
