package com.braggbaydrc888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbaydrc888.domain.Shipping;
import com.braggbaydrc888.dto.ShippingDTO;
import com.braggbaydrc888.dto.ShippingSearchDTO;
import com.braggbaydrc888.dto.ShippingPageDTO;
import com.braggbaydrc888.dto.ShippingConvertCriteriaDTO;
import com.braggbaydrc888.service.GenericService;
import com.braggbaydrc888.dto.common.RequestDTO;
import com.braggbaydrc888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShippingService extends GenericService<Shipping, Integer> {

	List<Shipping> findAll();

	ResultDTO addShipping(ShippingDTO shippingDTO, RequestDTO requestDTO);

	ResultDTO updateShipping(ShippingDTO shippingDTO, RequestDTO requestDTO);

    Page<Shipping> getAllShippings(Pageable pageable);

    Page<Shipping> getAllShippings(Specification<Shipping> spec, Pageable pageable);

	ResponseEntity<ShippingPageDTO> getShippings(ShippingSearchDTO shippingSearchDTO);
	
	List<ShippingDTO> convertShippingsToShippingDTOs(List<Shipping> shippings, ShippingConvertCriteriaDTO convertCriteria);

	ShippingDTO getShippingDTOById(Integer shippingId);







}





