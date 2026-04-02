package com.example.sec_3_listview_app.dataaccess;

import androidx.annotation.NonNull;

public class Drink {
    private String name;
    private double price;
    public Drink(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @NonNull
    @Override
    public String toString() {
        return name + ", Price: " + price;
    }
}
