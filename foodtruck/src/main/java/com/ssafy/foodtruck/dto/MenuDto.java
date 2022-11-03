package com.ssafy.foodtruck.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MenuDto {

	private String name;
	private Integer price;
	private String description;
	private String src;
}
