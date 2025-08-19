package com.braggbaydrc888.dao;

import java.util.List;

import com.braggbaydrc888.dao.GenericDAO;
import com.braggbaydrc888.domain.Wishlist;





public interface WishlistDAO extends GenericDAO<Wishlist, Integer> {
  
	List<Wishlist> findAll();
	






}


