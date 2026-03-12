package com.food.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class FoodEntity {

    @Override
	public String toString() {
		return "FoodEntity [foodId=" + foodId + ", foodName=" + foodName + ", foodPrice=" + foodPrice + "]";
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer foodId;

    private String foodName;
    private Double foodPrice;

    public FoodEntity() {
    }

    public FoodEntity(Integer foodId, String foodName, Double foodPrice) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.foodPrice = foodPrice;
    }

    public Integer getFoodId() {
        return foodId;
    }

    public void setFoodId(Integer foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public Double getFoodPrice() {
        return foodPrice;
    }

    public void setFoodPrice(Double foodPrice) {
        this.foodPrice = foodPrice;
    }

   /* @Override
    public String toString() {
		return "FoodEntity [foodId=" + foodId + 
               ", foodName=" + foodName + 
               ", foodPrice=" + foodPrice + getCustId +",getName()="+getFoodName()+",getPrice()="+getFoodPrice()+",getClass()="+foodName+hashCode()+",toString()="+super.toString() +"]";
    }*/

	}
