package com.kody.socialmedia.dto.like;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LikeResponseDTO implements Serializable{/**
	 * 
	 */
	private static final long serialVersionUID = 9214232812844466671L;
	
	private UUID publicId;
	
	private UUID userPublicId;
	
	private String username;
	
	private UUID postPublicId;
	
	private String PostTitle;
	
	private boolean isDeleted;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
