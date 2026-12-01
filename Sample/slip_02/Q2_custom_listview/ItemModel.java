package com.example.practicals;

public class ItemModel {
    private final String title;
    private final String subTitle;

    public ItemModel(String title, String subTitle) {
        this.title = title;
        this.subTitle = subTitle;
    }
    public String getTitle()    { return title; }
    public String getSubTitle() { return subTitle; }
}
