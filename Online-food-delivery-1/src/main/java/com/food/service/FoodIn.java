package com.food.service;

import java.util.List;

import com.food.entity.FoodEntity;

public interface FoodIn {

	public List<FoodEntity> getAllFoodEntity();
public String postFoodEntity(FoodEntity F);
String putFoodEntity(FoodEntity F);
public String deleteFoodEntity(Integer id);
}
