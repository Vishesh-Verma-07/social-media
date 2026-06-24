package com.kody.socialmedia.exception;

public class ResourceNotFoundException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2529938300401678908L;
	
	public ResourceNotFoundException(String msg) {
		super(msg);
	}

}
