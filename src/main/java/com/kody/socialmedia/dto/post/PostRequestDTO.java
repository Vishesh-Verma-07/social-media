  package com.kody.socialmedia.dto.post;

import java.io.Serializable;
import java.util.UUID;

import com.kody.socialmedia.enums.ContentType;
import com.kody.socialmedia.validator.ValidEnum;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PostRequestDTO implements Serializable {/**
	 * 
	 */
	private static final long serialVersionUID = -1035385491121445318L;
	
	//content url ko abhi direct le liya vo file handling se dekhna hia
	
	@NotBlank
	@Size(max = 200)
	private String title;
	
	@NotNull
	private UUID userPublicId;
	
	@ValidEnum(enumClass = ContentType.class)
	private ContentType contentType;
	
	@Size(max = 500)
	private String description;

}
