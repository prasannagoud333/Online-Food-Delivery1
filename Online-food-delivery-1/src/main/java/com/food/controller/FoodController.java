package com.food.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.entity.FoodEntity;
import com.food.service.FoodIn;
@RestController
@RequestMapping("/rest")
public class FoodController {
  @Autowired
   private FoodIn Fin;
  
 @GetMapping("/food")
 public List<FoodEntity> getAllFoodEntity(){
  return Fin.getAllFoodEntity();
 }
 
 @PostMapping("/delivery")
  public String savemyFoodEntity(@RequestBody FoodEntity F ) { 
	return Fin.postFoodEntity(F);
	}
 @PutMapping("/update")
  public String putFoodEntity(@RequestBody FoodEntity F) {
   return Fin.postFoodEntity(F);
}
 @DeleteMapping("/delete/{id}")
 public String deleteMyFoodEntity(@PathVariable Integer id) {
	 return Fin.deleteFoodEntity(id);
 }
 
}
  