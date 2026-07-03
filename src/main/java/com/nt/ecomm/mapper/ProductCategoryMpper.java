package com.nt.ecomm.mapper;

import org.modelmapper.ModelMapper;

import com.nt.ecomm.dto.ProductCategoryDto;
import com.nt.ecomm.entities.ProductCategory;

public class ProductCategoryMpper {

	public static final ModelMapper mapper=new ModelMapper();
	
	public static ProductCategoryDto convertToDTO(ProductCategory entity) {
		return mapper.map(entity, ProductCategoryDto.class);
	}
	
	public static ProductCategory convertToEntity(ProductCategoryDto dto) {
		return mapper.map(dto, ProductCategory.class);
	}
}
