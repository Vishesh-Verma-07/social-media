package com.kody.socialmedia.dto.post;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.kody.socialmedia.dto.comment.CommentResponseDTO;
import com.kody.socialmedia.enums.ContentType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PostResponseWithCommentsDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6843029842327464778L;

	private String title;
	
	private Long likeCount;
	
	private Long totalComments;
	
	private UUID userPublicId;

	private boolean isDeleted;
	
	private ContentType contentType;
	
	private String contentUrl;
	
	private List<CommentResponseDTO> comments;
	
	private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}

