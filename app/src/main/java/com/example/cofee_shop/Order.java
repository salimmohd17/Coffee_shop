package com.example.cofee_shop;

import java.util.ArrayList;

public class Order {

    private String customerName;
    private String tableNumber;
    private int plates;
    private ArrayList<String> foods;

    // REQUIRED for Firebase
    public Order() {
    }

    public Order(String customerName,
                 String tableNumber,
                 int plates,
                 ArrayList<String> foods) {

        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.plates = plates;
        this.foods = foods;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getTableNumber() {
        return tableNumber;
    }

    public int getPlates() {
        return plates;
    }

    public ArrayList<String> getFoods() {
        return foods;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setTableNumber(String tableNumber) {
        this.tableNumber = tableNumber;
    }

    public void setPlates(int plates) {
        this.plates = plates;
    }

    public void setFoods(ArrayList<String> foods) {
        this.foods = foods;
    }
}