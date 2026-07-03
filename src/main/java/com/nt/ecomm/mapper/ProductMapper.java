package com.nt.ecomm.mapper;

import org.modelmapper.ModelMapper;

import com.nt.ecomm.dto.ProductDto;
import com.nt.ecomm.entities.Product;

public class ProductMapper {

	public static final ModelMapper modelMapper =new ModelMapper();
	
	public static ProductDto convertToDTO(Product entity) {
		return modelMapper.map(entity,ProductDto.class);
	}
	
	public static Product convertToEntity(ProductDto dto) {
		return modelMapper.map(dto,Product.class);
	}
}
