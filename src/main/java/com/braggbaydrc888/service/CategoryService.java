package com.braggbaydrc888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbaydrc888.domain.Category;
import com.braggbaydrc888.dto.CategoryDTO;
import com.braggbaydrc888.dto.CategorySearchDTO;
import com.braggbaydrc888.dto.CategoryPageDTO;
import com.braggbaydrc888.dto.CategoryConvertCriteriaDTO;
import com.braggbaydrc888.service.GenericService;
import com.braggbaydrc888.dto.common.RequestDTO;
import com.braggbaydrc888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CategoryService extends GenericService<Category, Integer> {

	List<Category> findAll();

	ResultDTO addCategory(CategoryDTO categoryDTO, RequestDTO requestDTO);

	ResultDTO updateCategory(CategoryDTO categoryDTO, RequestDTO requestDTO);

    Page<Category> getAllCategorys(Pageable pageable);

    Page<Category> getAllCategorys(Specification<Category> spec, Pageable pageable);

	ResponseEntity<CategoryPageDTO> getCategorys(CategorySearchDTO categorySearchDTO);
	
	List<CategoryDTO> convertCategorysToCategoryDTOs(List<Category> categorys, CategoryConvertCriteriaDTO convertCriteria);

	CategoryDTO getCategoryDTOById(Integer categoryId);







}





