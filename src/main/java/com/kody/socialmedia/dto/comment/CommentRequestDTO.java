package com.kody.socialmedia.dto.comment;

import java.io.Serializable;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommentRequestDTO implements Serializable{/**
	 * 
	 */
	private static final long serialVersionUID = -5207843374126708988L;
	
	@NotBlank
	private String content;
	
	@NotNull
	private UUID userPublicId;
	
	@NotNull
	private UUID postPublicId;
	
	private UUID parentCommentPublicId;

}
