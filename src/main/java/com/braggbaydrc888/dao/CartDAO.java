package com.braggbaydrc888.dao;

import java.util.List;

import com.braggbaydrc888.dao.GenericDAO;
import com.braggbaydrc888.domain.Cart;





public interface CartDAO extends GenericDAO<Cart, Integer> {
  
	List<Cart> findAll();
	






}


