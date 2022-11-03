package com.ssafy.foodtruck.dto.response;

import com.ssafy.foodtruck.db.entity.Category;
import com.ssafy.foodtruck.db.entity.Menu;
import com.ssafy.foodtruck.dto.MenuDto;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GetFoodTruckRes {
	private List<MenuDto> menuList; // 메뉴리스트
	private String name; //상호명
	private Category category; //카테고리
	private String phone; //전화번호
	private String description; //설명
	private String src; //이미지

	private LocalDateTime start_date; //시작일시
	private LocalDateTime end_date; //종료일시
	private Boolean is_valid; //사용여부
	private Double latitude; // 위도
	private Double longtitue; // 경도
	private String address; //주소

	//평점

	//대기인원
	//예상시간
}
