package com.example.utils;

import java.util.ArrayList;
import java.util.List;

import com.example.entity.Order;

public class SplitBatchUtil {
	
	public static List<List<Order>> splitIntoBatches(List<Order> list,int size){
		List<List<Order>> batches=new ArrayList<>();
		for(int i=0;i<list.size();i +=size) {
			batches.add(new ArrayList<>(list.subList(i, Math.min(i+size, list.size()))));
		}
		return batches;
	}
}



