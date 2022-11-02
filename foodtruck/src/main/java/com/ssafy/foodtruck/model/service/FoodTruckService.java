package com.ssafy.foodtruck.model.service;

import com.ssafy.foodtruck.db.entity.FoodTruck;
import com.ssafy.foodtruck.db.entity.Schedule;
import com.ssafy.foodtruck.db.repository.FoodTruckRepository;
import com.ssafy.foodtruck.db.repository.ScheduleRepository;
import com.ssafy.foodtruck.dto.response.GetFoodTruckResponse;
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
	public GetFoodTruckResponse getFoodTruck(Long foodTruckId){

		FoodTruck foodTruck = foodTruckRepository.findById(foodTruckId).orElse(null);
//		if(foodTruck == null)  throw Error?
		Schedule schedule = scheduleRepository.findByFoodTruck(foodTruck).orElse(null);
//		if(schedule == null) throw Error?

		return GetFoodTruckResponse.builder().name(foodTruck.getName()).category(foodTruck.getCategory()).phone(foodTruck.getPhone()).description(foodTruck.getDescription()).src(foodTruck.getSrc()).start_date(schedule.getStartDate()).end_date(schedule.getEndDate()).is_valid(schedule.getIsValid()).latitude(schedule.getLatitude()).longtitue(schedule.getLongitude()).address(schedule.getAddress()).build();
	}
}
