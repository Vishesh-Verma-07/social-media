package com.kody.socialmedia.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.kody.socialmedia.dto.user.StatusChangeDTO;
import com.kody.socialmedia.dto.user.UserRequestDTO;
import com.kody.socialmedia.dto.user.UserResponseDTO;

public interface UserService {
	
	UserResponseDTO create(UserRequestDTO dto);
	
	Page<UserResponseDTO> getAll(Pageable page);
	
	UserResponseDTO getById(UUID publicId);
	
	UserResponseDTO update(UserRequestDTO dto, UUID publicId);
	
	UserResponseDTO softDelete(UUID publicId);
	
	UserResponseDTO changeStatus(StatusChangeDTO dto, UUID publicId);
	
	
	
	
}
