package com.braggbaydrc888.service;

import com.braggbaydrc888.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}