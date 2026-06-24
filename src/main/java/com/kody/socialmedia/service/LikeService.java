package com.kody.socialmedia.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.kody.socialmedia.dto.like.LikeRequestDTO;
import com.kody.socialmedia.dto.like.LikeResponseDTO;

public interface LikeService {

	LikeResponseDTO create(LikeRequestDTO dto);
	
	Page<LikeResponseDTO> getAll(Pageable page);
			
	LikeResponseDTO softDelete(UUID publicId);
	
}
