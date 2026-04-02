package com.example.sec_3_listview_app.dataaccess;

import java.util.ArrayList;
import java.util.List;

public class CarDA {

    private List<Car> cars = new ArrayList<>();

    public CarDA() {
        cars.add(new Car("Model S", "Tesla", "2024"));
        cars.add(new Car("Civic", "Honda", "2023"));
        cars.add(new Car("Corolla", "Toyota", "2022"));
        cars.add(new Car("Mustang", "Ford", "2024"));
        cars.add(new Car("X5", "BMW", "2023"));
        cars.add(new Car("A6", "Audi", "2022"));
        cars.add(new Car("Elantra", "Hyundai", "2023"));
        cars.add(new Car("Sportage", "Kia", "2024"));
    }

    public List<Car> getCars() {
        return cars;
    }
}