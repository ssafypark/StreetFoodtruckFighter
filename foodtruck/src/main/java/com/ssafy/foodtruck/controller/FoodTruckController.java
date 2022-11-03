package com.ssafy.foodtruck.controller;

import com.ssafy.foodtruck.db.entity.FoodTruck;
import com.ssafy.foodtruck.db.entity.User;
import com.ssafy.foodtruck.dto.request.RegisterFoodTruckReq;
import com.ssafy.foodtruck.model.service.FoodTruckService;
import com.ssafy.foodtruck.model.service.MenuService;
import com.ssafy.foodtruck.model.service.ScheduleService;
import com.ssafy.foodtruck.model.service.UserService;
import com.ssafy.foodtruck.util.JwtTokenUtil;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 푸드트럭 관련 API 요청 처리를 위한 컨트롤러 정의
 */

@Api(value = "푸드트럭 API", tags = {"FoodTruck"})
@RestController
@RequiredArgsConstructor
@RequestMapping("/foodtruck")
public class FoodTruckController {

	private final FoodTruckService foodTruckService;

	private final UserService userService;

	private final MenuService menuService;

	private final ScheduleService scheduleService;

	private final JwtTokenUtil jwtTokenUtil;


	// 푸드트럭 정보를 가져옴
	@GetMapping("/{foodtruck_id}")
	public ResponseEntity<?> getFoodTruck(@PathVariable("foodtruck_id") Long foodTruckId){
		System.out.println(foodTruckId);
		return null;
	}

	// 푸드트럭 등록
	@PostMapping()
	public void registerFoodTruck(@RequestHeader("Authorization") String bearerToken, @RequestBody RegisterFoodTruckReq registerFoodTruckReq) {
		System.out.println(bearerToken);
		User user = userService.getUserByEmail(jwtTokenUtil.getEmailFromBearerToken(bearerToken));

		// 0. 푸드트럭 정보 저장
		foodTruckService.registerFoodTruck(registerFoodTruckReq, user);

		// 1. 푸드트럭 메뉴 저장
		FoodTruck foodTruck = foodTruckService.getFoodTruckByUser(user);

//		if(foodTruck == null) throw error?
		menuService.registerFoodTruck(registerFoodTruckReq, foodTruck);

		// 2. 푸드트럭 스케쥴 저장
		scheduleService.registerFoodTruck(registerFoodTruckReq, foodTruck);
	}
}
