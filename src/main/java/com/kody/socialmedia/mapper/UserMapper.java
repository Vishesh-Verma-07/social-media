package com.kody.socialmedia.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.kody.socialmedia.dto.user.UserRequestDTO;
import com.kody.socialmedia.dto.user.UserResponseDTO;
import com.kody.socialmedia.entity.User;

@Component
public class UserMapper {

	public User toEntity(UserRequestDTO dto) {
		
		User user = new User();
		
		BeanUtils.copyProperties(dto, user);
		
		return user;
	}
	
	public UserResponseDTO toDto(User user) {
		
		UserResponseDTO dto = new UserResponseDTO();
		
		BeanUtils.copyProperties(user, dto);
		
		return dto;
	}
}
