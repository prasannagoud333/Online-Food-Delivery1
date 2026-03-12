package com.food.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.entity.FoodEntity;
import com.food.repository.FoodRepo;

@Service
public class FoodService implements FoodIn {
	@Autowired
	public FoodRepo fr;

	@Override
	public List<FoodEntity> getAllFoodEntity() {
		return fr.findAll();
	}

	@Override
	public String postFoodEntity(FoodEntity F) {
		fr.save(F);
		return "Order Accepted";
	}

	@Override
	public String putFoodEntity(FoodEntity F) {
		fr.saveAll(F);
		return "Order Updated";
	}

	@Override
	public String deleteFoodEntity(Integer id) {
		 fr.deleteById(id);
		return "Order Deleted";
	}
	

	/*@Override
	public String putFoodEntity (FoodEntity F) {
		FoodEntity existingOrder = fr.findById(custId.get();
		existingOrder.setFoodName(F.getFoodName());
		existingOrder.setFoodPrice(F.getFoodPrice());
		fr.save(existingOrder);

		return "Order Update successfully...";
	}*/
	}
	


