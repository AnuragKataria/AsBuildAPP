package com.example.rbtapp.model;

public class Module {

    String title;
    String desc;

    public String getTitle() {
        return title;
    }

    public String getDesc() {
        return desc;
    }

    public Module(String title, String desc) {
        this.title = title;
        this.desc = desc;
    }
}
