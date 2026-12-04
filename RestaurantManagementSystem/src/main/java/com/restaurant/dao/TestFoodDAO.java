package com.restaurant.dao;

import java.util.List;

import com.restaurant.dao.FoodDAO;
import com.restaurant.model.Food;

public class TestFoodDAO {

    public static void main(String[] args) {

        FoodDAO foodDAO = new FoodDAO();

        List<Food> foodList = foodDAO.getAllFoodItems();

        System.out.println("===== RESTAURANT FOOD MENU =====");

        for (Food food : foodList) {

            System.out.println("Food ID: " + food.getFoodId());
            System.out.println("Food Name: " + food.getFoodName());
            System.out.println("Description: " + food.getDescription());
            System.out.println("Price: ₹" + food.getPrice());
            System.out.println("-----------------------------");
        }
    }
}