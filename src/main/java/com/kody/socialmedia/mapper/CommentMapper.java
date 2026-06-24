package com.kody.socialmedia.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.kody.socialmedia.dto.comment.CommentRequestDTO;
import com.kody.socialmedia.dto.comment.CommentResponseDTO;
import com.kody.socialmedia.entity.Comment;

@Component
public class CommentMapper {

	public Comment toEntity(CommentRequestDTO dto) {
		
		Comment comment = new Comment();
		
		BeanUtils.copyProperties(dto, comment);
		
		return comment;
	}
	
	public CommentResponseDTO toDto(Comment comment) {
		
		CommentResponseDTO dto = new CommentResponseDTO();
		
		BeanUtils.copyProperties(comment, dto);
		dto.setPostPublicId(comment.getPost().getPublicId());
		dto.setPostTitle(comment.getPost().getTitle());
		dto.setUserPublicId(comment.getUser().getPublicId());
		dto.setUsername(comment.getUser().getUsername());
		
		return dto;
	}
}
