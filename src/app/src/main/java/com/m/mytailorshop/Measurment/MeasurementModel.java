
package com.m.mytailorshop.Measurment;

import java.util.List;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.m.mytailorshop.general.PagingInfo;

public class MeasurementModel {

    @SerializedName("results")
    @Expose
    private List<MeasurementName> results = null;
    @SerializedName("pagingInfo")
    @Expose
    private PagingInfo pagingInfo;

    public List<MeasurementName> getResults() {
        return results;
    }

    public void setResults(List<MeasurementName> results) {
        this.results = results;
    }

    public PagingInfo getPagingInfo() {
        return pagingInfo;
    }

    public void setPagingInfo(PagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
    }

}
