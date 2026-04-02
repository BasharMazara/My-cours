package com.example.sec_3_listview_app.dataaccess;

import java.util.ArrayList;
import java.util.List;

public class DrinkDA {
    private List<Drink> drinks = new ArrayList<Drink>();

    public DrinkDA(){
        drinks.add(new Drink("Americano", 12));
        drinks.add(new Drink("Ice Coffee", 14));
        drinks.add(new Drink("Tea", 8));
        drinks.add(new Drink("Latte", 12));
        drinks.add(new Drink("Hot Chocolate", 16));
        drinks.add(new Drink("Americano", 12));
        drinks.add(new Drink("Ice Coffee", 14));
        drinks.add(new Drink("Tea", 8));
        drinks.add(new Drink("Latte", 12));
        drinks.add(new Drink("Hot Chocolate", 16));
        drinks.add(new Drink("Americano", 12));
        drinks.add(new Drink("Ice Coffee", 14));
        drinks.add(new Drink("Tea", 8));
        drinks.add(new Drink("Latte", 12));
        drinks.add(new Drink("Hot Chocolate", 16));
        drinks.add(new Drink("Americano", 12));
        drinks.add(new Drink("Ice Coffee", 14));
        drinks.add(new Drink("Tea", 8));
        drinks.add(new Drink("Latte", 12));
        drinks.add(new Drink("Hot Chocolate", 16));

    }
    public List<Drink> getDrinks(){
        return drinks;
    }
}
