package com.ssafy.foodtruck.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MenuDto {
	private String name;
	private int price;
	private String description;
	private String src;
}
