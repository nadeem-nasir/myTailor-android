
package com.m.mytailorshop.SignUp;

import java.util.List;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.m.mytailorshop.general.PagingInfo;

public class CountryListMod {

    @SerializedName("results")
    @Expose
    private List<Results> results;
    @SerializedName("pagingInfo")
    @Expose
    private PagingInfo pagingInfo;

    public List<Results> getResults() {
        return results;
    }

    public void setResults(List<Results> results) {
        this.results = results;
    }

    public PagingInfo getPagingInfo() {
        return pagingInfo;
    }

    public void setPagingInfo(PagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
    }

}
