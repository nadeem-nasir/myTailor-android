
package com.m.mytailorshop.SignUp;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Results {

    @SerializedName("countryId")
    @Expose
    private Integer countryId;
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("twoLetterIsoCode")
    @Expose
    private String twoLetterIsoCode;
    @SerializedName("threeLetterIsoCode")
    @Expose
    private String threeLetterIsoCode;
    @SerializedName("numericIsoCode")
    @Expose
    private String numericIsoCode;
    @SerializedName("subjectToVat")
    @Expose
    private String subjectToVat;
    @SerializedName("published")
    @Expose
    private String published;
    @SerializedName("sortOrder")
    @Expose
    private Integer sortOrder;

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTwoLetterIsoCode() {
        return twoLetterIsoCode;
    }

    public void setTwoLetterIsoCode(String twoLetterIsoCode) {
        this.twoLetterIsoCode = twoLetterIsoCode;
    }

    public String getThreeLetterIsoCode() {
        return threeLetterIsoCode;
    }

    public void setThreeLetterIsoCode(String threeLetterIsoCode) {
        this.threeLetterIsoCode = threeLetterIsoCode;
    }

    public String getNumericIsoCode() {
        return numericIsoCode;
    }

    public void setNumericIsoCode(String numericIsoCode) {
        this.numericIsoCode = numericIsoCode;
    }

    public String getSubjectToVat() {
        return subjectToVat;
    }

    public void setSubjectToVat(String subjectToVat) {
        this.subjectToVat = subjectToVat;
    }

    public String getPublished() {
        return published;
    }

    public void setPublished(String published) {
        this.published = published;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

}
