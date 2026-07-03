package com.nt.ecomm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.ecomm.dto.ProductCategoryDto;
import com.nt.ecomm.response.ApiResponse;
import com.nt.ecomm.service.CategoryService;

@RestController
@RequestMapping("/api/products")
public class CategoryControllerr {

	@Autowired
	private  CategoryService categoryService;
	
	
	 @PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/addCategory")
	public ResponseEntity<ApiResponse<ProductCategoryDto>> addCategory(@RequestBody ProductCategoryDto category){
		ProductCategoryDto dto=categoryService.addCategory(category);
		  ApiResponse<ProductCategoryDto> response=new ApiResponse<>();
          response.setData(dto);
          response.setMessage("Successful Saved");
	        return ResponseEntity.ok(response);
		
	}
	 @PreAuthorize("hasRole('ADMIN')")
	 @DeleteMapping("/delete/{id}")
	    public ResponseEntity<ApiResponse<String>> deleteCategory(@PathVariable Long id) {

	        String message = categoryService.deleteCategory(id);
            ApiResponse<String> response=new ApiResponse<>();
           response.setData(message);
           response.setMessage("Successful deleted");
	        return ResponseEntity.ok(response);
	    }
	 
	 @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
	 @GetMapping("/getAllCategory")
		public ResponseEntity<ApiResponse<List<ProductCategoryDto>>> getAllCategory(){
		 System.out.println("=======getAllCategory========");
			List<ProductCategoryDto> dto=categoryService.getAllCategory();
			  ApiResponse<List<ProductCategoryDto>> response=new ApiResponse<>();
	          response.setData(dto);
	          response.setMessage("Successful Saved");
		        return ResponseEntity.ok(response);
			
		}
}
