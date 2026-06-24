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
public class CommentUpdateDTO implements Serializable{/**
	 * 
	 */
	private static final long serialVersionUID = -6503555828049600494L;
	
	@NotNull
	private UUID publicId;
	
	@NotBlank
	private String content;

}
