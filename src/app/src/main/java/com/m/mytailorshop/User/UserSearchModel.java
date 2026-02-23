
package com.m.mytailorshop.User;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.m.mytailorshop.general.PagingInfo;

public class UserSearchModel {

    @SerializedName("results")
    @Expose
    private List<UserSearchItemModel> results = null;
    @SerializedName("pagingInfo")
    @Expose
    private PagingInfo pagingInfo;

    public List<UserSearchItemModel> getResults() {
        return results;
    }

    public void setResults(List<UserSearchItemModel> results) {
        this.results = results;
    }

    public PagingInfo getPagingInfo() {
        return pagingInfo;
    }

    public void setPagingInfo(PagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
    }

}
