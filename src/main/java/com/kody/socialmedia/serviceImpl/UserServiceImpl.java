package com.kody.socialmedia.serviceImpl;

import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kody.socialmedia.dto.user.StatusChangeDTO;
import com.kody.socialmedia.dto.user.UserRequestDTO;
import com.kody.socialmedia.dto.user.UserResponseDTO;
import com.kody.socialmedia.entity.User;
import com.kody.socialmedia.enums.UserStatus;
import com.kody.socialmedia.exception.DuplicateResourceException;
import com.kody.socialmedia.exception.ResourceNotFoundException;
import com.kody.socialmedia.mapper.UserMapper;
import com.kody.socialmedia.repository.UserRepository;
import com.kody.socialmedia.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
	
	private final UserRepository userRepo;
	private final UserMapper mapper;
	
	@Override
	public UserResponseDTO create(UserRequestDTO dto) {
		
		if(userRepo.existsByUsername(dto.getUsername())) {
			throw new DuplicateResourceException("user already exist for this username");
		}
		
		if(userRepo.existsByEmail(dto.getEmail())) {
			throw new DuplicateResourceException("user already exist for this email");
		}
		
		if(userRepo.existsByMobileNumber(dto.getMobileNumber())) {
			throw new DuplicateResourceException("user already exist for this mobile Number");
		}
		
		User user = mapper.toEntity(dto);
		user.setStatus(UserStatus.ACTIVE);
		user.setPublicId(UUID.randomUUID());
		
		user = userRepo.save(user);
		
		return mapper.toDto(user);
	}

	@Override
	public Page<UserResponseDTO> getAll(Pageable page) {
		
		Page<User> users = userRepo.findAll(page);
		
		return users.map(mapper::toDto);
	}

	@Override
	public UserResponseDTO getById(UUID publicId) {

		User user = userRepo.findByPublicId(publicId)
						.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));
		
		return mapper.toDto(user);
	}

	@Override
	public UserResponseDTO update(UserRequestDTO dto, UUID publicId) {
		
		User user = userRepo.findByPublicId(publicId)
				.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));
		
		if(userRepo.existsByUsernameAndIdNot(dto.getUsername(), user.getId())) {
			throw new DuplicateResourceException("user already exist for this username");
		}
		
		if(userRepo.existsByEmailAndIdNot(dto.getEmail(), user.getId())) {
			throw new DuplicateResourceException("user already exist for this email");
		}
		
		if(userRepo.existsByMobileNumberAndIdNot(dto.getMobileNumber(), user.getId())) {
			throw new DuplicateResourceException("user already exist for this mobile Number");
		}
		
		BeanUtils.copyProperties(dto, user);
		
		user = userRepo.save(user);
		
		return mapper.toDto(user);
	}

	@Override
	public UserResponseDTO softDelete(UUID publicId) {
		
		User user = userRepo.findByPublicId(publicId)
				.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));
		
		user.markDeleted();
		user = userRepo.save(user);
		
		return mapper.toDto(user);
	}

	@Override
	public UserResponseDTO changeStatus(StatusChangeDTO dto, UUID publicId) {
		
		User user = userRepo.findByPublicId(publicId)
				.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));
		
		user.setStatus(dto.getStatus());
		
		user = userRepo.save(user);
		
		return mapper.toDto(user);
	}

}
