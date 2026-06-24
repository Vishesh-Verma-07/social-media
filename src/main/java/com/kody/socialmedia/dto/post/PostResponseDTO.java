package com.kody.socialmedia.dto.post;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

import com.kody.socialmedia.enums.ContentType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PostResponseDTO implements Serializable {/**
	 * 
	 */
	private static final long serialVersionUID = -2318335188751277578L;
	
	private UUID publicId;
	
	private String title;
	
	private Long likeCount;
	
	private Long totalComments;
	
	private UUID userPublicId;

	private boolean isDeleted;
	
	private ContentType contentType;
	
	private String contentUrl;
	
	private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}



//commetn -> reply array push hoga reply comment object
		//replycomment -> parent comment usme uuper vala coment ka object
