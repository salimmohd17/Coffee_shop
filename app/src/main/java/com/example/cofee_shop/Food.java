package com.example.cofee_shop;

public class Food {

    private String foodName;

    // REQUIRED for Firebase
    public Food() {
    }

    public Food(String foodName) {
        this.foodName = foodName;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }
}