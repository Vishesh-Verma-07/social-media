package com.kody.socialmedia.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.kody.socialmedia.dto.like.LikeRequestDTO;
import com.kody.socialmedia.dto.like.LikeResponseDTO;
import com.kody.socialmedia.entity.Like;

@Component
public class LikeMapper {

	public Like toEntity(LikeRequestDTO dto) {
		
		Like like = new Like();
		
		BeanUtils.copyProperties(dto, like);
		
		return like;
	}
	
	public LikeResponseDTO toDto(Like like) {
		
		LikeResponseDTO dto = new LikeResponseDTO();
		
		BeanUtils.copyProperties(like, dto);
		dto.setPostPublicId(like.getPost().getPublicId());
		dto.setPostTitle(like.getPost().getTitle());
		dto.setUserPublicId(like.getUser().getPublicId());
		dto.setUsername(like.getUser().getUsername());
		
		return dto;
	}
}
