package com.nt.ecomm.service;

import java.util.List;

import com.nt.ecomm.dto.ProductCategoryDto;

public interface CategoryService {
	public ProductCategoryDto  addCategory(ProductCategoryDto productDto);
	public String  deleteCategory(Long id);
	
	public List<ProductCategoryDto> getAllCategory();
}
