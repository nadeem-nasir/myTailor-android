package com.m.mytailorshop.Home;

/**
 * Created by Mubashir a on 10/9/2018.
 */

public class DashboardModel {
    int images;
    String name;

    public DashboardModel(int images, String name) {
        this.images = images;
        this.name = name;
    }

    public DashboardModel() {
    }

    public int getImages() {
        return images;
    }

    public void setImages(int images) {
        this.images = images;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
