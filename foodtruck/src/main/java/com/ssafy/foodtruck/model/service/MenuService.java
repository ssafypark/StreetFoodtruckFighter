package com.ssafy.foodtruck.model.service;

import com.ssafy.foodtruck.db.entity.FoodTruck;
import com.ssafy.foodtruck.db.entity.Menu;
import com.ssafy.foodtruck.db.entity.User;
import com.ssafy.foodtruck.db.repository.MenuRepository;
import com.ssafy.foodtruck.dto.MenuDto;
import com.ssafy.foodtruck.dto.request.RegisterFoodTruckReq;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service("menuService")
@RequiredArgsConstructor
@Transactional
public class MenuService {

	private final MenuRepository menuRepository;

	// 내 푸드트럭 등록
	public void registerFoodTruck(RegisterFoodTruckReq registerFoodTruckReq, FoodTruck foodTruck){
		for(MenuDto menuDto : registerFoodTruckReq.getMenuList()){
			final Menu menu = Menu.builder()
				.name(menuDto.getName())
				.foodTruck(foodTruck)
				.price(menuDto.getPrice())
				.description(menuDto.getDescription())
				.src(menuDto.getSrc()).build();

			menuRepository.save(menu);
		}
	}
}
