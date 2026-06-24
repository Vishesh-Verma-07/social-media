package com.kody.socialmedia.controller;

import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kody.socialmedia.dto.user.UserRequestDTO;
import com.kody.socialmedia.dto.user.UserResponseDTO;
import com.kody.socialmedia.genericResponse.ApiResponse;
import com.kody.socialmedia.genericResponse.PageResponse;
import com.kody.socialmedia.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

private final UserService userService;
	
	/**
	 * 
	 * @param dto
	 * @return
	 */
	@PostMapping()
	public ResponseEntity<ApiResponse<UserResponseDTO>> create(@Valid @RequestBody UserRequestDTO dto){
		return ResponseEntity.ok(ApiResponse.successResponse(
				userService.create(dto), 
				"user created successfully", 
				HttpStatus.CREATED
				));
	}
	
	/**
	 * 
	 * @param page
	 * @param size
	 * @return
	 */
	@GetMapping("/list")
	public ResponseEntity<PageResponse<UserResponseDTO>> getAll(
			   @RequestParam(defaultValue = "0")
	           int page,

	           @RequestParam(defaultValue = "10")
	           int size
			){
		
        Pageable pageable = PageRequest.of(page, size);
		return ResponseEntity.ok(PageResponse.paged(
				userService.getAll(pageable), 
				"all users fetched successfully"
				));	
	}
	
	/**
	 * 
	 * @param publicId
	 * @return
	 */
	@GetMapping("/{publicId}")
	public ResponseEntity<ApiResponse<UserResponseDTO>> getById(@PathVariable UUID publicId){
		
		return ResponseEntity.ok(ApiResponse.successResponse(
				userService.getById(publicId), 
				"user fetched successfully", 
				HttpStatus.OK
				));
		
	}
	
	/**
	 * 
	 * @param dto
	 * @param publicId
	 * @return
	 */
	@PostMapping("/{publicId}")
	public ResponseEntity<ApiResponse<UserResponseDTO>> update(
			@Valid @RequestBody UserRequestDTO dto,
			@PathVariable UUID publicId
			){
		return ResponseEntity.ok(ApiResponse.successResponse(
				userService.update(dto, publicId), 
				"user updated successfully", 
				HttpStatus.OK
				));
	}
	
	/**
	 * 
	 * @param publicId
	 * @return
	 */
	@PutMapping("/{publicId}")
	public ResponseEntity<ApiResponse<UserResponseDTO>> softDelete(@PathVariable UUID publicId){
		
		return ResponseEntity.ok(ApiResponse.successResponse(
				userService.softDelete(publicId), 
				"user deleted successfully", 
				HttpStatus.OK
				));
		
	}
}
