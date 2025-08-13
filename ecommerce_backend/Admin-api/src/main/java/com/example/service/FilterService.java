package com.example.service;

import java.util.List;

import com.example.dto.ResponseDto;
import com.example.entity.Order;

public interface FilterService {
	public List<Order> getFilter(ResponseDto responseDto);
}
