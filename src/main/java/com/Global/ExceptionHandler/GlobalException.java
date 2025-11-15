package com.Global.ExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(NumberNotFoundException.class)
	public ResponseEntity<Object> rest(NumberNotFoundException ne)
	{
		return new ResponseEntity<Object>(ne.getMessage(),HttpStatus.ALREADY_REPORTED);
	}

}
