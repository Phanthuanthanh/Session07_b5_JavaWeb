package com.restaurant.b5.model;

import java.util.ArrayList;
import java.util.List;

public class Combo {
    private String name;
    private List<String> itemList = new ArrayList<>();
    private String bannerFileName;

    public Combo() {
    }

    public Combo(String name, List<String> itemList, String bannerFileName) {
        this.name = name;
        this.itemList = itemList;
        this.bannerFileName = bannerFileName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getItemList() {
        return itemList;
    }

    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }

    public String getBannerFileName() {
        return bannerFileName;
    }

    public void setBannerFileName(String bannerFileName) {
        this.bannerFileName = bannerFileName;
    }
}

