package com.kody.socialmedia.dto.like;

import java.io.Serializable;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LikeRequestDTO implements Serializable{/**
	 * 
	 */
	private static final long serialVersionUID = -120353776677640746L;
	
	@NotNull
	private UUID userPublicId;
	
	@NotNull
	private UUID postPublicId;

}
