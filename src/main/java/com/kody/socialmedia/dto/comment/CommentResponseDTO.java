package com.kody.socialmedia.dto.comment;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommentResponseDTO implements Serializable{/**
	 * 
	 */
	private static final long serialVersionUID = 2657729051922077846L;
	
	private UUID publicId;
	
	private String content;
	
	private UUID userPublicId;
	
	private String username;
	
	private UUID postPublicId;
	
	private String postTitle;
	
	private UUID parentCommentPublicId;
	
	private boolean isDeleted;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
