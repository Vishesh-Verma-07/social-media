package com.kody.socialmedia.mapper;

import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.kody.socialmedia.dto.post.PostRequestDTO;
import com.kody.socialmedia.dto.post.PostResponseDTO;
import com.kody.socialmedia.dto.post.PostResponseWithCommentsDTO;
import com.kody.socialmedia.entity.Post;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PostMapper {
	
	private final CommentMapper commentMapper;

	public Post toEntity(PostRequestDTO dto) {
		
		Post post = new Post();
		
		BeanUtils.copyProperties(dto, post);
		
		return post;
	}
	
	public PostResponseDTO toDto(Post post) {
		
		PostResponseDTO dto = new PostResponseDTO();
		
		BeanUtils.copyProperties(post, dto);
		dto.setUserPublicId(post.getUser().getPublicId());
		
		return dto;
	}

	public PostResponseWithCommentsDTO toDtoWithNestedObject(Post post) {

		PostResponseWithCommentsDTO dto = new PostResponseWithCommentsDTO();
		
		BeanUtils.copyProperties(post, dto);
		
		if(post.getComments() != null) {
			
			dto.setComments(
					post.getComments()
					.stream()
					.map(commentMapper::toDto)
					.collect(Collectors.toList())
					);
		}
		
		return dto;
	}
}
