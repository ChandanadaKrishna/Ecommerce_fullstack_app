package com.example.serviceImpl;

import java.util.List;

import javax.swing.text.html.HTMLDocument.HTMLReader.SpecialAction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.dto.ResponseDto;
import com.example.entity.Order;
import com.example.repository.OrderRepository;
import com.example.service.FilterService;
import com.example.specification.ReportSpecification;

@Service
public class FilterServiceImpl implements FilterService {
	@Autowired
	private OrderRepository orderRepository;

	@Override
	public List<Order> getFilter(ResponseDto responseDto) {
		Specification<Order> specification= Specification
				.where(ReportSpecification.hasEmail(responseDto.getEmail()))
				.and(ReportSpecification.hasStartDate(responseDto.getStartdate()))
				.and(ReportSpecification.hasEndDate(responseDto.getEnddate()));
		return orderRepository.findAll(specification);
	}
   

}
