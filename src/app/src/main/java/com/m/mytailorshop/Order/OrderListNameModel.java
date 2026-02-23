
package com.m.mytailorshop.Order;

import java.io.Serializable;
import java.util.List;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.m.mytailorshop.general.PagingInfo;

public class OrderListNameModel implements Serializable{

    @SerializedName("results")
    @Expose
    private List<OrderInfoModel> results = null;

    @SerializedName("pagingInfo")
    @Expose
    PagingInfo Paginifo;

    public List<OrderInfoModel> getResults() {
        return results;
    }

    public void setResults(List<OrderInfoModel> results) {
        this.results = results;
    }

    public PagingInfo getPaginifo() {
        return Paginifo;
    }

    public void setPaginifo(PagingInfo paginifo) {
        Paginifo = paginifo;
    }



}
