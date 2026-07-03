package com.nt.ecomm.exceptionlHandling;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nt.ecomm.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleResourceNotFound(ResourceNotFoundException ex) {
    	  ApiResponse<String> response=new ApiResponse<>();
          response.setData(ex.getMessage());
          response.setMessage("Failed  deleted");
    	return ResponseEntity.status(404).body(response);
    }
}
