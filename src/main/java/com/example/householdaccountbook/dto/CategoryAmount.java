package com.example.householdaccountbook.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CategoryAmount {
	
	//カテゴリ名
	private String category;
	
	//合計金額
	private Long totalAmount;

}
