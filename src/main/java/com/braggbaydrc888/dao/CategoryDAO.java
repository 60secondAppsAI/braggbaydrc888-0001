package com.braggbaydrc888.dao;

import java.util.List;

import com.braggbaydrc888.dao.GenericDAO;
import com.braggbaydrc888.domain.Category;





public interface CategoryDAO extends GenericDAO<Category, Integer> {
  
	List<Category> findAll();
	






}


