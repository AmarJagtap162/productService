package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerClass {

	@ExceptionHandler(ProductServiceCustomException.class)
	public ResponseEntity<ErrorResp> handleProductServiceException(ProductServiceCustomException exception) {
		return new ResponseEntity<>(ErrorResp.builder().errorMessage(exception.getMessage())
				.errorCode(exception.getErrorCode()).build(), HttpStatus.NOT_FOUND);

	}

}
