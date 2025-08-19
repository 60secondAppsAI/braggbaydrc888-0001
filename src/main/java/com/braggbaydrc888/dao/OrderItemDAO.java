package com.braggbaydrc888.dao;

import java.util.List;

import com.braggbaydrc888.dao.GenericDAO;
import com.braggbaydrc888.domain.OrderItem;





public interface OrderItemDAO extends GenericDAO<OrderItem, Integer> {
  
	List<OrderItem> findAll();
	






}


