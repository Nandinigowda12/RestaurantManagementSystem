package com.restaurant.model;

	

	public class Food {

	    private int foodId;
	    private String foodName;
	    private String description;
	    private double price;
	    private int categoryId;

	    public int getFoodId() {
	        return foodId;
	    }

	    public void setFoodId(int foodId) {
	        this.foodId = foodId;
	    }

	    public String getFoodName() {
	        return foodName;
	    }

	    public void setFoodName(String foodName) {
	        this.foodName = foodName;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

	    public int getCategoryId() {
	        return categoryId;
	    }

	    public void setCategoryId(int categoryId) {
	        this.categoryId = categoryId;
	    }
	}

