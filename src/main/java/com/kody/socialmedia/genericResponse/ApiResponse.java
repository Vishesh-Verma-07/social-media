package com.kody.socialmedia.genericResponse;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class ApiResponse<T> {

	private boolean success;
    private String message;
    private T content;
    private HttpStatus statusCode;
    
    public static <T> ApiResponse<T> successResponse(T content, String msg, HttpStatus statusCode){
    	
    	return ApiResponse.<T>builder()
    			.success(true)
    			.content(content)
    			.message(msg)
    			.statusCode(statusCode)
    			.build();
    }
    
    public static <T> ApiResponse<T> errorResponse(T content, String msg, HttpStatus statusCode){
    	
    	return ApiResponse.<T>builder()
    			.success(false)
    			.content(content)
    			.message(msg)
    			.statusCode(statusCode)
    			.build();
    }
}
