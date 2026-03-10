package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandleException {
	@ExceptionHandler(value = UsernameNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleUNNRExp(UsernameNotFoundException exp)
	{
	    ErrorResponse resp=new ErrorResponse(exp.getMessage(), HttpStatus.NOT_FOUND.value());
	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resp);
	}
	
	@ExceptionHandler(value = IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIAExp(IllegalArgumentException exp)
	{
		System.out.println("IllegalArgExp triggered");
	    ErrorResponse resp=new ErrorResponse(exp.getMessage(), HttpStatus.BAD_REQUEST.value());
	    return ResponseEntity.badRequest().body(resp);
	}
	@ExceptionHandler(value = Exception.class)
	public ResponseEntity<ErrorResponse> handleExp(Exception exp)
	{
	    ErrorResponse resp=new ErrorResponse(exp.getMessage(), HttpStatus.BAD_REQUEST.value());
	    return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(resp);
	}

}
