package com.kody.socialmedia.dto.user;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserRequestDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1491142450983849402L;

	@NotBlank
	@Size(max = 50)
	private String firstName;
	
	@Size(max = 50)
	private String lastName;
	
	@NotBlank
	@Size(max = 120)
	private String email;
	
	@NotBlank
	@Pattern(
	        regexp  = "^[6-9]\\d{9}$",
	        message = "Must be a valid 10-digit Indian mobile number"
	    )
	private String mobileNumber;
	
	@NotBlank
	@Pattern(
	        regexp  = "^[a-zA-Z0-9._-]+$",
	        message = "Username may only contain letters, digits, dots, underscores, and hyphens"
	    )
	private String username;
	
	@NotBlank
	@Size(max = 50)
	private String password;
	
	@Size(min = 3, max = 400)
	private String bio;
}
