package com.kody.socialmedia.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.kody.socialmedia.dto.comment.CommentRequestDTO;
import com.kody.socialmedia.dto.comment.CommentResponseDTO;
import com.kody.socialmedia.dto.comment.CommentUpdateDTO;

public interface CommentService {

	CommentResponseDTO create(CommentRequestDTO dto);
	
	Page<CommentResponseDTO> getAll(Pageable page);
	
	CommentResponseDTO getById(UUID publicId);
	
	CommentResponseDTO update(CommentUpdateDTO dto);
	
	CommentResponseDTO softDelete(UUID publicId);
	
}
