package com.kody.socialmedia.service;

import java.io.IOException;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import com.kody.socialmedia.dto.post.PostRequestDTO;
import com.kody.socialmedia.dto.post.PostResponseDTO;
import com.kody.socialmedia.dto.post.PostResponseWithCommentsDTO;

public interface PostService {

	
	PostResponseDTO create(PostRequestDTO dto, MultipartFile content) throws IOException;
	
	Page<PostResponseDTO> getAll(Pageable page);
	
	PostResponseDTO getById(UUID publicId);
	
	PostResponseWithCommentsDTO getPostByIdWithComments(UUID publicId);
	
	PostResponseDTO update(PostRequestDTO dto, UUID publicId, MultipartFile content) throws IOException;
	
	PostResponseDTO softDelete(UUID publicId);
	
	Page<PostResponseDTO> getAllPostByUser(UUID userPublicId, Pageable page);

}
