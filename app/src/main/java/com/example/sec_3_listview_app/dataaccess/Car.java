package com.example.sec_3_listview_app.dataaccess;

public class Car {
    private String name;
    private String brand;
    private String year;

    public Car(String name, String brand, String year) {
        this.name = name;
        this.brand = brand;
        this.year = year;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getYear() {
        return year;
    }
    @Override
    public String toString() {
        return name + " - " + brand + " - " + year;
    }
}