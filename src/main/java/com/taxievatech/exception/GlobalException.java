package com.taxievatech.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler({ UserExceptions.class, JWTTokenException.class })
	public ResponseEntity<APIService> globalExceptions(UserExceptions var) {
		APIService service = new APIService();
		service.setMessage(var.getMessage());
		return new ResponseEntity<APIService>(service, HttpStatus.BAD_REQUEST);
	}

}
