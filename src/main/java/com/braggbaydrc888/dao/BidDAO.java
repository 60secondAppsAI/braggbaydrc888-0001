package com.braggbaydrc888.dao;

import java.util.List;

import com.braggbaydrc888.dao.GenericDAO;
import com.braggbaydrc888.domain.Bid;





public interface BidDAO extends GenericDAO<Bid, Integer> {
  
	List<Bid> findAll();
	






}


