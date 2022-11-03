package com.ssafy.foodtruck.model.service;

import com.ssafy.foodtruck.db.entity.FoodTruck;
import com.ssafy.foodtruck.db.entity.Orders;
import com.ssafy.foodtruck.db.entity.Review;
import com.ssafy.foodtruck.db.repository.FoodTruckRepository;
import com.ssafy.foodtruck.db.repository.OrdersRepository;
import com.ssafy.foodtruck.db.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service("reviewService")
@RequiredArgsConstructor
@Transactional
public class ReviewService {

	private final ReviewRepository reviewRepository;

	private final OrdersRepository ordersRepository;

	private final FoodTruckRepository foodTruckRepository;

	// 푸드트럭 리뷰 조회
	public List<Review> getFoodTruckReview(Integer foodTruckId){
		FoodTruck foodTruck = foodTruckRepository.findById(foodTruckId).orElse(null);
//		if(foodTruck == null) throw error?

		// 푸드트럭 ID 에 해당하는 주문 리스트
		List<Orders> ordersList = ordersRepository.findByFoodTruck(foodTruck);

		// 푸드트럭 아이디에 해당하는 주문 리스트가 없다면
		if(ordersList.size() == 0){
			System.out.println("푸드트럭에 해당하는 주문내역이 없습니다.");
		}

		List<Review> reviewList = new ArrayList<>();
		for(Orders orders : ordersList){
			Review review = reviewRepository.findByOrders(orders).orElse(null);
			if(review != null){
				reviewList.add(review);
			}
		}

		return reviewList;
	}
}
