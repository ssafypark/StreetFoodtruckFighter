package com.ssafy.foodtruck.model.service;

import com.ssafy.foodtruck.db.entity.FoodTruck;
import com.ssafy.foodtruck.db.entity.Schedule;
import com.ssafy.foodtruck.db.entity.User;
import com.ssafy.foodtruck.db.repository.FoodTruckRepository;
import com.ssafy.foodtruck.db.repository.ScheduleRepository;
import com.ssafy.foodtruck.dto.request.RegisterFoodTruckReq;
import com.ssafy.foodtruck.dto.response.GetFoodTruckRes;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service("foodTruckService")
@RequiredArgsConstructor
@Transactional
public class FoodTruckService {

	private final FoodTruckRepository foodTruckRepository;
	private final ScheduleRepository scheduleRepository;

	// 푸드트럭 정보 조회
	public GetFoodTruckRes getFoodTruck(Integer foodTruckId){

		FoodTruck foodTruck = foodTruckRepository.findById(foodTruckId).orElse(null);
//		if(foodTruck == null)  throw Error?
		Schedule schedule = scheduleRepository.findByFoodTruck(foodTruck).orElse(null);
//		if(schedule == null) throw Error?

		return GetFoodTruckRes.builder().name(foodTruck.getName()).category(foodTruck.getCategory()).phone(foodTruck.getPhone()).description(foodTruck.getDescription()).src(foodTruck.getSrc()).start_date(schedule.getStartDate()).end_date(schedule.getEndDate()).is_valid(schedule.getIsValid()).latitude(schedule.getLatitude()).longtitue(schedule.getLongitude()).address(schedule.getAddress()).build();
	}

	// 내 푸드트럭 등록
	public void registerFoodTruck(RegisterFoodTruckReq registerFoodTruckReq, User user){
		// 중복된 푸드트럭이 등록되었는지 검사
		FoodTruck foodTruckUser = foodTruckRepository.findByUser(user).orElse(null);

		if(foodTruckUser != null){
			System.out.println("이미 등록된 푸드트럭이 있습니다.");
			return;
		}

		final FoodTruck foodTruck = FoodTruck.builder()
			.user(user)
			.category(registerFoodTruckReq.getCategory())
			.description(registerFoodTruckReq.getDescription())
			.name(registerFoodTruckReq.getName())
			.phone(registerFoodTruckReq.getPhone())
			.src(registerFoodTruckReq.getSrc())
			.build();

		foodTruckRepository.save(foodTruck);
	}

	public FoodTruck getFoodTruckByUser(User user){
		FoodTruck foodTruck = foodTruckRepository.findByUser(user).orElse(null);
		return foodTruck;
	}
}
