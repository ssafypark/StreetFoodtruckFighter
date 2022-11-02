package com.ssafy.foodtruck.controller;

import com.ssafy.foodtruck.model.service.FoodTruckService;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 푸드트럭 관련 API 요청 처리를 위한 컨트롤러 정의
 */

@Api(value = "푸드트럭 API", tags = {"FoodTruck"})
@RestController
@RequiredArgsConstructor
@RequestMapping("/foodtruck")
public class FoodTruckController {
	private final FoodTruckService foodTruckService;

	@GetMapping("/{foodtruck_id}")
	public ResponseEntity<?> getFoodTruck(@PathVariable("foodtruck_id") Long foodTruckId){
		System.out.println(foodTruckId);
		return null;
	}
}
