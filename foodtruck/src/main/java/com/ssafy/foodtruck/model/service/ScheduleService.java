package com.ssafy.foodtruck.model.service;

import com.ssafy.foodtruck.db.entity.FoodTruck;
import com.ssafy.foodtruck.db.entity.Schedule;
import com.ssafy.foodtruck.db.repository.ScheduleRepository;
import com.ssafy.foodtruck.dto.request.RegisterFoodTruckReq;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service("scheduleService")
@RequiredArgsConstructor
@Transactional
public class ScheduleService {

	private final ScheduleRepository scheduleRepository;

	// 내 푸드트럭 등록
	public void registerFoodTruck(RegisterFoodTruckReq registerFoodTruckReq, FoodTruck foodTruck){
		final Schedule schedule = Schedule.builder()
			.foodTruck(foodTruck)
			.latitude(registerFoodTruckReq.getLatitude())
			.longitude(registerFoodTruckReq.getLongtitue())
			.address(registerFoodTruckReq.getAddress())
			.startDate(registerFoodTruckReq.getStart_date())
			.endDate(registerFoodTruckReq.getEnd_date())
			.isValid(true).build();
		scheduleRepository.save(schedule);
	}
}
