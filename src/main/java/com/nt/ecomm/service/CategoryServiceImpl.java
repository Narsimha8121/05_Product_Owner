package com.nt.ecomm.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.ecomm.dto.ProductCategoryDto;
import com.nt.ecomm.entities.ProductCategory;
import com.nt.ecomm.exceptionlHandling.ResourceNotFoundException;
import com.nt.ecomm.mapper.ProductCategoryMpper;
import com.nt.ecomm.mapper.ProductMapper;
import com.nt.ecomm.repo.ProductCategoryRepo;
@Service
public class CategoryServiceImpl implements CategoryService{

	@Autowired
	ProductCategoryRepo repo;
	@Override
	public ProductCategoryDto addCategory(ProductCategoryDto productDto) {
		// TODO Auto-generated method stub
		ProductCategory productCategory =repo.save(ProductCategoryMpper.convertToEntity(productDto));
		ProductCategoryDto dto=ProductCategoryMpper.convertToDTO(productCategory);
		return dto;
	}
	@Override
	public String deleteCategory(Long id) {
		// TODO Auto-generated method stub
		if(!repo.existsById(id)) {
			throw new ResourceNotFoundException("Category not found with id: " + id);
		}
		repo.deleteById(id);
		return "Category deleted successfully with id: " + id;
	}
	@Override
	public List<ProductCategoryDto> getAllCategory() {
		// TODO Auto-generated method stub
		List<ProductCategoryDto> productCategory=repo.findAll().stream().map(ProductCategoryMpper::convertToDTO).collect(Collectors.toList());
		
		return productCategory;
	}

}
