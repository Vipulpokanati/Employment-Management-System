package com.vipul.restapi.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>>MethodArgumentNotValidExceptionMethod(MethodArgumentNotValidException exception){
		Map<String, String>errormap=new HashMap<>();
		exception.getBindingResult()
		         .getAllErrors()
		         .forEach(error->{
		        	 String fieldName=((FieldError) error).getField();
		        	 String errorMessage=error.getDefaultMessage();
		        	 errormap.put(fieldName, errorMessage);
		         });
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				              .header("info", "handle the exception")
				              .body(errormap);
	}
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, String>>IllegalArgumentExceptionMethod(IllegalArgumentException exception){
		Map<String, String>error=new HashMap<>();
		error.put("department", "value must be in HR,IT,Manager,Support");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	              .header("info", "handle the exception")
	              .body(error);
}
}
