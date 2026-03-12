package com.food.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.food.entity.FoodEntity;
@Repository
public interface FoodRepo extends JpaRepository<FoodEntity, Integer>{

	void saveAll(FoodEntity f);



}
