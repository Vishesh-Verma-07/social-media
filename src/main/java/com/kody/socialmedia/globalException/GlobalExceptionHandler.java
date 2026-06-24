package com.kody.socialmedia.globalException;

import java.util.HashMap;
import java.util.Map;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kody.socialmedia.exception.DuplicateResourceException;
import com.kody.socialmedia.exception.ResourceNotFoundException;
import com.kody.socialmedia.genericResponse.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Object>> handleException(Exception ex) {

	    HttpStatus status;
	    Object data = null;
	    String message = ex.getMessage();

	    if (ex instanceof ResourceNotFoundException) {
	        status = HttpStatus.NOT_FOUND;
	    }
	    else if (ex instanceof DuplicateResourceException) {
	        status = HttpStatus.CONFLICT;
	    }
	    else if (ex instanceof BadRequestException) {
	        status = HttpStatus.BAD_REQUEST;
	    }
	    else if (ex instanceof MethodArgumentNotValidException validationEx) {

	        Map<String, String> errors = new HashMap<>();

	        validationEx.getBindingResult()
	                .getFieldErrors()
	                .forEach(error ->
	                        errors.put(error.getField(),
	                                error.getDefaultMessage()));

	        status = HttpStatus.BAD_REQUEST;
	        message = "Validation failed";
	        data = errors;
	    }
	    else {
	        status = HttpStatus.INTERNAL_SERVER_ERROR;
	    }

	    return ResponseEntity.status(status)
	            .body(ApiResponse.errorResponse(data, message, status));
	}
}
 
 