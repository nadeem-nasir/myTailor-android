
package com.m.mytailorshop.Customer;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.m.mytailorshop.Measurment.MeasurementName;
import com.m.mytailorshop.general.PagingInfo;

import java.util.List;

public class CustomerNameListModel {

    @SerializedName("results")
    @Expose
    private List<CustomerNameModel> results = null;
    @SerializedName("pagingInfo")
    @Expose
    private PagingInfo pagingInfo;

    public List<CustomerNameModel> getResults() {
        return results;
    }

    public void setResults(List<CustomerNameModel> results) {
        this.results = results;
    }

    public PagingInfo getPagingInfo() {
        return pagingInfo;
    }

    public void setPagingInfo(PagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
    }

}
