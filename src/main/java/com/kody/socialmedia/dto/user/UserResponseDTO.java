package com.kody.socialmedia.dto.user;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

import com.kody.socialmedia.enums.UserStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserResponseDTO implements Serializable{/**
	 * 
	 */
	private static final long serialVersionUID = -2458852813211153989L;
	
	public UUID publicId;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
	
	private String mobileNumber;
	
	private String username;
	
	private String password;
	
	private String bio;
	
	private UserStatus status;
	
    private boolean isDeleted;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
